package com.example.data.curriculum

import com.example.data.model.DiagramType
import com.example.data.model.KnowledgeLevel
import com.example.data.model.LearningInterest
import com.example.data.model.Lesson
import com.example.data.model.QuizQuestion
import com.example.data.model.VideoChapter

internal val levels1To3Lessons: List<Lesson> =
  listOf(
    // ==================== LEVEL 1: MONEY FUNDAMENTALS ====================
    Lesson(
      id = "l1_what_is_money",
      levelNumber = 1,
      orderInLevel = 1,
      title = "What Is Money?",
      subtitle = "Why we moved from barter to coins, notes, and digital rupees",
      estimatedMinutes = 4,
      xpReward = 40,
      minRecommendedAge = 13,
      recommendedLevel = KnowledgeLevel.BEGINNER,
      interests = listOf(LearningInterest.SAVING_MONEY),
      summary =
        "Money is anything people commonly accept to trade goods and services, measure value, and save for later.",
      coreConcept =
        "Before money existed, people used the barter system—trading wheat for shoes or milk for pottery. That only worked when both people wanted what the other had. Modern money solves this as a medium of exchange, a unit of value (₹), and a store of value.",
      indianExampleTitle = "From School Tiffin Swap to ₹50 Canteen Note",
      indianExampleBody =
        "Imagine trying to trade your spare geometry box for a samosa at the school canteen—the canteen uncle might not need a geometry box! Using a ₹20 note or UPI makes the trade instant because everyone trusts the Indian Rupee issued by the RBI.",
      diagramType = DiagramType.MONEY_EVOLUTION,
      videoWalkthroughTitle = "Mini Lesson: How Money Works in 90 Seconds",
      videoChapters =
        listOf(
          VideoChapter("0:00", "The Barter Problem", "Why swapping items directly often fails when needs don't match."),
          VideoChapter("0:30", "3 Jobs of Money", "Medium of exchange, measure of price in ₹, and store of value."),
          VideoChapter("1:00", "Physical to Digital ₹", "Coins, RBI notes, and digital rupees in bank accounts all represent the same value."),
        ),
      readableNotes =
        listOf(
          "Money solves the 'double coincidence of wants' problem in barter.",
          "In India, currency notes are issued by the Reserve Bank of India (RBI), while ₹1 notes and coins are issued by the Government of India.",
          "Digital money in a bank or UPI app has the exact same value as cash in your pocket.",
        ),
      keyTakeaways =
        listOf(
          "Money is a tool for trading, comparing prices, and storing value.",
          "Cash and digital ₹ represent the same real value.",
          "Trust in the issuing authority (RBI) gives the rupee its acceptance.",
        ),
      relatedLessonIds = listOf("l1_needs_vs_wants", "l3_what_is_bank"),
      quizQuestions =
        listOf(
          QuizQuestion(
            id = "q1_m1",
            prompt = "Why did societies replace the barter system with money?",
            options =
              listOf(
                "Barter required both people to want what the other was offering",
                "Coins were heavier to carry than bags of grain",
                "Barter made prices easier to compare",
                "Money cannot be saved for the future",
              ),
            correctIndex = 0,
            explanation =
              "Barter fails when wants don't match. Money acts as a universal medium accepted by everyone.",
          ),
          QuizQuestion(
            id = "q1_m2",
            prompt = "Which three functions does money perform?",
            options =
              listOf(
                "Entertainment, decoration, and gifting",
                "Medium of exchange, unit of value, and store of value",
                "Only paying online bills",
                "Printing, lending, and taxing",
              ),
            correctIndex = 1,
            explanation =
              "Money lets you buy things (exchange), compare costs in ₹ (unit), and save for later (store of value).",
          ),
          QuizQuestion(
            id = "q1_m3",
            prompt = "In India, which institution issues ₹100 and ₹500 currency notes?",
            options =
              listOf(
                "SEBI",
                "Reserve Bank of India (RBI)",
                "NITI Aayog",
                "National Stock Exchange",
              ),
            correctIndex = 1,
            explanation =
              "The Reserve Bank of India (RBI) is India's central bank and issues banknotes.",
          ),
        ),
    ),
    Lesson(
      id = "l1_needs_vs_wants",
      levelNumber = 1,
      orderInLevel = 2,
      title = "Needs vs Wants",
      subtitle = "The simplest filter to stop impulsive spending",
      estimatedMinutes = 4,
      xpReward = 40,
      minRecommendedAge = 13,
      recommendedLevel = KnowledgeLevel.BEGINNER,
      interests = listOf(LearningInterest.SAVING_MONEY, LearningInterest.BUDGETING),
      summary =
        "Needs are essentials required for health, school, and daily life. Wants are nice-to-have upgrades that can wait.",
      coreConcept =
        "Every rupee is limited. When you separate Needs (essentials like school books, bus fare, healthy food) from Wants (in-game skins, branded sneakers, extra bubble tea), you gain control without feeling deprived.",
      indianExampleTitle = "Exam Week Stationery vs Trending Phone Case",
      indianExampleBody =
        "Suppose you have ₹400 pocket money left this week. Buying a ₹120 NCERT practice book and ₹100 metro card top-up are Needs. A ₹350 superhero phone cover is a Want—you can save for it next month instead of skipping your bus pass.",
      diagramType = DiagramType.NEEDS_VS_WANTS,
      videoWalkthroughTitle = "Mini Lesson: The 24-Hour Pause Rule",
      videoChapters =
        listOf(
          VideoChapter("0:00", "Spot a Need", "Ask: Will my health, safety, or education suffer without this today?"),
          VideoChapter("0:35", "Spot a Want", "Recognize upgrades, trends, and impulse buys."),
          VideoChapter("1:05", "The 24-Hour Pause", "Wait 1 day before buying a want—most impulse urges fade!"),
        ),
      readableNotes =
        listOf(
          "Needs: Food, clean water, basic clothes, school supplies, essential transport, medicines.",
          "Wants: Eating out frequently, gaming skins, luxury upgrades, latest gadgets.",
          "Some items mix both: a simple school backpack is a need; a ₹4,000 designer backpack is mostly a want.",
        ),
      keyTakeaways =
        listOf(
          "Cover Needs first before spending on Wants.",
          "Wants are fine when planned inside a budget.",
          "Use the 24-hour pause before buying non-essential items.",
        ),
      relatedLessonIds = listOf("l1_saving_spending", "l2_budgeting"),
      quizQuestions =
        listOf(
          QuizQuestion(
            id = "q1_nw1",
            prompt = "Which of these is clearly a 'Need' for a Class 10 student?",
            options =
              listOf(
                "Limited-edition cricket bat skin in a mobile game",
                "Maths textbook and exam stationery",
                "A third pair of branded sunglasses",
                "Upgrading a working phone just for a new colour",
              ),
            correctIndex = 1,
            explanation =
              "School textbooks and stationery are essential for education, making them a Need.",
          ),
          QuizQuestion(
            id = "q1_nw2",
            prompt = "What is the smart way to handle Wants when pocket money is limited?",
            options =
              listOf(
                "Buy Wants first and borrow money for bus fare later",
                "Never buy anything fun ever",
                "Pay for Needs first, then save or plan for Wants",
                "Ignore prices completely",
              ),
            correctIndex = 2,
            explanation =
              "Planning for Wants after covering Needs lets you enjoy treats guilt-free without running out of essentials.",
          ),
          QuizQuestion(
            id = "q1_nw3",
            prompt = "How does the '24-Hour Rule' help students?",
            options =
              listOf(
                "It doubles your bank balance overnight",
                "It cools down impulse buying so you decide calmly",
                "It forces shops to give a 50% discount",
                "It hides your money from your parents",
              ),
            correctIndex = 1,
            explanation =
              "Waiting 24 hours separates real priorities from sudden marketing urges.",
          ),
        ),
    ),
    Lesson(
      id = "l1_saving_spending",
      levelNumber = 1,
      orderInLevel = 3,
      title = "Saving and Spending",
      subtitle = "Pay yourself first before money slips away",
      estimatedMinutes = 5,
      xpReward = 45,
      minRecommendedAge = 13,
      recommendedLevel = KnowledgeLevel.BEGINNER,
      interests = listOf(LearningInterest.SAVING_MONEY),
      summary =
        "Don't save what is left after spending—spend what is left after saving.",
      coreConcept =
        "Most people spend first and hope something remains at month-end. Flipping the order—setting aside a fixed percentage (like 20%) the moment you receive pocket money or festival gifts—guarantees your savings grow.",
      indianExampleTitle = "Diwali Envelope & Monthly ₹1,000 Pocket Money",
      indianExampleBody =
        "Riya gets ₹1,000 pocket money plus ₹500 from her grandmother on Diwali. Instead of spending all ₹1,500 on snacks and outings, she puts ₹300 (20%) straight into her savings jar/minor bank account on Day 1, leaving ₹1,200 to budget stress-free.",
      diagramType = DiagramType.POCKET_MONEY_SPLIT,
      videoWalkthroughTitle = "Mini Lesson: Pay Yourself First",
      videoChapters =
        listOf(
          VideoChapter("0:00", "The Leftover Trap", "Why waiting until month-end usually leaves ₹0."),
          VideoChapter("0:35", "Save on Day 1", "Move your saving share immediately when you get money."),
          VideoChapter("1:10", "Guilt-Free Spending", "Spend the remaining planned amount without worry."),
        ),
      readableNotes =
        listOf(
          "Formula: Income − Savings = Spending (not Income − Spending = Savings).",
          "Even saving ₹50 a week builds ₹2,600 in a year!",
          "Small daily leaks—like ₹40 snacks every day—add up to ₹1,200 a month.",
        ),
      keyTakeaways =
        listOf(
          "Save immediately when you receive money.",
          "Track small daily spends to spot 'money leaks'.",
          "Consistency beats huge one-time savings.",
        ),
      relatedLessonIds = listOf("l2_pocket_money", "l2_saving_goals"),
      quizQuestions =
        listOf(
          QuizQuestion(
            id = "q1_ss1",
            prompt = "What does 'Pay Yourself First' mean?",
            options =
              listOf(
                "Buy your favourite snack before paying school fees",
                "Set aside your savings share before spending on anything else",
                "Keep all cash hidden under your mattress",
                "Spend 100% on yourself immediately",
              ),
            correctIndex = 1,
            explanation =
              "Saving first ensures your goals are funded before everyday expenses eat up your cash.",
          ),
          QuizQuestion(
            id = "q1_ss2",
            prompt = "If Aarav gets ₹600 pocket money and saves 25% on Day 1, how much does he save?",
            options = listOf("₹100", "₹150", "₹200", "₹250"),
            correctIndex = 1,
            explanation = "25% of ₹600 is 600 × 0.25 = ₹150.",
          ),
          QuizQuestion(
            id = "q1_ss3",
            prompt = "Which habit quietly drains teen pocket money fastest?",
            options =
              listOf(
                "Writing down weekly expenses",
                "Frequent small ₹30–₹50 impulse snacks & app add-ons",
                "Setting a monthly savings target",
                "Comparing prices before buying",
              ),
            correctIndex = 1,
            explanation =
              "Small repeated 'latte factor' spends don't feel big individually, but quickly add up over a month.",
          ),
        ),
    ),
    Lesson(
      id = "l1_understanding_income",
      levelNumber = 1,
      orderInLevel = 4,
      title = "Understanding Income",
      subtitle = "Active work, allowances, skills, and how families earn",
      estimatedMinutes = 5,
      xpReward = 45,
      minRecommendedAge = 13,
      recommendedLevel = KnowledgeLevel.BEGINNER,
      interests = listOf(LearningInterest.PERSONAL_FINANCE, LearningInterest.BUSINESS_ENTREPRENEURSHIP),
      summary =
        "Income is money received for work, skills, business, or assets. For teens, it starts with allowances and skill-based projects.",
      coreConcept =
        "People earn income in different ways: salaries (working for an employer), business profits (running a shop or startup), freelance fees (design, tutoring), or passive returns (bank interest). Understanding effort behind every rupee builds respect for money.",
      indianExampleTitle = "From Pocket Money to Teen Skill Income",
      indianExampleBody =
        "A Class 11 student helps a neighbour's child with maths homework or designs posters for a local bakery (with parents' permission), earning ₹1,500. Unlike fixed pocket money, skill income grows as your abilities grow.",
      diagramType = DiagramType.MONEY_EVOLUTION,
      videoWalkthroughTitle = "Mini Lesson: Types of Income",
      videoChapters =
        listOf(
          VideoChapter("0:00", "Earned Income", "Salaries, wages, and freelance fees earned by giving time & skill."),
          VideoChapter("0:40", "Business Income", "Profit left after paying costs in a venture."),
          VideoChapter("1:15", "Interest & Returns", "Money earned when your savings work inside a bank."),
        ),
      readableNotes =
        listOf(
          "Gross income is total money earned; net (take-home) income is what remains after taxes and deductions.",
          "For students aged 13–18, your top 'income multiplier' is building skills, not chasing quick-money schemes.",
          "Be wary of online 'earn ₹5,000 a day clicking links' posts—legitimate income creates real value.",
        ),
      keyTakeaways =
        listOf(
          "Income comes from skills, labour, business value, or capital.",
          "Net income is what you actually get to budget.",
          "Beware of 'easy instant money' promises online.",
        ),
      safetyNote =
        "Teen safety: Never share personal IDs, bank details, or pay registration fees for 'part-time task' jobs on messaging apps.",
      relatedLessonIds = listOf("l2_budgeting", "l6_entrepreneurship"),
      quizQuestions =
        listOf(
          QuizQuestion(
            id = "q1_inc1",
            prompt = "Which is an example of 'active earned income'?",
            options =
              listOf(
                "Interest credited to a savings account",
                "Payment received for tutoring a junior student",
                "Finding a lost ₹50 note on the street",
                "Borrowing ₹200 from a friend",
              ),
            correctIndex = 1,
            explanation =
              "Tutoring exchanges your time and skill for payment, which is active earned income.",
          ),
          QuizQuestion(
            id = "q1_inc2",
            prompt = "What is the safest way for a 15-year-old to boost future earning power?",
            options =
              listOf(
                "Pay a fee to a Telegram 'daily task' group",
                "Build real-world skills like coding, writing, design, or communication",
                "Skip school to look for get-rich-quick tricks",
                "Share parents' OTPs for cashback",
              ),
            correctIndex = 1,
            explanation =
              "Legitimate skills compound over your lifetime and protect you from scams.",
          ),
          QuizQuestion(
            id = "q1_inc3",
            prompt = "Borrowed money (a loan) counts as your personal income.",
            options = listOf("True", "False"),
            correctIndex = 1,
            explanation =
              "False! A loan must be paid back (usually with interest), so it is debt, not income.",
          ),
        ),
    ),

    // ==================== LEVEL 2: SMART MONEY MANAGEMENT ====================
    Lesson(
      id = "l2_budgeting",
      levelNumber = 2,
      orderInLevel = 1,
      title = "Budgeting Basics",
      subtitle = "Give every rupee a job with the 50/30/20 framework",
      estimatedMinutes = 5,
      xpReward = 50,
      minRecommendedAge = 13,
      recommendedLevel = KnowledgeLevel.BEGINNER,
      interests = listOf(LearningInterest.BUDGETING, LearningInterest.PERSONAL_FINANCE),
      summary =
        "A budget is simply a plan for your money before you spend it, helping you balance essentials, fun, and savings.",
      coreConcept =
        "Think of a budget like a cricket batting plan—you don't swing blindly on every ball. A classic starting guide is the 50/30/20 rule: 50% Needs, 30% Wants, and 20% Savings (teens living at home can even save 30–40%!).",
      indianExampleTitle = "Budgeting ₹2,000 Monthly Student Allowance",
      indianExampleBody =
        "With ₹2,000/month: ₹1,000 goes to Needs (travel pass, notebooks, mobile recharge), ₹600 to Wants (weekend momos, movie ticket), and ₹400 straight into Savings for a new cycle helmet or coding course.",
      diagramType = DiagramType.POCKET_MONEY_SPLIT,
      videoWalkthroughTitle = "Mini Lesson: Building Your First Budget in 3 Steps",
      videoChapters =
        listOf(
          VideoChapter("0:00", "List Total Money In", "Pocket money + gift cash + any small earnings."),
          VideoChapter("0:35", "Assign 3 Buckets", "Needs (50%), Wants (30%), Savings (20%)."),
          VideoChapter("1:10", "Weekly Check-in", "Compare planned vs actual spend every Sunday."),
        ),
      readableNotes =
        listOf(
          "A budget is flexible—if exam books cost more this month, adjust Wants down, not Savings!",
          "Tracking for just 2 weeks reveals surprising spending patterns.",
          "Try FinPath's Practice tab > Monthly Budget Planner to test your own numbers.",
        ),
      keyTakeaways =
        listOf(
          "A budget gives you freedom, not restriction.",
          "Use 50% Needs / 30% Wants / 20% Savings as a starting template.",
          "Review your budget weekly and adjust calmly.",
        ),
      relatedLessonIds = listOf("l2_pocket_money", "l1_needs_vs_wants"),
      quizQuestions =
        listOf(
          QuizQuestion(
            id = "q2_b1",
            prompt = "In the 50/30/20 budget guideline, what does the 20% stand for?",
            options =
              listOf(
                "Entertainment and snacks",
                "Savings and future goals",
                "School textbooks",
                "Online shopping discounts",
              ),
            correctIndex = 1,
            explanation = "50% is for Needs, 30% for Wants, and at least 20% for Savings.",
          ),
          QuizQuestion(
            id = "q2_b2",
            prompt = "If your monthly allowance is ₹1,000 and you follow 50/30/20, how much is allocated for Wants?",
            options = listOf("₹200", "₹300", "₹500", "₹700"),
            correctIndex = 1,
            explanation = "30% of ₹1,000 = ₹300 for Wants.",
          ),
          QuizQuestion(
            id = "q2_b3",
            prompt = "What should you do if an unexpected school Need costs ₹200 extra this month?",
            options =
              listOf(
                "Quit budgeting forever",
                "Trim ₹200 from your Wants bucket to stay balanced",
                "Use a fake loan app",
                "Never pay for school supplies",
              ),
            correctIndex = 1,
            explanation =
              "Adjusting your Wants bucket keeps your budget balanced without derailing essential needs.",
          ),
        ),
    ),
    Lesson(
      id = "l2_pocket_money",
      levelNumber = 2,
      orderInLevel = 2,
      title = "Pocket Money Management",
      subtitle = "Make weekly or monthly allowances last smoothly",
      estimatedMinutes = 4,
      xpReward = 45,
      minRecommendedAge = 13,
      recommendedLevel = KnowledgeLevel.BEGINNER,
      interests = listOf(LearningInterest.BUDGETING, LearningInterest.SAVING_MONEY),
      summary =
        "Dividing monthly pocket money into weekly limits stops the 'rich on Day 1, broke on Day 15' cycle.",
      coreConcept =
        "Getting ₹1,200 on the 1st of the month feels huge, so it's easy to overspend in Week 1. Splitting it into four ₹300 weekly envelopes (physical or tracked in an app) makes pacing effortless.",
      indianExampleTitle = "The 4-Week Envelope Trick",
      indianExampleBody =
        "Kabir gets ₹1,200 on the 1st. He saves ₹250 immediately, leaving ₹950. He divides ₹950 across 4 weeks (~₹235/week). Whatever stays unspent on Sunday rolls into his cricket shoes fund!",
      diagramType = DiagramType.POCKET_MONEY_SPLIT,
      videoWalkthroughTitle = "Mini Lesson: Avoid the Day-15 Zero Balance",
      videoChapters =
        listOf(
          VideoChapter("0:00", "Why Monthly Money Runs Out Early", "Big balance illusion on Day 1."),
          VideoChapter("0:35", "Weekly Splitting", "Divide remaining spendable cash by 4 weeks."),
          VideoChapter("1:05", "Bonus Rollover", "Move unspent weekly cash to your goal jar."),
        ),
      readableNotes =
        listOf(
          "Separate cash/trackers for Weekly Spend vs Goal Savings so you don't accidentally dip into savings.",
          "Carry only the day's planned cash or set a tight mental limit before going out with friends.",
          "Group outings: suggest budget-friendly hangouts like sharing snacks or playing in the park.",
        ),
      keyTakeaways =
        listOf(
          "Break monthly allowances into 4 weekly caps.",
          "Roll unspent weekly rupees straight into savings.",
          "Don't feel pressured to overspend just to match friends.",
        ),
      relatedLessonIds = listOf("l2_budgeting", "l2_saving_goals"),
      quizQuestions =
        listOf(
          QuizQuestion(
            id = "q2_pm1",
            prompt = "Why does splitting monthly pocket money into 4 weekly limits help?",
            options =
              listOf(
                "It prevents spending the entire month's budget in Week 1",
                "It increases the total rupees your parents give you",
                "It turns Needs into Wants",
                "It eliminates the need to save",
              ),
            correctIndex = 0,
            explanation = "Weekly limits keep pacing steady across all 4 weeks.",
          ),
          QuizQuestion(
            id = "q2_pm2",
            prompt = "What is a smart move if you have ₹80 left over at the end of Week 2?",
            options =
              listOf(
                "Force yourself to buy random junk before Monday",
                "Move the ₹80 into your saving goal fund",
                "Throw away the receipt",
                "Lend it without tracking",
              ),
            correctIndex = 1,
            explanation = "Rolling weekly leftovers into savings accelerates your goals!",
          ),
          QuizQuestion(
            id = "q2_pm3",
            prompt = "Friends suggest an expensive ₹800 café trip outside your ₹250 weekly budget. What's best?",
            options =
              listOf(
                "Quietly borrow money and panic later",
                "Politely suggest a budget-friendly alternative or skip this one",
                "Break your emergency savings for snacks",
                "Spend your bus pass money",
              ),
            correctIndex = 1,
            explanation =
              "Good friends respect honest budgets—suggesting affordable plans protects your goals.",
          ),
        ),
    ),
    Lesson(
      id = "l2_saving_goals",
      levelNumber = 2,
      orderInLevel = 3,
      title = "Setting Saving Goals",
      subtitle = "Turn vague wishes into SMART ₹ targets with timelines",
      estimatedMinutes = 5,
      xpReward = 50,
      minRecommendedAge = 13,
      recommendedLevel = KnowledgeLevel.BEGINNER,
      interests = listOf(LearningInterest.SAVING_MONEY),
      summary =
        "A vague wish like 'I want to save more' rarely works. A specific rupee target + deadline makes saving exciting and measurable.",
      coreConcept =
        "Break goals into Short-Term (1–3 months, like ₹1,200 headphones), Medium-Term (3–12 months, like ₹6,000 bicycle), and Long-Term (1+ years, like college laptop fund). Divide total cost by weeks to know your exact weekly step.",
      indianExampleTitle = "Saving ₹3,600 for a Guitar in 6 Months",
      indianExampleBody =
        "Ananya wants a ₹3,600 beginner acoustic guitar. ₹3,600 ÷ 6 months = ₹600/month (about ₹150/week). Watching her progress bar hit 25%, 50%, and 100% keeps her motivated without asking parents for everything.",
      diagramType = DiagramType.SAVING_GOAL_LADDER,
      videoWalkthroughTitle = "Mini Lesson: Reverse-Engineering Any Goal",
      videoChapters =
        listOf(
          VideoChapter("0:00", "Pick a Clear ₹ Target", "Know the exact price instead of guessing."),
          VideoChapter("0:35", "Set a Realistic Deadline", "Too short = burnout; too long = boredom."),
          VideoChapter("1:10", "Calculate Weekly Step", "Goal ₹ ÷ Number of Weeks = Weekly saving habit."),
        ),
      readableNotes =
        listOf(
          "SMART Goals: Specific, Measurable (in ₹), Achievable, Relevant, Time-bound.",
          "Celebrate milestones (like every 25% saved) to stay consistent.",
          "Try FinPath's Practice tab > Savings Goal Calculator to map out your own target!",
        ),
      keyTakeaways =
        listOf(
          "Always attach a ₹ amount and target date to a saving goal.",
          "Divide big goals into small weekly milestones.",
          "Name your goal ('Guitar Fund') to resist spending it elsewhere.",
        ),
      relatedLessonIds = listOf("l2_emergency_savings", "l1_saving_spending"),
      quizQuestions =
        listOf(
          QuizQuestion(
            id = "q2_sg1",
            prompt = "You want to buy a ₹2,400 backpack in 4 months. How much should you save per month?",
            options = listOf("₹400", "₹600", "₹800", "₹1,200"),
            correctIndex = 1,
            explanation = "₹2,400 ÷ 4 months = ₹600 per month.",
          ),
          QuizQuestion(
            id = "q2_sg2",
            prompt = "Which is a SMART saving goal?",
            options =
              listOf(
                "Save lots of money someday",
                "Save ₹1,500 in 10 weeks (₹150/week) for science camp",
                "Become a billionaire by Friday",
                "Spend less when I feel like it",
              ),
            correctIndex = 1,
            explanation = "It is Specific, Measurable (₹1,500), Achievable (₹150/wk), and Time-bound (10 weeks).",
          ),
          QuizQuestion(
            id = "q2_sg3",
            prompt = "What classifies as a Medium-Term goal for a student?",
            options =
              listOf(
                "Buying a ₹20 pen tomorrow",
                "Saving ₹5,000 over 8 months for a sports kit",
                "Retirement at age 60",
                "Paying today's auto fare",
              ),
            correctIndex = 1,
            explanation = "Goals taking roughly 3 to 12 months are medium-term goals.",
          ),
        ),
    ),
    Lesson(
      id = "l2_emergency_savings",
      levelNumber = 2,
      orderInLevel = 4,
      title = "Emergency Savings Concepts",
      subtitle = "Your financial umbrella before rainy days arrive",
      estimatedMinutes = 4,
      xpReward = 50,
      minRecommendedAge = 13,
      recommendedLevel = KnowledgeLevel.BASIC,
      interests = listOf(LearningInterest.SAVING_MONEY, LearningInterest.FINANCIAL_SECURITY),
      summary =
        "An emergency fund is money kept strictly for genuine surprises—broken phone screen, sudden school trip fee, or medical urgency—never for sale discounts.",
      coreConcept =
        "Life doesn't send calendar invites before surprises happen. Adults keep 3–6 months of living expenses in an emergency fund. For teens, keeping ₹500–₹2,000 untouched as a 'safety buffer' prevents panic and borrowing.",
      indianExampleTitle = "Broken Cycle Tyre Before Tuition",
      indianExampleBody =
        "Rohan's cycle tyre bursts two days before board mock tests, costing ₹250 to fix. Because he kept a ₹600 emergency buffer separate from his gaming fund, he repairs it immediately without stress.",
      diagramType = DiagramType.SAVING_GOAL_LADDER,
      videoWalkthroughTitle = "Mini Lesson: What Counts as an Emergency?",
      videoChapters =
        listOf(
          VideoChapter("0:00", "Real Emergency vs Fake Emergency", "A flat tyre is an emergency; a 50% sneaker sale is NOT."),
          VideoChapter("0:35", "Where to Keep It", "Safe, liquid, and separate from daily spending cash."),
          VideoChapter("1:05", "Refill After Using", "Top it back up once the surprise passes."),
        ),
      readableNotes =
        listOf(
          "Three tests for using an emergency fund: Is it Unexpected? Necessary? Urgent?",
          "Emergency savings must be safe and accessible (liquid)—never locked in risky assets.",
          "Having even a small buffer removes the temptation to borrow from friends or sketchy apps.",
        ),
      keyTakeaways =
        listOf(
          "Use emergency money only if it is Unexpected, Necessary, and Urgent.",
          "A flash sale or concert ticket is a Want, not an emergency.",
          "Rebuild your emergency buffer right after using it.",
        ),
      relatedLessonIds = listOf("l2_saving_goals", "l4_insurance"),
      quizQuestions =
        listOf(
          QuizQuestion(
            id = "q2_es1",
            prompt = "Which situation justifies using your Emergency Savings?",
            options =
              listOf(
                "A 40% flash sale on wireless earbuds",
                "Urgently repairing your spectacles before an exam",
                "Buying pizza for a weekend cricket match",
                "Pre-ordering a new video game",
              ),
            correctIndex = 1,
            explanation = "Broken spectacles before an exam are unexpected, necessary, and urgent.",
          ),
          QuizQuestion(
            id = "q2_es2",
            prompt = "Why should an emergency fund be 'liquid' (easy to access quickly)?",
            options =
              listOf(
                "So it can evaporate easily",
                "Because emergencies require cash immediately without waiting weeks",
                "So you can spend it on snacks faster",
                "Because banks forbid keeping cash",
              ),
            correctIndex = 1,
            explanation = "Liquidity means you can access your money quickly at full value when urgent needs strike.",
          ),
          QuizQuestion(
            id = "q2_es3",
            prompt = "What are the 3 questions to check before tapping an emergency fund?",
            options =
              listOf(
                "Trendy, Cheap, Popular",
                "Unexpected, Necessary, Urgent",
                "Fun, Fast, Free",
                "Secret, Risky, Optional",
              ),
            correctIndex = 1,
            explanation = "Only spend emergency savings when the expense is unexpected, necessary, and urgent.",
          ),
        ),
    ),

    // ==================== LEVEL 3: BANKING AND DIGITAL FINANCE ====================
    Lesson(
      id = "l3_what_is_bank",
      levelNumber = 3,
      orderInLevel = 1,
      title = "What Is a Bank?",
      subtitle = "How banks safeguard deposits, connect payments, and lend responsibly",
      estimatedMinutes = 5,
      xpReward = 55,
      minRecommendedAge = 13,
      recommendedLevel = KnowledgeLevel.BEGINNER,
      interests = listOf(LearningInterest.BANKING),
      summary =
        "A bank is a regulated institution that keeps money safe, helps you send/receive payments, and lends deposited funds to businesses and families.",
      coreConcept =
        "Why doesn't a bank just lock your ₹1,000 in a steel box? Because it keeps part of deposits ready for withdrawals and lends the rest to people buying homes or starting businesses. Borrowers pay higher interest, and the bank shares part of that as interest with you!",
      indianExampleTitle = "RBI-Regulated Banks & DICGC Protection",
      indianExampleBody =
        "Whether you walk into SBI, HDFC, ICICI, or India Post Payments Bank, Indian scheduled banks are regulated by the RBI. Deposits up to ₹5 lakh per depositor per bank are insured by DICGC—far safer than keeping cash under a pillow.",
      diagramType = DiagramType.BANK_INTEREST_FLOW,
      videoWalkthroughTitle = "Mini Lesson: Inside How a Bank Works",
      videoChapters =
        listOf(
          VideoChapter("0:00", "Safe Keeping", "Banks protect cash from theft, fire, and loss."),
          VideoChapter("0:35", "The Interest Bridge", "Depositors earn ~3–7%, borrowers pay ~8–12%; the gap funds banking."),
          VideoChapter("1:10", "Regulation Matters", "Only trust banks regulated by RBI, never unregulated schemes."),
        ),
      readableNotes =
        listOf(
          "Three core roles of a bank: Accept Deposits, Give Loans, and Enable Payments (NEFT, IMPS, UPI, Cards).",
          "Bank deposits in India are supervised by the Reserve Bank of India (RBI).",
          "Keep banking passwords and PINs private—even bank staff never ask for them.",
        ),
      keyTakeaways =
        listOf(
          "Banks safely store money, process payments, and lend responsibly.",
          "Banks earn a spread between loan interest and deposit interest.",
          "RBI regulation and DICGC insurance make regulated banks trustworthy.",
        ),
      relatedLessonIds = listOf("l3_savings_accounts", "l3_interest"),
      quizQuestions =
        listOf(
          QuizQuestion(
            id = "q3_bk1",
            prompt = "How can banks afford to pay interest on your savings account?",
            options =
              listOf(
                "They print extra notes in the basement",
                "They lend money to borrowers at a higher interest rate and share part of it",
                "They charge students ₹500 per login",
                "They invest everything in lottery tickets",
              ),
            correctIndex = 1,
            explanation =
              "Banks earn interest from loans to businesses and families, and pass a portion back to depositors.",
          ),
          QuizQuestion(
            id = "q3_bk2",
            prompt = "Who regulates banks in India to protect depositors?",
            options =
              listOf(
                "Reserve Bank of India (RBI)",
                "Board of Control for Cricket in India",
                "Local shopping malls",
                "Social media influencers",
              ),
            correctIndex = 0,
            explanation = "The RBI supervises Indian banks and sets safety rules.",
          ),
          QuizQuestion(
            id = "q3_bk3",
            prompt = "Why is a bank account safer than keeping ₹10,000 cash in a school cupboard?",
            options =
              listOf(
                "Cash in a cupboard earns high interest",
                "Banks protect against theft/loss, pay interest, and insure eligible deposits",
                "Cupboards automatically convert rupees to dollars",
                "Banks never require a PIN",
              ),
            correctIndex = 1,
            explanation = "Regulated banks offer physical security, digital records, and deposit insurance.",
          ),
        ),
    ),
    Lesson(
      id = "l3_savings_accounts",
      levelNumber = 3,
      orderInLevel = 2,
      title = "Savings Accounts",
      subtitle = "Minor accounts, KYC, passbooks, and Fixed Deposits",
      estimatedMinutes = 5,
      xpReward = 55,
      minRecommendedAge = 13,
      recommendedLevel = KnowledgeLevel.BEGINNER,
      interests = listOf(LearningInterest.BANKING, LearningInterest.SAVING_MONEY),
      summary =
        "A savings account lets you store money safely, earn modest interest, and track every transaction. Indian teens aged 10+ can even hold minor accounts with parent/guardian guidance.",
      coreConcept =
        "Unlike a Current Account (used by businesses for frequent daily transfers with 0% interest), a Savings Account pays interest (usually ~2.7% to 4% per year in major banks). A Fixed Deposit (FD) locks money for a set period to earn higher interest (~6%–7.5%).",
      indianExampleTitle = "Minor Savings Accounts in India (10+ Years)",
      indianExampleBody =
        "Under RBI rules, students above 10 years old can open an independently operated minor savings account (with daily transaction caps set by banks and parental consent). You get a passbook, optional debit card, and learn real banking safely!",
      diagramType = DiagramType.BANK_INTEREST_FLOW,
      videoWalkthroughTitle = "Mini Lesson: Savings Account vs Fixed Deposit",
      videoChapters =
        listOf(
          VideoChapter("0:00", "Savings Account", "High liquidity, ~3% interest, ideal for everyday savings."),
          VideoChapter("0:40", "Fixed Deposit (FD)", "Locked for 6 months–5 years, earns higher interest."),
          VideoChapter("1:15", "KYC & Passbook", "Know Your Customer verifies identity to prevent fraud."),
        ),
      readableNotes =
        listOf(
          "KYC (Know Your Customer) uses documents like Aadhaar/PAN/School ID to keep banking safe from fraud.",
          "Check minimum balance rules—zero-balance (BSBDA) or student accounts avoid penalty fees.",
          "Never share account numbers, debit card CVV, or OTPs online.",
        ),
      keyTakeaways =
        listOf(
          "Savings accounts combine safety, liquidity, and modest interest.",
          "Minor accounts let teens 10+ learn banking with safe limits.",
          "Fixed Deposits pay more interest when you don't need cash immediately.",
        ),
      safetyNote = "FinPath never asks for your bank account number, card details, or Aadhaar.",
      relatedLessonIds = listOf("l3_interest", "l3_upi_digital"),
      quizQuestions =
        listOf(
          QuizQuestion(
            id = "q3_sa1",
            prompt = "Which account type is designed for individuals to save money and earn interest while keeping easy access?",
            options =
              listOf(
                "Business Current Account",
                "Savings Account",
                "Credit Card Loan",
                "Shopping Gift Voucher",
              ),
            correctIndex = 1,
            explanation = "Savings accounts offer safe storage, easy access, and interest for individuals.",
          ),
          QuizQuestion(
            id = "q3_sa2",
            prompt = "How does a Fixed Deposit (FD) generally differ from a regular Savings Account?",
            options =
              listOf(
                "FD locks money for a fixed time and typically pays higher interest",
                "FD pays 0% interest",
                "FD can only be used for buying snacks",
                "Savings accounts cannot accept deposits",
              ),
            correctIndex = 0,
            explanation = "In exchange for keeping your funds locked for a term, banks offer higher FD interest.",
          ),
          QuizQuestion(
            id = "q3_sa3",
            prompt = "Why do banks ask for KYC (Know Your Customer) when opening an account?",
            options =
              listOf(
                "To post student photos on social media",
                "To verify identity and prevent financial fraud or fake accounts",
                "To guess your favourite colour",
                "To charge extra hidden fees",
              ),
            correctIndex = 1,
            explanation = "KYC ensures every bank account belongs to a verified real person.",
          ),
        ),
    ),
    Lesson(
      id = "l3_interest",
      levelNumber = 3,
      orderInLevel = 3,
      title = "Understanding Interest",
      subtitle = "The price of borrowing—and the reward for saving",
      estimatedMinutes = 5,
      xpReward = 55,
      minRecommendedAge = 13,
      recommendedLevel = KnowledgeLevel.BASIC,
      interests = listOf(LearningInterest.BANKING, LearningInterest.PERSONAL_FINANCE),
      summary =
        "Interest is the extra money paid for using someone else's money—either earned by you as a saver or paid by you as a borrower.",
      coreConcept =
        "Simple Interest uses a straightforward formula: SI = (P × R × T) ÷ 100, where P is Principal (starting amount), R is annual Rate (%), and T is Time (years). Knowing how interest works helps you spot both great savings options and expensive debt.",
      indianExampleTitle = "₹5,000 in a Fixed Deposit at 7% p.a.",
      indianExampleBody =
        "Suppose you put ₹5,000 (Principal) in a 2-year deposit earning 7% simple interest per year. Each year earns ₹350 (5000 × 7 ÷ 100). After 2 years, you earn ₹700 interest, turning ₹5,000 into ₹5,700!",
      diagramType = DiagramType.COMPOUND_VS_SIMPLE,
      videoWalkthroughTitle = "Mini Lesson: Simple Interest Formula Made Easy",
      videoChapters =
        listOf(
          VideoChapter("0:00", "P, R, and T", "Principal = starting ₹, Rate = % per year, Time = years."),
          VideoChapter("0:35", "Worked Example", "₹2,000 at 5% for 3 years = (2000×5×3)/100 = ₹300."),
          VideoChapter("1:10", "Interest Works Both Ways", "Good when you save; costly when you borrow!"),
        ),
      readableNotes =
        listOf(
          "Principal (P): The initial sum deposited or borrowed.",
          "Rate (R): Percentage charged or paid per annum (p.a. = per year).",
          "Use FinPath's Practice tab > Simple Interest Calculator to experiment with P, R, and T!",
        ),
      keyTakeaways =
        listOf(
          "Simple Interest = (Principal × Rate × Time) ÷ 100.",
          "Higher interest rates help savers, but hurt borrowers.",
          "Always check if an interest rate is quoted 'per year' or 'per month'!",
        ),
      relatedLessonIds = listOf("l4_compound_interest", "l4_loans_borrowing"),
      quizQuestions =
        listOf(
          QuizQuestion(
            id = "q3_int1",
            prompt = "Using Simple Interest (P × R × T ÷ 100), what is the interest on ₹1,000 at 6% per year for 2 years?",
            options = listOf("₹60", "₹120", "₹160", "₹600"),
            correctIndex = 1,
            explanation = "(1000 × 6 × 2) ÷ 100 = ₹120.",
          ),
          QuizQuestion(
            id = "q3_int2",
            prompt = "What does 'p.a.' stand for in '7% p.a.'?",
            options = listOf("Per account", "Per annum (per year)", "Pay always", "Personal allowance"),
            correctIndex = 1,
            explanation = "Per annum means 'for each year'.",
          ),
          QuizQuestion(
            id = "q3_int3",
            prompt = "When is a high interest rate GOOD for you?",
            options =
              listOf(
                "When you are borrowing a loan",
                "When you are earning interest on your savings or FD",
                "When you miss a bill payment",
                "Never",
              ),
            correctIndex = 1,
            explanation = "As a saver, higher interest grows your money faster.",
          ),
        ),
    ),
    Lesson(
      id = "l3_upi_digital",
      levelNumber = 3,
      orderInLevel = 4,
      title = "UPI and Digital Payments",
      subtitle = "How India's instant payment rail works in seconds",
      estimatedMinutes = 5,
      xpReward = 60,
      minRecommendedAge = 13,
      recommendedLevel = KnowledgeLevel.BEGINNER,
      interests = listOf(LearningInterest.DIGITAL_PAYMENTS_UPI, LearningInterest.BANKING),
      summary =
        "UPI (Unified Payments Interface) lets bank accounts transfer rupees instantly 24×7 using a UPI ID or QR code—without sharing bank account numbers.",
      coreConcept =
        "Built by NPCI in India, UPI connects multiple banks on one common network. When you scan a shop's QR code, enter the amount, and confirm with your secret UPI PIN, money moves directly from your bank account to the shop's bank account.",
      indianExampleTitle = "Paying ₹45 at a Bookshop via QR Code",
      indianExampleBody =
        "At a neighbourhood stationery shop, scanning the counter QR shows the shop's verified name ('Sharma Book Depot'). You verify the name and ₹45 amount, type your 4/6-digit UPI PIN, and receive an instant confirmation.",
      diagramType = DiagramType.UPI_SAFETY_SHIELD,
      videoWalkthroughTitle = "Mini Lesson: Behind a 2-Second UPI Tap",
      videoChapters =
        listOf(
          VideoChapter("0:00", "What Is a UPI ID?", "An alias like name@bank that hides your account number."),
          VideoChapter("0:35", "QR Codes & Verification", "Always check the merchant name before paying."),
          VideoChapter("1:10", "UPI Circle & Teen Limits", "Minors can learn under parental limits or UPI Lite."),
        ),
      readableNotes =
        listOf(
          "NPCI (National Payments Corporation of India) operates UPI.",
          "UPI Lite allows small offline/fast payments without cluttering bank statements, backed by a wallet balance.",
          "Golden rule: You ONLY enter a UPI PIN to SEND money, NEVER to RECEIVE money!",
        ),
      keyTakeaways =
        listOf(
          "UPI transfers money directly between bank accounts instantly.",
          "A UPI PIN is ONLY for paying money out—never for receiving.",
          "Always double-check receiver name and ₹ amount before entering PIN.",
        ),
      safetyNote = "Never enter your UPI PIN anywhere except inside your trusted banking/UPI app payment screen.",
      relatedLessonIds = listOf("l3_online_safety", "l6_financial_scams"),
      quizQuestions =
        listOf(
          QuizQuestion(
            id = "q3_upi1",
            prompt = "Which organisation built and operates UPI in India?",
            options =
              listOf(
                "NPCI (National Payments Corporation of India)",
                "CBSE",
                "ISRO",
                "BCCI",
              ),
            correctIndex = 0,
            explanation = "NPCI developed and manages the Unified Payments Interface (UPI).",
          ),
          QuizQuestion(
            id = "q3_upi2",
            prompt = "When do you need to enter your secret UPI PIN?",
            options =
              listOf(
                "Every time someone sends YOU prize money",
                "Only when YOU are sending/paying money out",
                "When scanning a restaurant menu QR",
                "When reading a friend's WhatsApp message",
              ),
            correctIndex = 1,
            explanation = "Receiving money NEVER requires a UPI PIN or scanning a QR code.",
          ),
          QuizQuestion(
            id = "q3_upi3",
            prompt = "Before typing your UPI PIN at a shop, what must you check on screen?",
            options =
              listOf(
                "The shop's colour theme",
                "The verified receiver name and exact ₹ amount",
                "How many followers the shop has",
                "Your friend's battery percentage",
              ),
            correctIndex = 1,
            explanation = "Always confirm the recipient name and rupee amount before authorizing.",
          ),
        ),
    ),
    Lesson(
      id = "l3_online_safety",
      levelNumber = 3,
      orderInLevel = 5,
      title = "Online Payment Safety",
      subtitle = "Protect OTPs, PINs, QR codes, and spot phishing traps",
      estimatedMinutes = 5,
      xpReward = 65,
      minRecommendedAge = 13,
      recommendedLevel = KnowledgeLevel.BEGINNER,
      interests = listOf(LearningInterest.DIGITAL_PAYMENTS_UPI, LearningInterest.FINANCIAL_SECURITY),
      summary =
        "Digital convenience is safe only when you guard four keys: UPI PIN, OTP, passwords, and unknown links.",
      coreConcept =
        "Hackers rarely 'break' bank encryption—they trick people into handing over OTPs, scanning 'collect' QR codes, or installing screen-sharing apps. Learning the 5 Golden Safety Rules protects you and your whole family.",
      indianExampleTitle = "The 'OLX / Marketplace Receive QR' Trap",
      indianExampleBody =
        "Someone wants to buy your old cycle online and sends a QR code saying 'Scan and enter PIN to receive ₹2,500'. That's a classic scam! Scanning and entering a PIN SENDS ₹2,500 out of your account instead of putting it in.",
      diagramType = DiagramType.UPI_SAFETY_SHIELD,
      videoWalkthroughTitle = "Mini Lesson: 5 Digital Safety Rules Every Teen Should Know",
      videoChapters =
        listOf(
          VideoChapter("0:00", "Rule 1: PIN = Pay Only", "Never enter PIN or scan QR to receive money."),
          VideoChapter("0:30", "Rule 2: Guard OTPs", "No bank, courier, or cashback scheme ever needs your OTP."),
          VideoChapter("1:00", "Rule 3: No Screen-Sharing", "Never install remote access apps for 'customer care'."),
        ),
      readableNotes =
        listOf(
          "Never click shortened 'prize won' or 'KYC blocked' SMS links—open the official app directly instead.",
          "Enable app lock / biometric lock on payment apps and keep phone OS updated.",
          "In India, call 1930 or visit cybercrime.gov.in immediately if someone falls victim to online financial fraud.",
        ),
      keyTakeaways =
        listOf(
          "Never share OTPs, CVV, or UPI PIN with anyone—including 'customer support'.",
          "Receiving money never requires scanning a QR or entering a PIN.",
          "Report cyber financial fraud fast via India's 1930 helpline.",
        ),
      safetyNote = "Help your parents and grandparents stay safe too—share the 'PIN is only to pay' rule at home!",
      relatedLessonIds = listOf("l6_financial_scams", "l3_upi_digital"),
      quizQuestions =
        listOf(
          QuizQuestion(
            id = "q3_os1",
            prompt = "A stranger sends a QR code on WhatsApp to 'receive your ₹500 cashback'. What should you do?",
            options =
              listOf(
                "Scan it quickly and type your UPI PIN",
                "Refuse and block—receiving money never needs scanning a QR or entering PIN",
                "Forward it to classmates",
                "Try with ₹10 first",
              ),
            correctIndex = 1,
            explanation = "QR + PIN always debits money from you. This is a common UPI collect scam.",
          ),
          QuizQuestion(
            id = "q3_os2",
            prompt = "An SMS says 'Your bank KYC expired today, click bit.ly/kyc-fix'. What is safest?",
            options =
              listOf(
                "Click the link and fill in card details",
                "Ignore the link and check directly inside the official bank app or branch",
                "Reply with your OTP",
                "Install the APK sent in the message",
              ),
            correctIndex = 1,
            explanation = "Phishing links mimic banks. Always verify through official apps or branches.",
          ),
          QuizQuestion(
            id = "q3_os3",
            prompt = "What is India's national helpline number to report online financial fraud quickly?",
            options = listOf("1930", "9999", "1234", "5555"),
            correctIndex = 0,
            explanation = "1930 (and cybercrime.gov.in) is India's official cyber fraud reporting helpline.",
          ),
        ),
    ),
  )
