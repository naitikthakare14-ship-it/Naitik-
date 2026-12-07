package com.example.ui.audio

import android.speech.tts.TextToSpeech
import android.speech.tts.UtteranceProgressListener
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalContext
import com.example.data.model.VoiceLanguage
import java.util.Locale

class FinPathVoicePlayer {
  internal var tts: TextToSpeech? = null
  var isReady by mutableStateOf(false)
    internal set
  var isSpeaking by mutableStateOf(false)
    internal set
  var statusMessage by mutableStateOf<String?>(null)
    internal set

  fun speak(text: String, language: VoiceLanguage) {
    val engine = tts
    if (engine == null || !isReady) {
      statusMessage = "Voice engine is initializing. Please try again in a moment."
      return
    }

    val targetLocale = Locale.forLanguageTag(language.languageTag)
    val result = engine.setLanguage(targetLocale)
    statusMessage =
      when (result) {
        TextToSpeech.LANG_MISSING_DATA,
        TextToSpeech.LANG_NOT_SUPPORTED, -> {
          engine.setLanguage(Locale.forLanguageTag("en-IN"))
          "${language.displayName} offline voice pack is not installed on this device; using fallback voice."
        }
        else -> "Speaking in ${language.displayName} (${language.nativeName})"
      }

    engine.setSpeechRate(0.95f)
    engine.speak(text, TextToSpeech.QUEUE_FLUSH, null, "finpath_utterance")
  }

  fun stop() {
    tts?.stop()
    isSpeaking = false
  }
}

@Composable
fun rememberFinPathVoicePlayer(): FinPathVoicePlayer {
  val context = LocalContext.current.applicationContext
  val player = remember { FinPathVoicePlayer() }

  DisposableEffect(context) {
    val engine =
      TextToSpeech(context) { status ->
        if (status == TextToSpeech.SUCCESS) {
          player.isReady = true
        } else {
          player.statusMessage = "Text-to-Speech unavailable on this device."
        }
      }

    engine.setOnUtteranceProgressListener(
      object : UtteranceProgressListener() {
        override fun onStart(utteranceId: String?) {
          player.isSpeaking = true
        }

        override fun onDone(utteranceId: String?) {
          player.isSpeaking = false
        }

        @Deprecated("Deprecated in Java")
        override fun onError(utteranceId: String?) {
          player.isSpeaking = false
        }
      },
    )
    player.tts = engine

    onDispose {
      player.stop()
      player.tts = null
      engine.shutdown()
    }
  }

  return player
}
