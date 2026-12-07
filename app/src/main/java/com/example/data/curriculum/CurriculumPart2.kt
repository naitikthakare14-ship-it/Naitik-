package com.example.data.curriculum

import com.example.data.model.DiagramType
import com.example.data.model.KnowledgeLevel
import com.example.data.model.LearningInterest
import com.example.data.model.Lesson
import com.example.data.model.QuizQuestion
import com.example.data.model.VideoChapter

internal val levels4To6Lessons: List<Lesson> =
  listOf(
    // ==================== LEVEL 4: PERSONAL FINANCE ====================
    Lesson(
      id = "l4_inflation",
      levelNumber = 4,
      orderInLevel = 1,
      title = "Inflation & Rising Prices",
      subtitle = "Why ₹100 buys less today than 10 years ago",
      estimatedMinutes = 5,
      xpReward = 65,
      minRecommendedAge = 14,
      recommendedLevel = KnowledgeLevel.BASIC,
      interests = listOf(LearningInterest.PERSONAL_FINANCE, LearningInterest.INVESTING_CONCEPTS),
      summary =
        "Inflation is the gradual rise in prices over time, which reduces the purchasing power of idle cash.",
      coreConcept =
        "If food, books, and bus tickets rise by ~6% a year, cash sitting in a drawer stays ₹100 on paper while buying fewer items. To protect purchasing power over long periods, savings must earn returns that at least keep pace with inflation.",
      indianExampleTitle = "The School Samosa & Auto Fare Check",
      indianExampleBody =
        "Ten years ago, a plate of samosas might have cost ₹10 and an auto ride ₹20. Today they often cost ₹20–₹30 and ₹40+. Your ₹100 note didn't shrink in size, but what it can buy shrank—that's inflation!",
      diagramType = DiagramType.INFLATION_EROSION,
      videoWalkthroughTitle = "Mini Lesson: Purchasing Power vs Price Tag",
      videoChapters =
        listOf(
          VideoChapter("0:00", "What Is Inflation?", "General increase in prices across everyday goods and services."),
          VideoChapter("0:35", "Real Return", "If FD pays 6.5% and inflation is 5%, real growth is ~1.5%."),
          VideoChapter("1:10", "Why Cash Loses Value", "Cash under a mattress earns 0% and falls behind rising costs."),
        ),
      readableNotes =
        listOf(
          "In India, Consumer Price Index (CPI) measures inflation across food, fuel, education, and housing.",
          "Real Return ≈ Interest/Return Rate − Inflation Rate.",
          "For short-term needs (under 1 year), safety beats beating inflation; for 5+ year goals, beating inflation matters.",
        ),
      keyTakeaways =
        listOf(
          "Inflation reduces what each rupee can buy over time.",
          "Cash kept idle at 0% loses purchasing power every year.",
          "Compare returns against inflation ('real return').",
        ),
      relatedLessonIds = listOf("l4_compound_interest", "l5_mutual_funds"),
      quizQuestions =
        listOf(
          QuizQuestion(
            id = "q4_inf1",
            prompt = "If inflation is 6% this year and your cash jar earns 0%, what happens to your purchasing power?",
            options =
              listOf(
                "It increases by 6%",
                "It decreases—your cash buys less than before",
                "It doubles",
                "Nothing changes at all",
              ),
            correctIndex = 1,
            explanation = "Rising prices mean idle cash buys fewer goods over time.",
          ),
          QuizQuestion(
            id = "q4_inf2",
            prompt = "If a deposit earns 7% interest while inflation is 5%, what is the approximate real return?",
            options = listOf("12%", "2%", "35%", "0%"),
            correctIndex = 1,
            explanation = "Real return is roughly Return (7%) − Inflation (5%) = 2%.",
          ),
          QuizQuestion(
            id = "q4_inf3",
            prompt = "How is everyday inflation commonly tracked in India?",
            options =
              listOf(
                "Consumer Price Index (CPI)",
                "School attendance register",
                "Cricket run rate",
                "Pin code directory",
              ),
            correctIndex = 0,
            explanation = "CPI tracks price changes in a basket of everyday household goods and services.",
          ),
        ),
    ),
    Lesson(
      id = "l4_compound_interest",
      levelNumber = 4,
      orderInLevel = 2,
      title = "Compound Interest",
      subtitle = "How earning interest on interest creates snowball growth",
      estimatedMinutes = 6,
      xpReward = 70,
      minRecommendedAge = 14,
      recommendedLevel = KnowledgeLevel.BASIC,
      interests = listOf(LearningInterest.PERSONAL_FINANCE, LearningInterest.INVESTING_CONCEPTS),
      summary =
        "Compound interest pays returns not only on your starting money, but also on the interest already earned—making time your biggest superpower.",
      coreConcept =
        "With Simple Interest, ₹10,000 at 10% earns ₹1,000 every single year. With Compound Interest, Year 1 earns ₹1,000 (total ₹11,000), Year 2 earns 10% of ₹11,000 = ₹1,100 (total ₹12,100), and by Year 20 it grows to ₹67,275! Also remember the Rule of 72: 72 ÷ rate ≈ years to double.",
      indianExampleTitle = "Starting at Age 16 vs Age 26",
      indianExampleBody =
        "Teens have something adults can't buy: TIME. Even ₹500/month saved consistently across decades benefits dramatically from compounding compared to starting 10 years later. Remember: compounding works against you on unpaid loans too!",
      diagramType = DiagramType.COMPOUND_VS_SIMPLE,
      videoWalkthroughTitle = "Mini Lesson: The Snowball Curve & Rule of 72",
      videoChapters =
        listOf(
          VideoChapter("0:00", "Simple vs Compound", "Flat line vs curving upward snowball."),
          VideoChapter("0:40", "The Rule of 72", "At 8% annual return, 72 ÷ 8 = ~9 years to double."),
          VideoChapter("1:15", "Double-Edged Sword", "Great for savings; dangerous on high-interest credit card debt."),
        ),
      readableNotes =
        listOf(
          "Formula: A = P × (1 + r/n)^(n×t).",
          "Rule of 72 gives a quick mental estimate of doubling time: 72 ÷ Annual Rate (%).",
          "Try FinPath's Practice tab > Compound Interest Calculator to compare Simple vs Compound growth!",
        ),
      keyTakeaways =
        listOf(
          "Compound interest earns 'interest on interest'.",
          "Time is the biggest multiplier—starting small early beats starting huge late.",
          "Avoid compounding debt on high-rate loans or credit cards.",
        ),
      relatedLessonIds = listOf("l3_interest", "l4_loans_borrowing"),
      quizQuestions =
        listOf(
          QuizQuestion(
            id = "q4_ci1",
            prompt = "What makes Compound Interest grow faster than Simple Interest over time?",
            options =
              listOf(
                "You earn interest on both your principal AND past accumulated interest",
                "Banks give free movie tickets each year",
                "The interest rate jumps to 100% after 1 year",
                "Time becomes shorter",
              ),
            correctIndex = 0,
            explanation = "Earning returns on previously earned returns creates exponential growth.",
          ),
          QuizQuestion(
            id = "q4_ci2",
            prompt = "Using the Rule of 72, roughly how many years does money take to double at 9% annual compounding?",
            options = listOf("4 years", "8 years", "12 years", "18 years"),
            correctIndex = 1,
            explanation = "72 ÷ 9 = 8 years approximately.",
          ),
          QuizQuestion(
            id = "q4_ci3",
            prompt = "Which factor boosts compound growth most powerfully over the long run?",
            options =
              listOf(
                "Starting early and staying patient over many years",
                "Withdrawing everything every 3 months",
                "Borrowing at 24% interest",
                "Ignoring fees completely",
              ),
            correctIndex = 0,
            explanation = "Time is the exponent in the compounding formula—more years create massive curvature.",
          ),
        ),
    ),
    Lesson(
      id = "l4_loans_borrowing",
      levelNumber = 4,
      orderInLevel = 3,
      title = "Loans and Borrowing",
      subtitle = "EMIs, education loans, and why 'Buy Now, Pay Later' needs caution",
      estimatedMinutes = 5,
      xpReward = 65,
      minRecommendedAge = 15,
      recommendedLevel = KnowledgeLevel.BASIC,
      interests = listOf(LearningInterest.PERSONAL_FINANCE, LearningInterest.BANKING),
      summary =
        "A loan lets you use money today and repay it with interest via EMIs. Productive loans (like education) can build your future; impulse borrowing traps you.",
      coreConcept =
        "EMI (Equated Monthly Instalment) is the fixed monthly payment covering part of the loan principal plus interest. Good credit habits—paying on time—build a strong credit score (like CIBIL in India). Beware of instant app loans or 'No-Cost EMI' traps that encourage overspending.",
      indianExampleTitle = "Education Loan vs Impulse Gadget EMI",
      indianExampleBody =
        "Taking an education loan from a nationalised bank for college tuition helps you earn higher income later. Taking a high-interest loan for a flashy phone that loses value in a year leaves you paying extra ₹ long after the excitement fades.",
      diagramType = DiagramType.BANK_INTEREST_FLOW,
      videoWalkthroughTitle = "Mini Lesson: Good Debt vs Costly Debt",
      videoChapters =
        listOf(
          VideoChapter("0:00", "What Is an EMI?", "Principal + Interest divided into monthly instalments."),
          VideoChapter("0:35", "Productive vs Consumptive Loans", "Education/skill investment vs short-lived lifestyle wants."),
          VideoChapter("1:10", "Credit Score Basics", "Paying on time builds trust; late fees damage records."),
        ),
      readableNotes =
        listOf(
          "Always calculate Total Repayment = EMI × Number of Months, not just the monthly EMI.",
          "Credit cards charge 30%–45% annual interest if bills aren't paid in full on time!",
          "Minors under 18 cannot legally sign loan contracts—avoid unofficial peer lending or shady loan apps.",
        ),
      keyTakeaways =
        listOf(
          "Every loan costs more than the sticker price because of interest.",
          "Check total repayment cost, not just 'low monthly EMI'.",
          "Never borrow for Wants; reserve borrowing for vital long-term needs.",
        ),
      safetyNote = "Stay away from unverified instant loan apps—many charge hidden fees and misuse phone contacts.",
      relatedLessonIds = listOf("l4_compound_interest", "l6_responsible_decisions"),
      quizQuestions =
        listOf(
          QuizQuestion(
            id = "q4_lb1",
            prompt = "What does EMI stand for?",
            options =
              listOf(
                "Easy Money Income",
                "Equated Monthly Instalment",
                "Extra Market Interest",
                "Electronic Money Identity",
              ),
            correctIndex = 1,
            explanation = "EMI is the fixed monthly repayment combining principal and interest.",
          ),
          QuizQuestion(
            id = "q4_lb2",
            prompt = "Why can buying a ₹15,000 gadget on a 24% interest loan be risky?",
            options =
              listOf(
                "The phone stops working immediately",
                "You end up paying far more than ₹15,000 for an item that loses value",
                "The bank gives you bonus interest",
                "EMIs are completely free always",
              ),
            correctIndex = 1,
            explanation = "High interest inflates the total cost while gadgets depreciate quickly.",
          ),
          QuizQuestion(
            id = "q4_lb3",
            prompt = "Which is generally considered a productive reason for a future loan?",
            options =
              listOf(
                "Concert VIP tickets",
                "Higher education at a recognised college",
                "Video game skins",
                "Luxury vacation",
              ),
            correctIndex = 1,
            explanation = "Education builds lifelong earning capability, whereas lifestyle purchases don't.",
          ),
        ),
    ),
    Lesson(
      id = "l4_insurance",
      levelNumber = 4,
      orderInLevel = 4,
      title = "Insurance Basics",
      subtitle = "Sharing big unexpected risks through small premiums",
      estimatedMinutes = 5,
      xpReward = 65,
      minRecommendedAge = 15,
      recommendedLevel = KnowledgeLevel.BASIC,
      interests = listOf(LearningInterest.PERSONAL_FINANCE, LearningInterest.FINANCIAL_SECURITY),
      summary =
        "Insurance protects families from huge financial shocks—like hospital bills or accidents—by paying a small regular fee called a premium.",
      coreConcept =
        "If 1,000 families each pay a small annual premium into a shared pool, the insurer covers the massive medical bill if 5 families face sudden hospitalisation. Insurance is for PROTECTION, not getting rich.",
      indianExampleTitle = "Health Insurance vs Paying ₹3 Lakh Hospital Bill",
      indianExampleBody =
        "One unexpected dengue hospitalisation or surgery in a city hospital can wipe out years of a family's savings. A family health policy (or government schemes like Ayushman Bharat for eligible families) absorbs that shock so savings stay intact.",
      diagramType = DiagramType.SAVING_GOAL_LADDER,
      videoWalkthroughTitle = "Mini Lesson: Premium, Cover & Claim Explained",
      videoChapters =
        listOf(
          VideoChapter("0:00", "How Risk Pooling Works", "Many pay a little so nobody faces ruin alone."),
          VideoChapter("0:35", "Key Insurance Types", "Health, Term Life (for earning parents), and Vehicle (mandatory in India)."),
          VideoChapter("1:10", "Watch Out for Exclusions", "Read waiting periods and co-pay clauses carefully."),
        ),
      readableNotes =
        listOf(
          "Premium: Regular fee paid for coverage. Sum Insured / Cover: Maximum amount the insurer pays.",
          "IRDAI (Insurance Regulatory and Development Authority of India) regulates insurers in India.",
          "Term life insurance is pure protection for families whose earning members support dependents.",
        ),
      keyTakeaways =
        listOf(
          "Insurance transfers catastrophic financial risk off your family.",
          "Health insurance protects savings before investing even begins.",
          "Keep protection (insurance) separate from high-return investing.",
        ),
      relatedLessonIds = listOf("l2_emergency_savings", "l4_financial_planning"),
      quizQuestions =
        listOf(
          QuizQuestion(
            id = "q4_ins1",
            prompt = "What is the main purpose of insurance?",
            options =
              listOf(
                "Doubling pocket money in 6 months",
                "Protecting against major unexpected financial losses like medical bills",
                "Avoiding school exams",
                "Buying luxury items on discount",
              ),
            correctIndex = 1,
            explanation = "Insurance shields families from large, unpredictable financial shocks.",
          ),
          QuizQuestion(
            id = "q4_ins2",
            prompt = "What do you call the regular amount paid to keep an insurance policy active?",
            options = listOf("Dividend", "Premium", "Brokerage", "Inflation"),
            correctIndex = 1,
            explanation = "Policyholders pay a premium for insurance protection.",
          ),
          QuizQuestion(
            id = "q4_ins3",
            prompt = "Which body regulates insurance companies in India?",
            options = listOf("IRDAI", "NCERT", "TRAI", "UGC"),
            correctIndex = 0,
            explanation = "IRDAI oversees and regulates the Indian insurance sector.",
          ),
        ),
    ),
    Lesson(
      id = "l4_financial_planning",
      levelNumber = 4,
      orderInLevel = 5,
      title = "Financial Planning",
      subtitle = "Putting budget, safety, goals, and growth in the right order",
      estimatedMinutes = 5,
      xpReward = 70,
      minRecommendedAge = 15,
      recommendedLevel = KnowledgeLevel.INTERMEDIATE,
      interests = listOf(LearningInterest.PERSONAL_FINANCE, LearningInterest.BUDGETING),
      summary =
        "Financial planning is your step-by-step map: track cashflow, build an emergency buffer, protect with insurance, and match goals to the right timeline.",
      coreConcept =
        "Just like building a house needs a foundation before paint, money needs an order: (1) Budget & Spend Less than You Earn, (2) Emergency Fund, (3) Protection/Insurance, (4) Goal-based Saving & Long-term Investing.",
      indianExampleTitle = "Planning for Class 12 & College Transition",
      indianExampleBody =
        "At 16, Meera plans 2 years ahead: her monthly pocket money covers daily needs, she keeps ₹1,500 emergency cash, and sets aside ₹400/month toward a college laptop—instead of scrambling two weeks before admission.",
      diagramType = DiagramType.SAVING_GOAL_LADDER,
      videoWalkthroughTitle = "Mini Lesson: The Financial Pyramid",
      videoChapters =
        listOf(
          VideoChapter("0:00", "Base Layer: Cashflow", "Budgeting ensures positive monthly savings."),
          VideoChapter("0:35", "Middle Layer: Protection", "Emergency fund + health cover prevent setbacks."),
          VideoChapter("1:10", "Top Layer: Growth", "Long-term goals aligned to inflation-beating assets."),
        ),
      readableNotes =
        listOf(
          "Match timeline to safety: Money needed within 1–2 years belongs in safe savings/FDs, never volatile markets.",
          "Revisit your financial plan every 6 months or when school/college expenses change.",
          "Good planning reduces money anxiety and helps you make confident decisions.",
        ),
      keyTakeaways =
        listOf(
          "Build emergency safety before chasing higher returns.",
          "Match every goal's timeline to the right type of account or asset.",
          "Small, consistent habits beat complicated spreadsheets.",
        ),
      relatedLessonIds = listOf("l5_risk_diversification", "l6_responsible_decisions"),
      quizQuestions =
        listOf(
          QuizQuestion(
            id = "q4_fp1",
            prompt = "In a healthy financial pyramid, what should you build BEFORE investing in risky assets?",
            options =
              listOf(
                "A stable budget and emergency savings buffer",
                "Cryptocurrency tips from strangers",
                "Five credit cards",
                "Grey market IPO bids",
              ),
            correctIndex = 0,
            explanation = "Cashflow stability and emergency savings protect you from forced losses.",
          ),
          QuizQuestion(
            id = "q4_fp2",
            prompt = "You need ₹8,000 for college admission fees in 4 months. Where should that money sit?",
            options =
              listOf(
                "Volatile shares that could drop 30% tomorrow",
                "A safe, liquid savings account or short-term deposit",
                "An unregulated WhatsApp scheme",
                "Foreign currency speculation",
              ),
            correctIndex = 1,
            explanation = "Short-term goals under 1–2 years require capital safety and liquidity.",
          ),
          QuizQuestion(
            id = "q4_fp3",
            prompt = "How often should a student review their financial plan?",
            options =
              listOf(
                "Never",
                "Every few months or when goals/allowances change",
                "Every 20 years",
                "Every 5 minutes",
              ),
            correctIndex = 1,
            explanation = "Periodic reviews keep your goals aligned without causing screen obsession.",
          ),
        ),
    ),

    // ==================== LEVEL 5: UNDERSTANDING INVESTMENTS ====================
    Lesson(
      id = "l5_shares",
      levelNumber = 5,
      orderInLevel = 1,
      title = "What Are Shares?",
      subtitle = "Owning tiny slices of real businesses (concepts only)",
      estimatedMinutes = 5,
      xpReward = 75,
      minRecommendedAge = 15,
      recommendedLevel = KnowledgeLevel.INTERMEDIATE,
      interests = listOf(LearningInterest.INVESTING_CONCEPTS),
      summary =
        "A share (stock) represents a small fraction of ownership in a company. Shareholders benefit if the business grows long-term—but also face losses if it struggles.",
      coreConcept =
        "Suppose a bakery needs money to open 5 more outlets and divides ownership into 1,000 equal shares. Buying 10 shares makes you a 1% part-owner. Returns can come from share price rising (capital appreciation) or profit payouts (dividends)—neither is guaranteed.",
      indianExampleTitle = "Everyday Brands Around You",
      indianExampleBody =
        "The biscuit packet in your kitchen, the mobile tower carrying your call, or the software company your cousin works at may be public companies whose ownership is split into millions of shares. In India, you must be 18+ with PAN & KYC to open your own Demat account.",
      diagramType = DiagramType.INVESTMENT_SPECTRUM,
      videoWalkthroughTitle = "Mini Lesson: Shares = Real Businesses, Not Lottery Tickets",
      videoChapters =
        listOf(
          VideoChapter("0:00", "Ownership Slice", "Shareholders own a tiny piece of a company's profits and assets."),
          VideoChapter("0:35", "Two Ways Shares Can Pay", "Price growth over years + occasional dividends."),
          VideoChapter("1:10", "No Guarantees", "Share prices fluctuate daily—companies can also lose value."),
        ),
      readableNotes =
        listOf(
          "Shareholder = part-owner; Bondholder = lender to a company.",
          "Share prices rise and fall based on company earnings, competition, and investor expectations.",
          "FinPath teaches concepts only—never buy shares based on social media hype or tips.",
        ),
      keyTakeaways =
        listOf(
          "A share is partial ownership in a real business.",
          "Prices fluctuate daily; returns are never guaranteed.",
          "Learning how businesses make money matters more than watching stock tickers.",
        ),
      safetyNote = "Educational only: Minors under 18 cannot trade independently in India, and FinPath provides zero stock tips or recommendations.",
      relatedLessonIds = listOf("l5_stock_market", "l5_risk_diversification"),
      quizQuestions =
        listOf(
          QuizQuestion(
            id = "q5_sh1",
            prompt = "What does buying a share of a company legally represent?",
            options =
              listOf(
                "A guaranteed fixed interest deposit",
                "Partial ownership in that company",
                "A free lifetime discount coupon",
                "A government loan",
              ),
            correctIndex = 1,
            explanation = "Shares represent equity ownership in a business.",
          ),
          QuizQuestion(
            id = "q5_sh2",
            prompt = "What is a 'dividend'?",
            options =
              listOf(
                "A penalty charged by banks",
                "A portion of company profits sometimes shared with shareholders",
                "A type of UPI scam",
                "An electricity bill",
              ),
            correctIndex = 1,
            explanation = "Profitable companies may distribute part of their earnings to shareholders as dividends.",
          ),
          QuizQuestion(
            id = "q5_sh3",
            prompt = "Are share investments guaranteed to give profits every year?",
            options =
              listOf(
                "Yes, always 15%",
                "No—share prices can go down as well as up",
                "Yes, if someone promises it on Telegram",
                "Only on Mondays",
              ),
            correctIndex = 1,
            explanation = "Equity carries market risk; prices can drop significantly.",
          ),
        ),
    ),
    Lesson(
      id = "l5_stock_market",
      levelNumber = 5,
      orderInLevel = 2,
      title = "What Is the Stock Market?",
      subtitle = "An organised marketplace where buyers and sellers meet",
      estimatedMinutes = 5,
      xpReward = 75,
      minRecommendedAge = 15,
      recommendedLevel = KnowledgeLevel.INTERMEDIATE,
      interests = listOf(LearningInterest.INVESTING_CONCEPTS),
      summary =
        "The stock market is a regulated marketplace where investors buy and sell existing shares of listed companies at transparent prices.",
      coreConcept =
        "Think of it like a regulated digital vegetable mandi—except instead of tomatoes, verified participants trade shares of listed companies. Prices move constantly depending on supply and demand (how many want to buy vs sell).",
      indianExampleTitle = "How Prices Move on Market Days",
      indianExampleBody =
        "If an Indian electric scooter maker reports strong sales and happy customers, more investors may want to buy its shares, pushing the price up. If quality problems appear, more people sell and the price drops.",
      diagramType = DiagramType.INVESTMENT_SPECTRUM,
      videoWalkthroughTitle = "Mini Lesson: Primary vs Secondary Market",
      videoChapters =
        listOf(
          VideoChapter("0:00", "Supply & Demand", "More eager buyers lift prices; more sellers lower prices."),
          VideoChapter("0:35", "Indices: Nifty 50 & Sensex", "Baskets of top companies that show overall market mood."),
          VideoChapter("1:10", "Long-Term vs Noise", "Daily swings are noisy; business quality shows over years."),
        ),
      readableNotes =
        listOf(
          "Market Index (like Nifty 50 or BSE Sensex) tracks a representative group of India's largest listed companies.",
          "SEBI (Securities and Exchange Board of India) regulates Indian stock markets to protect investors.",
          "Short-term trading carries high risk of losses; education and patience come first.",
        ),
      keyTakeaways =
        listOf(
          "The stock market matches buyers and sellers transparently.",
          "Indices like Nifty 50 and Sensex summarize broad market movement.",
          "SEBI enforces rules against manipulation and fraud.",
        ),
      safetyNote = "Beware of courses or influencers promising 'guaranteed daily stock market income'.",
      relatedLessonIds = listOf("l5_stock_exchanges", "l5_shares"),
      quizQuestions =
        listOf(
          QuizQuestion(
            id = "q5_sm1",
            prompt = "Which regulatory body oversees India's stock markets to protect investors?",
            options = listOf("SEBI", "RBI", "IRDAI", "TRAI"),
            correctIndex = 0,
            explanation = "SEBI (Securities and Exchange Board of India) regulates capital markets.",
          ),
          QuizQuestion(
            id = "q5_sm2",
            prompt = "What causes a share's price to rise or fall during market hours?",
            options =
              listOf(
                "The weather in Mumbai",
                "Supply and demand between buyers and sellers",
                "A random dice roll by SEBI",
                "Fixed government price stickers",
              ),
            correctIndex = 1,
            explanation = "Market prices reflect continuous buying demand and selling supply.",
          ),
          QuizQuestion(
            id = "q5_sm3",
            prompt = "What do Nifty 50 and Sensex represent?",
            options =
              listOf(
                "Two government savings apps",
                "Market indices tracking groups of major listed Indian companies",
                "Two types of bank ATMs",
                "UPI transaction limits",
              ),
            correctIndex = 1,
            explanation = "Sensex (30 companies) and Nifty 50 (50 companies) act as market barometers.",
          ),
        ),
    ),
    Lesson(
      id = "l5_stock_exchanges",
      levelNumber = 5,
      orderInLevel = 3,
      title = "Stock Exchanges (NSE & BSE)",
      subtitle = "The digital infrastructure behind transparent trades",
      estimatedMinutes = 4,
      xpReward = 70,
      minRecommendedAge = 15,
      recommendedLevel = KnowledgeLevel.INTERMEDIATE,
      interests = listOf(LearningInterest.INVESTING_CONCEPTS),
      summary =
        "Stock exchanges like NSE and BSE provide the electronic platform, strict listing rules, and clearing systems that make trades safe and verifiable.",
      coreConcept =
        "India has two primary national exchanges: BSE (Bombay Stock Exchange, Asia's oldest exchange, founded 1875) and NSE (National Stock Exchange, launched in 1992 with fully electronic trading). Depositories (NSDL & CDSL) hold shares digitally in Demat form.",
      indianExampleTitle = "Dalal Street Heritage to Instant Digital Matching",
      indianExampleBody =
        "Decades ago, brokers shouted orders on a trading floor on Mumbai's Dalal Street and held paper share certificates. Today, NSE and BSE computers match millions of orders in milliseconds with digital records.",
      diagramType = DiagramType.INVESTMENT_SPECTRUM,
      videoWalkthroughTitle = "Mini Lesson: Exchanges, Brokers & Depositories",
      videoChapters =
        listOf(
          VideoChapter("0:00", "BSE & NSE", "Asia's oldest exchange (BSE) & India's largest electronic exchange (NSE)."),
          VideoChapter("0:35", "Demat Accounts", "NSDL and CDSL store shares safely in electronic form."),
          VideoChapter("1:05", "Why Exchanges Matter", "Standard rules protect buyers and sellers from fake trades."),
        ),
      readableNotes =
        listOf(
          "BSE's benchmark index is Sensex; NSE's benchmark index is Nifty 50.",
          "Demat (Dematerialised) simply means holding shares digitally instead of paper.",
          "Always verify that any intermediary is SEBI-registered.",
        ),
      keyTakeaways =
        listOf(
          "NSE and BSE are India's major regulated stock exchanges.",
          "Exchanges ensure fair price discovery and settlement.",
          "Digital shares are stored securely in depositories (CDSL/NSDL).",
        ),
      relatedLessonIds = listOf("l5_stock_market", "l5_ipos"),
      quizQuestions =
        listOf(
          QuizQuestion(
            id = "q5_se1",
            prompt = "Which is Asia's oldest stock exchange, located in Mumbai?",
            options = listOf("NSE", "BSE (Bombay Stock Exchange)", "NASDAQ", "LSE"),
            correctIndex = 1,
            explanation = "BSE was established in 1875, making it Asia's oldest stock exchange.",
          ),
          QuizQuestion(
            id = "q5_se2",
            prompt = "What does 'Demat' mean?",
            options =
              listOf(
                "Deleting money from your bank",
                "Holding financial securities in electronic/digital form instead of paper",
                "A type of pocket money",
                "Double interest",
              ),
            correctIndex = 1,
            explanation = "Dematerialisation converts physical share certificates into digital records.",
          ),
          QuizQuestion(
            id = "q5_se3",
            prompt = "Sensex is the benchmark index of which exchange?",
            options = listOf("BSE", "NSE", "RBI", "NPCI"),
            correctIndex = 0,
            explanation = "Sensex tracks 30 major companies listed on the BSE.",
          ),
        ),
    ),
    Lesson(
      id = "l5_mutual_funds",
      levelNumber = 5,
      orderInLevel = 4,
      title = "Mutual Funds & SIP Concepts",
      subtitle = "Pooling money together for diversification and discipline",
      estimatedMinutes = 5,
      xpReward = 75,
      minRecommendedAge = 15,
      recommendedLevel = KnowledgeLevel.INTERMEDIATE,
      interests = listOf(LearningInterest.INVESTING_CONCEPTS, LearningInterest.PERSONAL_FINANCE),
      summary =
        "A mutual fund pools money from many investors and spreads it across dozens of shares or bonds, managed by professionals or tracking an index.",
      coreConcept =
        "Instead of picking one company (high risk), a mutual fund lets you hold a basket of 30–50 companies with a single small amount. An Index Fund simply mirrors an index like Nifty 50 at low cost. A SIP (Systematic Investment Plan) means contributing a fixed amount regularly (e.g., monthly) instead of guessing market timing.",
      indianExampleTitle = "The Classroom Tiffin Basket Analogy",
      indianExampleBody =
        "If 30 classmates each bring ₹100 to buy 15 different fruits, everyone gets a balanced fruit salad instead of risking ₹100 on one sour mango! Remember: mutual funds are subject to market risks—read scheme documents carefully.",
      diagramType = DiagramType.DIVERSIFICATION_BASKET,
      videoWalkthroughTitle = "Mini Lesson: How Mutual Funds & SIPs Work",
      videoChapters =
        listOf(
          VideoChapter("0:00", "Pooled Basket", "Many small investors pool ₹ into a diversified portfolio."),
          VideoChapter("0:35", "Equity, Debt & Index Funds", "Different risk levels for different goal timelines."),
          VideoChapter("1:10", "What Is a SIP?", "Regular monthly habit—not a guaranteed return product!"),
        ),
      readableNotes =
        listOf(
          "NAV (Net Asset Value) is the price of one unit of a mutual fund.",
          "SIP is a method of investing regularly—it reduces timing stress, though market risk still exists.",
          "Expense Ratio is the annual fee charged by the fund house; lower fees keep more returns.",
        ),
      keyTakeaways =
        listOf(
          "Mutual funds give instant diversification across many securities.",
          "Index funds track a market index passively with low fees.",
          "Mutual funds carry market risk and never guarantee returns.",
        ),
      safetyNote = "FinPath explains concepts only—never follow 'guaranteed 20% SIP' claims.",
      relatedLessonIds = listOf("l5_risk_diversification", "l5_bonds"),
      quizQuestions =
        listOf(
          QuizQuestion(
            id = "q5_mf1",
            prompt = "What is the main advantage of a mutual fund over buying a single company's share?",
            options =
              listOf(
                "Guaranteed fixed interest every month",
                "Diversification across many companies in one basket",
                "Zero possibility of ever dropping in value",
                "Free concert tickets",
              ),
            correctIndex = 1,
            explanation = "Spreading across many holdings reduces single-company risk.",
          ),
          QuizQuestion(
            id = "q5_mf2",
            prompt = "What does SIP stand for?",
            options =
              listOf(
                "Safe Instant Profit",
                "Systematic Investment Plan",
                "Stock Index Password",
                "Simple Interest Percentage",
              ),
            correctIndex = 1,
            explanation = "SIP stands for Systematic Investment Plan—investing a set sum regularly.",
          ),
          QuizQuestion(
            id = "q5_mf3",
            prompt = "Do mutual funds guarantee returns?",
            options =
              listOf(
                "Yes, always",
                "No—mutual funds are subject to market risks and values fluctuate",
                "Only on weekends",
                "Yes, by law",
              ),
            correctIndex = 1,
            explanation = "Mutual fund values move with the underlying market assets.",
          ),
        ),
    ),
    Lesson(
      id = "l5_bonds",
      levelNumber = 5,
      orderInLevel = 5,
      title = "Bonds & Fixed Income",
      subtitle = "Lending to governments or companies for steady interest",
      estimatedMinutes = 5,
      xpReward = 70,
      minRecommendedAge = 16,
      recommendedLevel = KnowledgeLevel.INTERMEDIATE,
      interests = listOf(LearningInterest.INVESTING_CONCEPTS, LearningInterest.PERSONAL_FINANCE),
      summary =
        "When you buy a bond, you are lending money to a government or company in exchange for regular interest payments (coupons) and repayment at maturity.",
      coreConcept =
        "Think of Shares vs Bonds as Owner vs Lender. Shares have higher growth potential and higher ups-and-downs. Bonds (like Government of India G-Secs or RBI Floating Rate Bonds) typically offer steadier, predictable interest—though company bonds carry credit risk if a firm fails to repay.",
      indianExampleTitle = "Building Roads via Government Bonds",
      indianExampleBody =
        "When India builds new highways or railways, the government issues bonds to raise funds. Citizens or banks lend ₹ and receive scheduled interest payments, getting their principal back on the maturity date.",
      diagramType = DiagramType.INVESTMENT_SPECTRUM,
      videoWalkthroughTitle = "Mini Lesson: Shares vs Bonds",
      videoChapters =
        listOf(
          VideoChapter("0:00", "Bond = Loan Agreement", "Issuer promises interest + principal repayment on maturity."),
          VideoChapter("0:35", "Government vs Corporate Bonds", "Government bonds are much safer than high-yield corporate bonds."),
          VideoChapter("1:10", "Credit Risk Warning", "Very high promised bond interest often means higher default risk!"),
        ),
      readableNotes =
        listOf(
          "Principal (Face Value): Amount repaid at maturity. Coupon: Fixed interest rate paid.",
          "Credit Ratings (like AAA vs B) indicate how likely an issuer is to repay on time.",
          "Bonds help balance a portfolio by softening stock market swings.",
        ),
      keyTakeaways =
        listOf(
          "Bondholders are lenders; shareholders are part-owners.",
          "Government bonds generally carry lower risk than corporate bonds.",
          "Higher promised bond returns usually signal higher risk of default.",
        ),
      relatedLessonIds = listOf("l5_risk_diversification", "l5_shares"),
      quizQuestions =
        listOf(
          QuizQuestion(
            id = "q5_bd1",
            prompt = "When you hold a bond, what is your relationship to the issuer?",
            options =
              listOf(
                "You are a lender receiving promised interest and repayment",
                "You own 100% of the company",
                "You are a customer buying groceries",
                "You owe them monthly fees",
              ),
            correctIndex = 0,
            explanation = "Bonds are debt instruments—you lend money in exchange for interest and maturity repayment.",
          ),
          QuizQuestion(
            id = "q5_bd2",
            prompt = "Which type of bond generally carries lower default risk?",
            options =
              listOf(
                "Unrated small-company bond promising 22% interest",
                "Government of India Treasury / G-Sec bond",
                "An anonymous social media bond",
                "A friend's verbal promise",
              ),
            correctIndex = 1,
            explanation = "Sovereign government bonds are backed by the government and have very low default risk.",
          ),
          QuizQuestion(
            id = "q5_bd3",
            prompt = "What is the 'coupon' of a bond?",
            options =
              listOf(
                "A food discount voucher",
                "The periodic interest payment paid to the bondholder",
                "The broker's phone number",
                "A fine for early selling",
              ),
            correctIndex = 1,
            explanation = "Bond interest payments are traditionally called coupons.",
          ),
        ),
    ),
    Lesson(
      id = "l5_ipos",
      levelNumber = 5,
      orderInLevel = 6,
      title = "Understanding IPOs",
      subtitle = "How private companies go public for the first time",
      estimatedMinutes = 5,
      xpReward = 75,
      minRecommendedAge = 16,
      recommendedLevel = KnowledgeLevel.INTERMEDIATE,
      interests = listOf(LearningInterest.INVESTING_CONCEPTS, LearningInterest.BUSINESS_ENTREPRENEURSHIP),
      summary =
        "An IPO (Initial Public Offering) is when a private company sells shares to the public for the first time and lists on a stock exchange.",
      coreConcept =
        "Companies launch IPOs to raise money for factories, technology, or paying off debt—or so early founders can sell part of their stake. Before an IPO, the company publishes a detailed document (DRHP/RHP) explaining its business, profits, and risks.",
      indianExampleTitle = "From Startup to Listed Company",
      indianExampleBody =
        "Many Indian consumer brands you see daily started as private startups backed by founders and venture funds, then launched an IPO on NSE/BSE. Remember: not every hyped IPO goes up on listing day—several famous IPOs dropped below their issue price!",
      diagramType = DiagramType.INVESTMENT_SPECTRUM,
      videoWalkthroughTitle = "Mini Lesson: Inside an IPO Launch",
      videoChapters =
        listOf(
          VideoChapter("0:00", "Why Go Public?", "Raise growth capital and give public investors access."),
          VideoChapter("0:35", "Primary vs Secondary", "IPO is the Primary market; daily trading after listing is Secondary."),
          VideoChapter("1:10", "Avoid Listing-Day Hype", "Study profits, debt, and risks in official filings—not social media buzz."),
        ),
      readableNotes =
        listOf(
          "RHP (Red Herring Prospectus) contains official financial facts and risk factors filed with SEBI.",
          "Oversubscription means more people applied than shares available—it does NOT guarantee long-term business quality.",
          "IPO prices can drop sharply below issue price if valuations were too high.",
        ),
      keyTakeaways =
        listOf(
          "IPO marks a company's transition from private to publicly listed.",
          "Hype does not guarantee profits—many IPOs fall after listing.",
          "Always verify facts in official SEBI-filed prospectuses.",
        ),
      safetyNote = "Never fall for 'guaranteed IPO allotment' messages or unofficial pre-listing grey market deals.",
      relatedLessonIds = listOf("l5_grey_market", "l5_stock_exchanges"),
      quizQuestions =
        listOf(
          QuizQuestion(
            id = "q5_ipo1",
            prompt = "What does IPO stand for?",
            options =
              listOf(
                "Instant Profit Opportunity",
                "Initial Public Offering",
                "Indian Payment Order",
                "Internal Private Option",
              ),
            correctIndex = 1,
            explanation = "IPO stands for Initial Public Offering—a company's first public share sale.",
          ),
          QuizQuestion(
            id = "q5_ipo2",
            prompt = "Why do companies launch an IPO?",
            options =
              listOf(
                "To raise capital from the public and list on stock exchanges",
                "To close down their business",
                "To avoid paying bank interest forever",
                "To distribute free phones",
              ),
            correctIndex = 0,
            explanation = "Companies go public to raise growth capital and enable public share ownership.",
          ),
          QuizQuestion(
            id = "q5_ipo3",
            prompt = "Does a heavily hyped IPO always rise on listing day?",
            options =
              listOf(
                "Yes, 100% of IPOs go up",
                "No—many hyped IPOs have fallen below their issue price",
                "Yes, SEBI guarantees profits",
                "Only if bought in cash",
              ),
            correctIndex = 1,
            explanation = "IPO listing prices depend on market sentiment and valuation; losses happen often.",
          ),
        ),
    ),
    Lesson(
      id = "l5_risk_diversification",
      levelNumber = 5,
      orderInLevel = 7,
      title = "Risk and Diversification",
      subtitle = "Why putting all your eggs in one basket backfires",
      estimatedMinutes = 5,
      xpReward = 75,
      minRecommendedAge = 15,
      recommendedLevel = KnowledgeLevel.BASIC,
      interests = listOf(LearningInterest.INVESTING_CONCEPTS, LearningInterest.PERSONAL_FINANCE),
      summary =
        "Risk and potential return go hand-in-hand. Diversification spreads money across different assets and sectors so one bad event doesn't wipe you out.",
      coreConcept =
        "Imagine owning only an umbrella company—you thrive in July monsoons and struggle in dry summers. Combining different sectors (tech, healthcare, consumer goods) plus safer assets (savings/bonds) smooths out shocks.",
      indianExampleTitle = "Choosing a Balanced Cricket XI",
      indianExampleBody =
        "You wouldn't pick a cricket team of 11 fast bowlers and 0 batters or wicketkeepers! A strong team mixes batters, bowlers, and all-rounders. Likewise, diversification mixes growth, stability, and safety.",
      diagramType = DiagramType.DIVERSIFICATION_BASKET,
      videoWalkthroughTitle = "Mini Lesson: The Risk-Return Ladder",
      videoChapters =
        listOf(
          VideoChapter("0:00", "The Golden Rule", "Higher potential return always brings higher uncertainty/risk."),
          VideoChapter("0:35", "Asset Mix", "Cash/FD (low risk), Bonds (moderate), Equities (higher long-term risk)."),
          VideoChapter("1:10", "Beware 'High Return, Zero Risk'", "If someone promises both, it is almost certainly a scam!"),
        ),
      readableNotes =
        listOf(
          "Diversify across asset classes (cash, bonds, equity) AND within equities (different industries).",
          "Diversification reduces company-specific risk, though overall market swings still exist.",
          "Red flag rule: 'High return + Zero risk' does not exist in real finance.",
        ),
      keyTakeaways =
        listOf(
          "Higher potential returns require accepting higher risk.",
          "Diversification protects you from single-asset disasters.",
          "Any promise of 'guaranteed high returns with zero risk' is a major warning sign.",
        ),
      relatedLessonIds = listOf("l5_mutual_funds", "l6_financial_scams"),
      quizQuestions =
        listOf(
          QuizQuestion(
            id = "q5_rd1",
            prompt = "What is the main goal of diversification?",
            options =
              listOf(
                "Guarantee 50% returns every week",
                "Spread money across different assets so one loss doesn't ruin everything",
                "Put 100% of savings into one trending stock",
                "Avoid using banks",
              ),
            correctIndex = 1,
            explanation = "Diversification reduces the impact of any single failure.",
          ),
          QuizQuestion(
            id = "q5_rd2",
            prompt = "An ad promises '30% guaranteed monthly profit with ZERO risk'. What should you think?",
            options =
              listOf(
                "Sign up immediately",
                "Major red flag—high return with zero risk is unrealistic and likely a scam",
                "Borrow money to put in",
                "Normal bank FD rate",
              ),
            correctIndex = 1,
            explanation = "Real investments always link higher returns with higher risk.",
          ),
          QuizQuestion(
            id = "q5_rd3",
            prompt = "Which asset mix is the most diversified?",
            options =
              listOf(
                "100% in one gaming company's shares",
                "A mix of savings buffer, bonds, and broad multi-sector funds",
                "All cash under a bed",
                "Three competing pizza restaurants only",
              ),
            correctIndex = 1,
            explanation = "Mixing asset classes and industries achieves genuine diversification.",
          ),
        ),
    ),
    Lesson(
      id = "l5_forex",
      levelNumber = 5,
      orderInLevel = 8,
      title = "Forex & Currency Exchange",
      subtitle = "Why ₹-to-Dollar rates move and why teens should avoid forex trading apps",
      estimatedMinutes = 5,
      xpReward = 75,
      minRecommendedAge = 16,
      recommendedLevel = KnowledgeLevel.INTERMEDIATE,
      interests = listOf(LearningInterest.INVESTING_CONCEPTS, LearningInterest.FINANCIAL_SECURITY),
      summary =
        "Forex (Foreign Exchange) is how currencies like INR (₹), USD ($), and EUR (€) are converted for global trade, travel, and education—not a teen get-rich game.",
      coreConcept =
        "When an Indian student buys an overseas exam fee in US dollars or India imports crude oil, rupees must be converted into dollars at an exchange rate (e.g., $1 = ₹84). Rates shift based on trade, interest rates, and inflation. Speculative forex apps using 'leverage' can wipe out money in minutes.",
      indianExampleTitle = "Paying Foreign Exam Fees & Travel Cards",
      indianExampleBody =
        "If an international competition fee is $50: when $1 = ₹80, it costs ₹4,000; if the rupee weakens to $1 = ₹85, it costs ₹4,250. That's how currency rates affect real life!",
      diagramType = DiagramType.INVESTMENT_SPECTRUM,
      videoWalkthroughTitle = "Mini Lesson: Real Currency Exchange vs Risky Speculation",
      videoChapters =
        listOf(
          VideoChapter("0:00", "Why Exchange Rates Exist", "Global trade, travel, and education need currency conversion."),
          VideoChapter("0:35", "What Moves INR vs USD", "Imports, exports, RBI policy, and global investor flows."),
          VideoChapter("1:10", "Unauthorised Forex Apps Warning", "RBI warns citizens against illegal offshore forex trading apps."),
        ),
      readableNotes =
        listOf(
          "In India, foreign exchange is governed under FEMA (Foreign Exchange Management Act) and RBI rules.",
          "RBI publishes an Alert List of unauthorised forex trading platforms—never touch unregulated apps promising easy forex profits.",
          "Leverage multiplies small currency moves into rapid, severe losses.",
        ),
      keyTakeaways =
        listOf(
          "Currency exchange enables international travel, study, and trade.",
          "Exchange rates fluctuate with economic factors.",
          "Avoid unauthorised online forex trading apps—they carry severe legal and financial risks.",
        ),
      safetyNote = "RBI explicitly cautions against unregulated forex trading apps and 'copy-trade' bots on social media.",
      relatedLessonIds = listOf("l5_grey_market", "l6_financial_scams"),
      quizQuestions =
        listOf(
          QuizQuestion(
            id = "q5_fx1",
            prompt = "If $1 changes from ₹82 to ₹86, how does a $100 overseas software subscription cost in rupees?",
            options =
              listOf(
                "It gets cheaper (₹8,200 to ₹8,000)",
                "It gets more expensive (₹8,200 to ₹8,600)",
                "Stays ₹100",
                "Becomes free",
              ),
            correctIndex = 1,
            explanation = "100 × 86 = ₹8,600 compared to ₹8,200 earlier.",
          ),
          QuizQuestion(
            id = "q5_fx2",
            prompt = "Why does the RBI warn against unauthorised online forex trading apps?",
            options =
              listOf(
                "They violate regulations and often cause heavy losses or fraud",
                "They give too much free money",
                "They only work on Sundays",
                "They are run by school boards",
              ),
            correctIndex = 0,
            explanation = "Offshore/unauthorised forex platforms are illegal under FEMA and frequently defraud users.",
          ),
          QuizQuestion(
            id = "q5_fx3",
            prompt = "What is the legitimate everyday use of currency exchange for students?",
            options =
              listOf(
                "Paying international travel, books, or university application fees via authorised banks",
                "Using 100x leverage bots on Telegram",
                "Printing home currency",
                "Skipping bank KYC",
              ),
            correctIndex = 0,
            explanation = "Authorised banks/dealers convert currency legally for travel, study, and trade.",
          ),
        ),
    ),
    Lesson(
      id = "l5_grey_market",
      levelNumber = 5,
      orderInLevel = 9,
      title = "Grey Market Concepts & Risks",
      subtitle = "Understanding what informal unofficial markets are—and why to avoid them",
      estimatedMinutes = 5,
      xpReward = 80,
      minRecommendedAge = 16,
      recommendedLevel = KnowledgeLevel.INTERMEDIATE,
      interests = listOf(LearningInterest.INVESTING_CONCEPTS, LearningInterest.FINANCIAL_SECURITY),
      summary =
        "The 'grey market' is an unofficial, unregulated space where items or pre-listing shares are discussed/traded outside legal exchanges. It carries huge risk and zero legal protection.",
      coreConcept =
        "Before an IPO lists on NSE/BSE, you might hear news articles mention 'Grey Market Premium (GMP)'. That is an informal, unverified estimate—NOT an official price or guarantee. Worse, actual grey market trading happens without SEBI oversight, contracts, or protection.",
      indianExampleTitle = "Why Grey Market Buzz Misleads Beginners",
      indianExampleBody =
        "Several Indian IPOs had high unofficial GMP buzz on social media, yet opened flat or dropped on actual listing day—leaving people who trusted rumours shocked. Never treat unofficial whispers as reliable facts.",
      diagramType = DiagramType.SCAM_RED_FLAGS,
      videoWalkthroughTitle = "Mini Lesson: Official Markets vs Grey Market Risks",
      videoChapters =
        listOf(
          VideoChapter("0:00", "What 'Grey Market' Means", "Informal, unofficial trading outside SEBI-regulated exchanges."),
          VideoChapter("0:35", "GMP Is Not a Guarantee", "Grey market premiums can be manipulated easily and vanish overnight."),
          VideoChapter("1:10", "4 Major Risks", "Zero legal protection, counterparty fraud, price manipulation, and compliance risk."),
        ),
      readableNotes =
        listOf(
          "Educational awareness only: FinPath explains grey market terms so you recognize media jargon and stay safe.",
          "In a regulated exchange (NSE/BSE), trades are guaranteed by clearing corporations. In the grey market, if the other person disappears, you have no protection.",
          "Stick strictly to regulated, transparent financial institutions when you become an adult.",
        ),
      keyTakeaways =
        listOf(
          "Grey markets operate outside official SEBI/RBI regulation.",
          "Grey Market Premium (GMP) is unverified and easily manipulated.",
          "Never risk money in unofficial or unregulated channels.",
        ),
      safetyNote = "Educational awareness only: FinPath strongly advises avoiding unregulated grey market transactions.",
      relatedLessonIds = listOf("l5_ipos", "l6_ads_misinformation"),
      quizQuestions =
        listOf(
          QuizQuestion(
            id = "q5_gm1",
            prompt = "What is the biggest danger of grey market transactions?",
            options =
              listOf(
                "They are too slow on Sundays",
                "They are unregulated with zero legal protection against fraud or default",
                "They pay too much tax",
                "They are run by SEBI",
              ),
            correctIndex = 1,
            explanation = "Without regulatory oversight or clearing protection, participants face severe fraud risk.",
          ),
          QuizQuestion(
            id = "q5_gm2",
            prompt = "If an IPO has a high unofficial 'Grey Market Premium (GMP)', does that guarantee a listing-day profit?",
            options =
              listOf(
                "Yes, GMP is legally binding",
                "No—GMP is unverified, informal, and can flip or mislead easily",
                "Yes, banks insure GMP",
                "Only for students",
              ),
            correctIndex = 1,
            explanation = "GMP is unofficial speculation and provides zero guarantee.",
          ),
          QuizQuestion(
            id = "q5_gm3",
            prompt = "Why does FinPath teach about grey markets?",
            options =
              listOf(
                "To encourage teens to trade there",
                "So students understand media terms and recognize why unregulated markets are risky",
                "To replace NSE and BSE",
                "To promote stock tips",
              ),
            correctIndex = 1,
            explanation = "Financial literacy includes understanding risks so you stay away from unsafe traps.",
          ),
        ),
    ),

    // ==================== LEVEL 6: REAL-LIFE FINANCIAL DECISIONS ====================
    Lesson(
      id = "l6_financial_scams",
      levelNumber = 6,
      orderInLevel = 1,
      title = "Identifying Financial Scams",
      subtitle = "Spot Ponzi schemes, fake jobs, deepfake calls, and urgency traps",
      estimatedMinutes = 5,
      xpReward = 80,
      minRecommendedAge = 13,
      recommendedLevel = KnowledgeLevel.BEGINNER,
      interests = listOf(LearningInterest.FINANCIAL_SECURITY, LearningInterest.DIGITAL_PAYMENTS_UPI),
      summary =
        "Financial scammers rely on greed ('double money in 7 days') or fear ('your account will freeze in 10 minutes'). Learning 4 red flags stops them cold.",
      coreConcept =
        "Whether it's a 'like YouTube videos for ₹3,000/day' task scam, a fake 'digital arrest' police video call, or a pyramid/Ponzi scheme paying old members with new members' cash—the pattern is always pressure, secrecy, and unrealistic promises.",
      indianExampleTitle = "The 'Telegram Task & Deposit' Scam",
      indianExampleBody =
        "A teen gets a message offering ₹150 per hotel review. After paying out ₹300 once to build trust, scammers ask for a ₹2,000 'VIP deposit' to unlock bigger rewards—then vanish. Real jobs NEVER ask you to deposit money first!",
      diagramType = DiagramType.SCAM_RED_FLAGS,
      videoWalkthroughTitle = "Mini Lesson: The 4-Part Scam Detector",
      videoChapters =
        listOf(
          VideoChapter("0:00", "Red Flag 1: Too Good to Be True", "Guaranteed high profits with zero effort or risk."),
          VideoChapter("0:30", "Red Flag 2: Fake Urgency", "Act within 15 minutes or face arrest/account block."),
          VideoChapter("1:00", "Red Flag 3: Pay to Get Paid", "Asking for registration fees, taxes, or deposits before paying you."),
        ),
      readableNotes =
        listOf(
          "Police, RBI, and courts NEVER conduct 'digital arrests' or demand money over WhatsApp/Skype video calls.",
          "If pressured to act immediately without telling your parents—STOP. Scammers fear calm second opinions.",
          "Report suspicious numbers on Chakshu (Sanchar Saathi) or 1930.",
        ),
      keyTakeaways =
        listOf(
          "Legitimate jobs and prizes never demand upfront fees.",
          "Verify any urgent fear call with a parent or official helpline.",
          "Urgency + secrecy + unrealistic return = SCAM.",
        ),
      safetyNote = "Always verify suspicious calls or messages with a trusted adult before responding.",
      relatedLessonIds = listOf("l3_online_safety", "l6_ads_misinformation"),
      quizQuestions =
        listOf(
          QuizQuestion(
            id = "q6_sc1",
            prompt = "An online recruiter offers ₹2,000/day for liking posts, but asks for a ₹500 'registration deposit' first. What is this?",
            options =
              listOf(
                "A standard corporate HR rule",
                "A classic advance-fee / task scam",
                "A government scholarship",
                "A safe part-time internship",
              ),
            correctIndex = 1,
            explanation = "Real employers pay you for work—they never demand deposits to unlock earnings.",
          ),
          QuizQuestion(
            id = "q6_sc2",
            prompt = "A caller claiming to be 'cyber police' threatens a 'digital arrest' unless you transfer ₹10,000 right now. What is true?",
            options =
              listOf(
                "Pay immediately to stay safe",
                "It is 100% a scam—Indian police never conduct digital arrests or demand money online",
                "Share your Aadhaar and OTP",
                "Keep it secret from your family",
              ),
            correctIndex = 1,
            explanation = "Law enforcement never conducts arrests or collects fines on video calls.",
          ),
          QuizQuestion(
            id = "q6_sc3",
            prompt = "Why do scammers insist 'Don't tell anyone and pay in 10 minutes'?",
            options =
              listOf(
                "To save battery",
                "To prevent you from thinking calmly or asking a parent/expert",
                "Because RBI closes every 10 minutes",
                "To protect your privacy",
              ),
            correctIndex = 1,
            explanation = "Artificial urgency and secrecy stop victims from spotting obvious flaws.",
          ),
        ),
    ),
    Lesson(
      id = "l6_responsible_decisions",
      levelNumber = 6,
      orderInLevel = 2,
      title = "Responsible Financial Decisions",
      subtitle = "Opportunity cost, peer pressure, and thoughtful choices",
      estimatedMinutes = 5,
      xpReward = 75,
      minRecommendedAge = 13,
      recommendedLevel = KnowledgeLevel.BASIC,
      interests = listOf(LearningInterest.PERSONAL_FINANCE, LearningInterest.BUDGETING),
      summary =
        "Every rupee spent on one thing means saying no to something else (opportunity cost). Responsible choices align spending with what genuinely matters to you.",
      coreConcept =
        "Opportunity Cost is the hidden price of any choice—the next best thing you gave up. Spending ₹1,800 on trendy impulse items doesn't just cost ₹1,800; it costs the science kit or football shoes you could have bought instead.",
      indianExampleTitle = "Festive Sale FOMO vs Your Real Goal",
      indianExampleBody =
        "During big Diwali online sales, flashy countdown timers shout '70% OFF!'. Buying a ₹1,200 jacket you didn't need isn't 'saving ₹2,800'—you still spent ₹1,200 away from your laptop goal!",
      diagramType = DiagramType.NEEDS_VS_WANTS,
      videoWalkthroughTitle = "Mini Lesson: Opportunity Cost & Discount Illusion",
      videoChapters =
        listOf(
          VideoChapter("0:00", "What Is Opportunity Cost?", "Choosing A means giving up B—know what B is."),
          VideoChapter("0:35", "The Sale Trap", "A discount only saves money if you already planned to buy it."),
          VideoChapter("1:10", "Ask 3 Questions", "Do I need it? Can I afford it? What goal am I trading away?"),
        ),
      readableNotes =
        listOf(
          "Comparison shopping: Check unit price, quality, and warranty, not just flashy packaging.",
          "Financial confidence comes from making deliberate choices, not copying influencers.",
          "Values matter: Giving, sharing, and ethical spending are part of smart money habits.",
        ),
      keyTakeaways =
        listOf(
          "Every rupee spent has an opportunity cost.",
          "Buying unneeded items on sale still costs money.",
          "Pause and compare against your top personal goals.",
        ),
      relatedLessonIds = listOf("l6_ads_misinformation", "l1_needs_vs_wants"),
      quizQuestions =
        listOf(
          QuizQuestion(
            id = "q6_rd1",
            prompt = "What is 'Opportunity Cost'?",
            options =
              listOf(
                "The GST tax printed on a receipt",
                "The value of the next best alternative you give up when making a choice",
                "A bank account opening fee",
                "An investment bonus",
              ),
            correctIndex = 1,
            explanation = "Choosing one option means giving up the next best use of that money or time.",
          ),
          QuizQuestion(
            id = "q6_rd2",
            prompt = "You buy a ₹1,000 watch you didn't need just because it was '50% off from ₹2,000'. Did you save ₹1,000?",
            options =
              listOf(
                "Yes, ₹1,000 profit!",
                "No—you spent ₹1,000 that could have gone toward your goals",
                "Yes, banks count that as savings",
                "Only if paid via UPI",
              ),
            correctIndex = 1,
            explanation = "Spending on unplanned sale items reduces your cash rather than saving it.",
          ),
          QuizQuestion(
            id = "q6_rd3",
            prompt = "Which question best beats social peer pressure when shopping?",
            options =
              listOf(
                "Will this get more likes online?",
                "Would I still buy this if nobody else saw it?",
                "Is the countdown timer red?",
                "Can I borrow money for this?",
              ),
            correctIndex = 1,
            explanation = "Checking whether you truly value an item independently cuts through peer pressure.",
          ),
        ),
    ),
    Lesson(
      id = "l6_ads_misinformation",
      levelNumber = 6,
      orderInLevel = 3,
      title = "Ads & Financial Misinformation",
      subtitle = "Decode finfluencers, dark patterns, and misleading claims",
      estimatedMinutes = 5,
      xpReward = 75,
      minRecommendedAge = 14,
      recommendedLevel = KnowledgeLevel.BASIC,
      interests = listOf(LearningInterest.FINANCIAL_SECURITY, LearningInterest.INVESTING_CONCEPTS),
      summary =
        "Not every confident person on Reels or Shorts is qualified—or honest. Learn to spot paid promotions, fake screenshots, and dark patterns.",
      coreConcept =
        "Many 'finfluencers' earn commissions by pushing risky trading apps, loan offers, or expensive courses. Dark patterns in apps—like fake 'Only 2 left!' timers, pre-checked add-ons, or hiding fees in tiny grey text—nudge teens into spending.",
      indianExampleTitle = "Checking SEBI Guidelines & 'Paid Partnership' Tags",
      indianExampleBody =
        "If an online video shows luxury cars and says 'Message me for 10x stock tips', check two things: Are they SEBI-registered advisors? And why would someone with a magic money machine sell ₹499 courses?",
      diagramType = DiagramType.SCAM_RED_FLAGS,
      videoWalkthroughTitle = "Mini Lesson: Critical Thinking Online",
      videoChapters =
        listOf(
          VideoChapter("0:00", "How Ads Target Teens", "FOMO timers, influencer lifestyles, and 'free trial' auto-renewals."),
          VideoChapter("0:35", "Spot Paid Finfluencers", "Look for #Ad labels, affiliate links, and lack of risk disclosures."),
          VideoChapter("1:10", "Verify Before Trusting", "Check official RBI, SEBI, or bank websites directly."),
        ),
      readableNotes =
        listOf(
          "Dark patterns: 'Confirmshaming' ('No thanks, I hate saving money'), hidden charges at checkout, and fake scarcity.",
          "Always read the full final checkout total before confirming any online purchase.",
          "Real financial education explains risks clearly instead of flashing luxury lifestyles.",
        ),
      keyTakeaways =
        listOf(
          "Question 'guaranteed profit' videos—check credentials and incentives.",
          "Watch for dark patterns like fake timers and hidden subscription renewals.",
          "Verify financial facts with trusted official sources.",
        ),
      relatedLessonIds = listOf("l6_financial_scams", "l6_responsible_decisions"),
      quizQuestions =
        listOf(
          QuizQuestion(
            id = "q6_ad1",
            prompt = "Why do some social media creators flash luxury cars while selling 'secret trading signals'?",
            options =
              listOf(
                "To trigger FOMO so viewers buy their course or click affiliate links",
                "Because SEBI requires luxury cars",
                "To teach basic school maths",
                "Because banks sponsor them",
              ),
            correctIndex = 0,
            explanation = "Lifestyle flexing often markets paid courses or risky apps rather than genuine education.",
          ),
          QuizQuestion(
            id = "q6_ad2",
            prompt = "What is a 'dark pattern' in a shopping or finance app?",
            options =
              listOf(
                "Dark mode theme at night",
                "Tricky UI design like pre-checked add-ons or fake urgency timers to make you spend more",
                "A security PIN",
                "An RBI guideline",
              ),
            correctIndex = 1,
            explanation = "Dark patterns manipulate users into unintended purchases or subscriptions.",
          ),
          QuizQuestion(
            id = "q6_ad3",
            prompt = "Which statement is a sign of trustworthy financial information?",
            options =
              listOf(
                "Promises 100% guaranteed returns overnight",
                "Explains both benefits AND risks clearly without pressuring you",
                "Asks you to DM on Telegram immediately",
                "Hides all fees",
              ),
            correctIndex = 1,
            explanation = "Honest financial education always balances benefits, risks, and context.",
          ),
        ),
    ),
    Lesson(
      id = "l6_entrepreneurship",
      levelNumber = 6,
      orderInLevel = 4,
      title = "Entrepreneurship & Business Finance",
      subtitle = "Revenue, costs, profit, and pricing a school-fair venture",
      estimatedMinutes = 6,
      xpReward = 80,
      minRecommendedAge = 14,
      recommendedLevel = KnowledgeLevel.BASIC,
      interests = listOf(LearningInterest.BUSINESS_ENTREPRENEURSHIP, LearningInterest.PERSONAL_FINANCE),
      summary =
        "Entrepreneurship solves real customer problems sustainably. Understanding Revenue, Costs, and Profit separates a fun hobby from a healthy business.",
      coreConcept =
        "Revenue is total money collected from sales—NOT profit! Profit = Revenue − Total Costs (materials, packaging, transport, time). Knowing your break-even point tells you how many items you must sell before earning a single rupee of profit.",
      indianExampleTitle = "The School Diwali Stall Lemonade & Bookmark Business",
      indianExampleBody =
        "Diya and Arjun spend ₹400 on craft paper, paints, and stall supplies to make 40 handmade bookmarks. They sell all 40 at ₹20 each → Revenue = ₹800. Profit = ₹800 − ₹400 = ₹400! Break-even was selling 20 bookmarks (20 × ₹20 = ₹400).",
      diagramType = DiagramType.BUSINESS_PROFIT_FLOW,
      videoWalkthroughTitle = "Mini Lesson: Revenue vs Profit in 60 Seconds",
      videoChapters =
        listOf(
          VideoChapter("0:00", "Solving a Problem", "Great businesses start with what people genuinely need."),
          VideoChapter("0:35", "Fixed vs Variable Costs", "Stall table fee (fixed) vs paper per bookmark (variable)."),
          VideoChapter("1:05", "Revenue ≠ Profit", "Always subtract every expense before celebrating profit!"),
        ),
      readableNotes =
        listOf(
          "Revenue = Price × Units Sold.",
          "Gross Profit = Revenue − Direct Cost of Goods.",
          "Reinvesting part of profit helps a small venture buy better tools and grow steadily.",
        ),
      keyTakeaways =
        listOf(
          "Revenue is total sales; Profit is what remains after ALL costs.",
          "Know your break-even point before launching any project.",
          "Keep personal pocket money separate from project/business cash.",
        ),
      relatedLessonIds = listOf("l1_understanding_income", "l2_budgeting"),
      quizQuestions =
        listOf(
          QuizQuestion(
            id = "q6_en1",
            prompt = "You spend ₹300 on ingredients and sell 25 cups of nimbu pani at ₹20 each. What is your PROFIT?",
            options = listOf("₹500", "₹300", "₹200", "₹800"),
            correctIndex = 2,
            explanation = "Revenue = 25 × ₹20 = ₹500. Profit = ₹500 − ₹300 = ₹200.",
          ),
          QuizQuestion(
            id = "q6_en2",
            prompt = "What is the 'break-even point'?",
            options =
              listOf(
                "When your stall closes forever",
                "The sales point where Total Revenue equals Total Costs (₹0 profit, ₹0 loss)",
                "The maximum price allowed",
                "When you borrow from a bank",
              ),
            correctIndex = 1,
            explanation = "Breaking even means you have covered all costs and haven't lost money.",
          ),
          QuizQuestion(
            id = "q6_en3",
            prompt = "Why should a student keep business stall cash separate from personal pocket money?",
            options =
              listOf(
                "So you clearly know if the project actually made a profit or loss",
                "So customers pay double",
                "Because coins can't mix",
                "To avoid counting costs",
              ),
            correctIndex = 0,
            explanation = "Separating personal and business cash gives accurate profit tracking.",
          ),
        ),
    ),
  )
