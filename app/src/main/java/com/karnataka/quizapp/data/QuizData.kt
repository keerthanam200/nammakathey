package com.karnataka.quizapp.data

data class QuizQuestion(
    val questionEn: String,
    val questionKn: String,
    val questionHi: String,
    val options: List<String>,
    val optionsKn: List<String>,
    val optionsHi: List<String>,
    val correctAnswerIndex: Int
)

object QuizData {

    fun getQuestionsForDistrict(districtName: String, language: String): List<QuizQuestion> {
        val allQuestions = questionsMap[districtName] ?: defaultQuestions(districtName)
        return allQuestions.shuffled().take(10)
    }

    private val questionsMap = mapOf(
        "Bengaluru Urban" to listOf(
            QuizQuestion(
                "On which date is Engineer's Day celebrated in India?",
                "ಭಾರತದಲ್ಲಿ ಎಂಜಿನಿಯರ್ಸ್ ಡೇ ಯಾವ ದಿನಾಂಕದಂದು ಆಚರಿಸಲಾಗುತ್ತದೆ?",
                "भारत में इंजीनियर्स डे किस दिन मनाया जाता है?",
                listOf("September 5", "September 15", "October 2", "November 14"),
                listOf("ಸೆಪ್ಟೆಂಬರ್ 5", "ಸೆಪ್ಟೆಂಬರ್ 15", "ಅಕ್ಟೋಬರ್ 2", "ನವೆಂಬರ್ 14"),
                listOf("5 सितंबर", "15 सितंबर", "2 अक्टूबर", "14 नवंबर"),
                1
            ),
            QuizQuestion(
                "Which dam was built under Sir MV's direction in Mysuru?",
                "ಮೈಸೂರಿನಲ್ಲಿ ಸರ್ ಎಂವಿ ಅವರ ನಿರ್ದೇಶನದಲ್ಲಿ ಯಾವ ಅಣೆಕಟ್ಟೆ ನಿರ್ಮಾಣವಾಯಿತು?",
                "सर एमवी के निर्देशन में मैसूर में कौनसा बांध बना?",
                listOf("Tungabhadra Dam", "KRS Dam", "Hemavathi Dam", "Linganamakki Dam"),
                listOf("ತುಂಗಭದ್ರಾ ಅಣೆಕಟ್ಟೆ", "ಕೃಷ್ಣರಾಜ ಸಾಗರ", "ಹೇಮಾವತಿ ಅಣೆಕಟ್ಟೆ", "ಲಿಂಗನಮಕ್ಕಿ ಅಣೆಕಟ್ಟೆ"),
                listOf("तुंगभद्रा बांध", "केआरएस बांध", "हेमावती बांध", "लिंगनमक्की बांध"),
                1
            ),
            QuizQuestion(
                "What was Sir MV's highest civilian honor from India?",
                "ಭಾರತದಿಂದ ಸರ್ ಎಂವಿ ಅವರ ಅತ್ಯುನ್ನತ ನಾಗರಿಕ ಪ್ರಶಸ್ತಿ ಯಾವುದು?",
                "भारत से सर एमवी का सर्वोच्च नागरिक सम्मान क्या था?",
                listOf("Padma Shri", "Padma Bhushan", "Bharat Ratna", "Padma Vibhushan"),
                listOf("ಪದ್ಮಶ್ರೀ", "ಪದ್ಮಭೂಷಣ", "ಭಾರತ ರತ್ನ", "ಪದ್ಮ ವಿಭೂಷಣ"),
                listOf("पद्म श्री", "पद्म भूषण", "भारत रत्न", "पद्म विभूषण"),
                2
            ),
            QuizQuestion(
                "At what age did Sir Visvesvaraya pass away?",
                "ಸರ್ ವಿಶ್ವೇಶ್ವರಯ್ಯ ಅವರು ಎಷ್ಟನೇ ವಯಸ್ಸಿನಲ್ಲಿ ನಿಧನರಾದರು?",
                "सर विश्वेश्वरैया किस उम्र में निधन हुए?",
                listOf("91", "95", "101", "98"),
                listOf("91", "95", "101", "98"),
                listOf("91", "95", "101", "98"),
                2
            ),
            QuizQuestion(
                "Sir MV was the Diwan of Mysore from which year?",
                "ಸರ್ ಎಂವಿ ಮೈಸೂರಿನ ದಿವಾನರಾಗಿ ಯಾವ ವರ್ಷದಿಂದ ಸೇವೆ ಸಲ್ಲಿಸಿದರು?",
                "सर एमवी मैसूर के दीवान किस वर्ष से रहे?",
                listOf("1905", "1910", "1912", "1915"),
                listOf("1905", "1910", "1912", "1915"),
                listOf("1905", "1910", "1912", "1915"),
                2
            ),
            QuizQuestion(
                "Which institution did Sir MV help establish in Bengaluru?",
                "ಬೆಂಗಳೂರಿನಲ್ಲಿ ಸರ್ ಎಂವಿ ಸ್ಥಾಪನೆಗೆ ಸಹಾಯ ಮಾಡಿದ ಸಂಸ್ಥೆ ಯಾವುದು?",
                "सर एमवी ने बेंगलुरु में किस संस्थान की स्थापना में मदद की?",
                listOf("IIT Bengaluru", "Indian Institute of Science", "ISRO", "Infosys"),
                listOf("ಐಐಟಿ ಬೆಂಗಳೂರು", "ಭಾರತೀಯ ವಿಜ್ಞಾನ ಸಂಸ್ಥೆ", "ಇಸ್ರೋ", "ಇನ್ಫೋಸಿಸ್"),
                listOf("आईआईटी बेंगलुरु", "भारतीय विज्ञान संस्थान", "इसरो", "इंफोसिस"),
                1
            ),
            QuizQuestion(
                "What was the name of the automatic floodgates invented by Sir MV?",
                "ಸರ್ ಎಂವಿ ಆವಿಷ್ಕರಿಸಿದ ಸ್ವಯಂಚಾಲಿತ ಅಣೆ ದ್ವಾರಗಳ ಹೆಸರೇನು?",
                "सर एमवी द्वारा आविष्कृत स्वचालित बाढ़ द्वार का नाम क्या था?",
                listOf("Block System Gates", "Automatic Weir Gates", "Flood Control Valves", "Water Lift Gates"),
                listOf("ಬ್ಲಾಕ್ ಸಿಸ್ಟಮ್ ಗೇಟ್ಸ್", "ಸ್ವಯಂಚಾಲಿತ ವೇರ್ ಗೇಟ್ಸ್", "ಫ್ಲಡ್ ಕಂಟ್ರೋಲ್ ವಾಲ್ವ್", "ವಾಟರ್ ಲಿಫ್ಟ್ ಗೇಟ್ಸ್"),
                listOf("ब्लॉक सिस्टम गेट्स", "स्वचालित वेयर गेट्स", "बाढ़ नियंत्रण वाल्व", "वाटर लिफ्ट गेट्स"),
                1
            ),
            QuizQuestion(
                "In which year was Sir MV born?",
                "ಸರ್ ಎಂವಿ ಯಾವ ವರ್ಷದಲ್ಲಿ ಜನಿಸಿದರು?",
                "सर एमवी का जन्म किस वर्ष हुआ?",
                listOf("1855", "1861", "1870", "1875"),
                listOf("1855", "1861", "1870", "1875"),
                listOf("1855", "1861", "1870", "1875"),
                1
            ),
            QuizQuestion(
                "What book did Sir MV write about India's development?",
                "ಭಾರತದ ಅಭಿವೃದ್ಧಿ ಬಗ್ಗೆ ಸರ್ ಎಂವಿ ಬರೆದ ಪುಸ್ತಕ ಯಾವುದು?",
                "भारत के विकास पर सर एमवी ने कौनसी किताब लिखी?",
                listOf("Building India", "Reconstructing India", "Modern India", "New India"),
                listOf("ಬಿಲ್ಡಿಂಗ್ ಇಂಡಿಯಾ", "ರಿಕನ್ಸ್ಟ್ರಕ್ಟಿಂಗ್ ಇಂಡಿಯಾ", "ಮಾಡರ್ನ್ ಇಂಡಿಯಾ", "ನ್ಯೂ ಇಂಡಿಯಾ"),
                listOf("बिल्डिंग इंडिया", "रिकंस्ट्रक्टिंग इंडिया", "मॉडर्न इंडिया", "न्यू इंडिया"),
                1
            ),
            QuizQuestion(
                "Where was Sir MV born?",
                "ಸರ್ ಎಂವಿ ಎಲ್ಲಿ ಜನಿಸಿದರು?",
                "सर एमवी का जन्म कहाँ हुआ?",
                listOf("Bengaluru", "Mysuru", "Muddenahalli", "Tumakuru"),
                listOf("ಬೆಂಗಳೂರು", "ಮೈಸೂರು", "ಮುದ್ದೇನಹಳ್ಳಿ", "ತುಮಕೂರು"),
                listOf("बेंगलुरु", "मैसूरु", "मुद्देनहल्ली", "तुमकुरु"),
                2
            )
        ),
        "Mysuru" to listOf(
            QuizQuestion(
                "What is Kuvempu's real name?",
                "ಕುವೆಂಪು ಅವರ ನಿಜವಾದ ಹೆಸರು ಏನು?",
                "कुवेंपु का असली नाम क्या है?",
                listOf("K. V. Puttappa", "K. S. Narasimhaswamy", "D. R. Bendre", "Masti"),
                listOf("ಕೆ.ವಿ. ಪುಟ್ಟಪ್ಪ", "ಕೆ.ಎಸ್. ನರಸಿಂಹಸ್ವಾಮಿ", "ದ.ರಾ. ಬೇಂದ್ರೆ", "ಮಾಸ್ತಿ"),
                listOf("के.वी. पुट्टप्पा", "के.एस. नरसिम्हास्वामी", "दा.रा. बेंद्रे", "मस्ती"),
                0
            ),
            QuizQuestion(
                "Which award did Kuvempu receive in 1967?",
                "1967 ರಲ್ಲಿ ಕುವೆಂಪು ಅವರಿಗೆ ಯಾವ ಪ್ರಶಸ್ತಿ ಸಿಕ್ಕಿತು?",
                "1967 में कुवेंपु को कौनसा पुरस्कार मिला?",
                listOf("Sahitya Akademi", "Jnanpith Award", "Padma Shri", "Bharat Ratna"),
                listOf("ಸಾಹಿತ್ಯ ಅಕಾಡೆಮಿ", "ಜ್ಞಾನಪೀಠ ಪ್ರಶಸ್ತಿ", "ಪದ್ಮಶ್ರೀ", "ಭಾರತ ರತ್ನ"),
                listOf("साहित्य अकादमी", "ज्ञानपीठ पुरस्कार", "पद्म श्री", "भारत रत्न"),
                1
            ),
            QuizQuestion(
                "What is the name of Kuvempu's epic poem?",
                "ಕುವೆಂಪು ಅವರ ಮಹಾಕಾವ್ಯದ ಹೆಸರೇನು?",
                "कुवेंपु की महाकाव्य का नाम क्या है?",
                listOf("Shri Ramayana Darshanam", "Pampa Bharata", "Yashodhara Charitra", "Vikramarjuna Vijaya"),
                listOf("ಶ್ರೀ ರಾಮಾಯಣ ದರ್ಶನಂ", "ಪಂಪ ಭಾರತ", "ಯಶೋಧರಾ ಚರಿತೆ", "ವಿಕ್ರಮಾರ್ಜುನ ವಿಜಯ"),
                listOf("श्री रामायण दर्शनम", "पंप भारत", "यशोधरा चरित्र", "विक्रमार्जुन विजय"),
                0
            ),
            QuizQuestion(
                "Kuvempu wrote the state anthem of which state?",
                "ಕುವೆಂಪು ಯಾವ ರಾಜ್ಯದ ರಾಜ್ಯಗೀತೆ ರಚಿಸಿದರು?",
                "कुवेंपु ने किस राज्य का राज्य गीत लिखा?",
                listOf("Tamil Nadu", "Andhra Pradesh", "Karnataka", "Kerala"),
                listOf("ತಮಿಳು ನಾಡು", "ಆಂಧ್ರ ಪ್ರದೇಶ", "ಕರ್ನಾಟಕ", "ಕೇರಳ"),
                listOf("तमिलनाडु", "आंध्र प्रदेश", "कर्नाटक", "केरल"),
                2
            ),
            QuizQuestion(
                "What social movement did Kuvempu lead?",
                "ಕುವೆಂಪು ಅವರು ಯಾವ ಸಾಮಾಜಿಕ ಆಂದೋಳನ ನಡೆಸಿದರು?",
                "कुवेंपु ने कौनसा सामाजिक आंदोलन चलाया?",
                listOf("Harijan Movement", "Vivaha Saraleekarana", "Anti-caste Movement", "Women's Rights"),
                listOf("ಹರಿಜನ ಚಳವಳಿ", "ವಿವಾಹ ಸರಳೀಕರಣ", "ಜಾತಿ ವಿರೋಧಿ ಚಳವಳಿ", "ಮಹಿಳಾ ಹಕ್ಕುಗಳು"),
                listOf("हरिजन आंदोलन", "विवाह सरलीकरण", "जाति विरोधी आंदोलन", "महिला अधिकार"),
                1
            ),
            QuizQuestion(
                "What does Vishwamanava mean?",
                "ವಿಶ್ವಮಾನವ ಎಂದರೇನು?",
                "विश्वमानव का अर्थ क्या है?",
                listOf("World Peace", "Universal Humanity", "Global Citizen", "World Leader"),
                listOf("ವಿಶ್ವ ಶಾಂತಿ", "ಸಾರ್ವತ್ರಿಕ ಮಾನವೀಯತೆ", "ಜಾಗತಿಕ ನಾಗರಿಕ", "ವಿಶ್ವ ನಾಯಕ"),
                listOf("विश्व शांति", "सार्वभौमिक मानवता", "वैश्विक नागरिक", "विश्व नेता"),
                1
            ),
            QuizQuestion(
                "At which university was Kuvempu Vice Chancellor?",
                "ಕುವೆಂಪು ಯಾವ ವಿಶ್ವವಿದ್ಯಾಲಯದ ಕುಲಪತಿಯಾಗಿದ್ದರು?",
                "कुवेंपु किस विश्वविद्यालय के कुलपति थे?",
                listOf("Bengaluru University", "Manipal University", "University of Mysore", "Dharwad University"),
                listOf("ಬೆಂಗಳೂರು ವಿಶ್ವವಿದ್ಯಾಲಯ", "ಮಣಿಪಾಲ ವಿಶ್ವವಿದ್ಯಾಲಯ", "ಮೈಸೂರು ವಿಶ್ವವಿದ್ಯಾಲಯ", "ಧಾರವಾಡ ವಿಶ್ವವಿದ್ಯಾಲಯ"),
                listOf("बेंगलुरु विश्वविद्यालय", "मणिपाल विश्वविद्यालय", "मैसूर विश्वविद्यालय", "धारवाड विश्वविद्यालय"),
                2
            ),
            QuizQuestion(
                "When was Kuvempu born?",
                "ಕುವೆಂಪು ಅವರ ಜನ್ಮ ದಿನಾಂಕ ಯಾವುದು?",
                "कुवेंपु का जन्म कब हुआ?",
                listOf("December 29, 1895", "December 29, 1904", "January 15, 1900", "March 10, 1910"),
                listOf("ಡಿಸೆಂಬರ್ 29, 1895", "ಡಿಸೆಂಬರ್ 29, 1904", "ಜನವರಿ 15, 1900", "ಮಾರ್ಚ್ 10, 1910"),
                listOf("29 दिसंबर 1895", "29 दिसंबर 1904", "15 जनवरी 1900", "10 मार्च 1910"),
                1
            ),
            QuizQuestion(
                "Which famous novel did Kuvempu write?",
                "ಕುವೆಂಪು ಬರೆದ ಪ್ರಸಿದ್ಧ ಕಾದಂಬರಿ ಯಾವುದು?",
                "कुवेंपु ने कौनसा प्रसिद्ध उपन्यास लिखा?",
                listOf("Kanooru Heggadati", "Malegalalli Madumagalu", "Vamshavruksha", "Parva"),
                listOf("ಕಾನೂರು ಹೆಗ್ಗಡತಿ", "ಮಳೆಗಾಲದಲ್ಲಿ ಮದುಮಗಳು", "ವಂಶವೃಕ್ಷ", "ಪರ್ವ"),
                listOf("कानूरू हेगड़ती", "मलेगल्लि मदुमगलु", "वंशवृक्ष", "पर्व"),
                1
            ),
            QuizQuestion(
                "What title was given to Kuvempu?",
                "ಕುವೆಂಪು ಅವರಿಗೆ ಯಾವ ಬಿರುದು ನೀಡಲಾಯಿತು?",
                "कुवेंपु को कौनसी उपाधि दी गई?",
                listOf("Mahakavi", "Rashtra Kavi", "Kavi Ratna", "Sahitya Ratna"),
                listOf("ಮಹಾಕವಿ", "ರಾಷ್ಟ್ರಕವಿ", "ಕವಿ ರತ್ನ", "ಸಾಹಿತ್ಯ ರತ್ನ"),
                listOf("महाकवि", "राष्ट्रकवि", "कवि रत्न", "साहित्य रत्न"),
                1
            )
        )
    )

    private fun defaultQuestions(districtName: String) = listOf(
        QuizQuestion(
            "Which state does $districtName belong to?",
            "$districtName ಯಾವ ರಾಜ್ಯಕ್ಕೆ ಸೇರಿದೆ?",
            "$districtName किस राज्य में है?",
            listOf("Tamil Nadu", "Karnataka", "Andhra Pradesh", "Kerala"),
            listOf("ತಮಿಳು ನಾಡು", "ಕರ್ನಾಟಕ", "ಆಂಧ್ರ ಪ್ರದೇಶ", "ಕೇರಳ"),
            listOf("तमिलनाडु", "कर्नाटक", "आंध्र प्रदेश", "केरल"),
            1
        ),
        QuizQuestion(
            "What is the capital of Karnataka?",
            "ಕರ್ನಾಟಕದ ರಾಜಧಾನಿ ಯಾವುದು?",
            "कर्नाटक की राजधानी कौनसी है?",
            listOf("Mysuru", "Bengaluru", "Hubli", "Mangaluru"),
            listOf("ಮೈಸೂರು", "ಬೆಂಗಳೂರು", "ಹುಬ್ಬಳ್ಳಿ", "ಮಂಗಳೂರು"),
            listOf("मैसूरु", "बेंगलुरु", "हुबली", "मंगलुरु"),
            1
        ),
        QuizQuestion(
            "How many districts does Karnataka have?",
            "ಕರ್ನಾಟಕದಲ್ಲಿ ಎಷ್ಟು ಜಿಲ್ಲೆಗಳಿವೆ?",
            "कर्नाटक में कितने जिले हैं?",
            listOf("25", "28", "30", "32"),
            listOf("25", "28", "30", "32"),
            listOf("25", "28", "30", "32"),
            2
        ),
        QuizQuestion(
            "Which river flows through Karnataka?",
            "ಕರ್ನಾಟಕದ ಮೂಲಕ ಯಾವ ನದಿ ಹರಿಯುತ್ತದೆ?",
            "कर्नाटक से होकर कौनसी नदी बहती है?",
            listOf("Ganga", "Yamuna", "Cauvery", "Brahmaputra"),
            listOf("ಗಂಗಾ", "ಯಮುನಾ", "ಕಾವೇರಿ", "ಬ್ರಹ್ಮಪುತ್ರ"),
            listOf("गंगा", "यमुना", "कावेरी", "ब्रह्मपुत्र"),
            2
        ),
        QuizQuestion(
            "What is the official language of Karnataka?",
            "ಕರ್ನಾಟಕದ ರಾಜ್ಯ ಭಾಷೆ ಯಾವುದು?",
            "कर्नाटक की राजभाषा क्या है?",
            listOf("Tamil", "Telugu", "Kannada", "Malayalam"),
            listOf("ತಮಿಳು", "ತೆಲುಗು", "ಕನ್ನಡ", "ಮಲಯಾಳಂ"),
            listOf("तमिल", "तेलुगु", "कन्नड़", "मलयालम"),
            2
        ),
        QuizQuestion(
            "Karnataka was formed on which date?",
            "ಕರ್ನಾಟಕ ಯಾವ ದಿನಾಂಕದಂದು ರಚನೆಯಾಯಿತು?",
            "कर्नाटक का गठन किस तिथि को हुआ?",
            listOf("November 1, 1956", "August 15, 1947", "January 26, 1950", "October 2, 1960"),
            listOf("ನವೆಂಬರ್ 1, 1956", "ಆಗಸ್ಟ್ 15, 1947", "ಜನವರಿ 26, 1950", "ಅಕ್ಟೋಬರ್ 2, 1960"),
            listOf("1 नवंबर 1956", "15 अगस्त 1947", "26 जनवरी 1950", "2 अक्टूबर 1960"),
            0
        ),
        QuizQuestion(
            "Which forest is famous in Karnataka?",
            "ಕರ್ನಾಟಕದಲ್ಲಿ ಯಾವ ಅರಣ್ಯ ಪ್ರಸಿದ್ಧವಾಗಿದೆ?",
            "कर्नाटक में कौनसा वन प्रसिद्ध है?",
            listOf("Sundarbans", "Bandipur Forest", "Jim Corbett", "Kaziranga"),
            listOf("ಸುಂದರ್ ಬನ್ಸ್", "ಬಂಡೀಪುರ ಅರಣ್ಯ", "ಜಿಮ್ ಕಾರ್ಬೆಟ್", "ಕಾಜಿರಂಗ"),
            listOf("सुंदरबन", "बांदीपुर वन", "जिम कॉर्बेट", "काजीरंगा"),
            1
        ),
        QuizQuestion(
            "What is Karnataka Rajyotsava Day?",
            "ಕರ್ನಾಟಕ ರಾಜ್ಯೋತ್ಸವ ದಿನ ಯಾವಾಗ?",
            "कर्नाटक राज्योत्सव दिवस कब है?",
            listOf("August 15", "November 1", "January 26", "October 2"),
            listOf("ಆಗಸ್ಟ್ 15", "ನವೆಂಬರ್ 1", "ಜನವರಿ 26", "ಅಕ್ಟೋಬರ್ 2"),
            listOf("15 अगस्त", "1 नवंबर", "26 जनवरी", "2 अक्टूबर"),
            1
        ),
        QuizQuestion(
            "Which is the largest district in Karnataka by area?",
            "ವಿಸ್ತೀರ್ಣದಲ್ಲಿ ಕರ್ನಾಟಕದ ಅತಿ ದೊಡ್ಡ ಜಿಲ್ಲೆ ಯಾವುದು?",
            "क्षेत्रफल में कर्नाटक का सबसे बड़ा जिला कौनसा है?",
            listOf("Bengaluru", "Mysuru", "Belagavi", "Ballari"),
            listOf("ಬೆಂಗಳೂರು", "ಮೈಸೂರು", "ಬೆಳಗಾವಿ", "ಬಳ್ಳಾರಿ"),
            listOf("बेंगलुरु", "मैसूरु", "बेलगावी", "बल्लारी"),
            2
        ),
        QuizQuestion(
            "What is the state bird of Karnataka?",
            "ಕರ್ನಾಟಕದ ರಾಜ್ಯ ಪಕ್ಷಿ ಯಾವುದು?",
            "कर्नाटक का राज्य पक्षी कौनसा है?",
            listOf("Peacock", "Indian Roller", "Parrot", "Flamingo"),
            listOf("ನವಿಲು", "ನೀಲಕಂಠ ಪಕ್ಷಿ", "ಗಿಳಿ", "ಫ್ಲೆಮಿಂಗೋ"),
            listOf("मोर", "नीलकंठ पक्षी", "तोता", "फ्लेमिंगो"),
            1
        )
    )
}