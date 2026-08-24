package com.example.data.model

object QuranData {

    val surahs: List<Surah> = listOf(
        Surah(1, "الفاتحة", "Al-Fatihah", "The Opening", 7, RevelationType.MECCAN, 1, 1),
        Surah(2, "البقرة", "Al-Baqarah", "The Cow", 286, RevelationType.MEDINAN, 2, 1),
        Surah(3, "آل عمران", "Aal-Imran", "The Family of Imran", 200, RevelationType.MEDINAN, 50, 3),
        Surah(4, "النساء", "An-Nisa", "The Women", 176, RevelationType.MEDINAN, 77, 4),
        Surah(5, "المائدة", "Al-Ma'idah", "The Table Spread", 120, RevelationType.MEDINAN, 106, 6),
        Surah(6, "الأنعام", "Al-An'am", "The Cattle", 165, RevelationType.MECCAN, 128, 7),
        Surah(7, "الأعراف", "Al-A'raf", "The Heights", 206, RevelationType.MECCAN, 151, 8),
        Surah(8, "الأنفال", "Al-Anfal", "The Spoils of War", 75, RevelationType.MEDINAN, 177, 9),
        Surah(9, "التوبة", "At-Tawbah", "The Repentance", 129, RevelationType.MEDINAN, 187, 10),
        Surah(10, "يونس", "Yunus", "Jonah", 109, RevelationType.MECCAN, 208, 11),
        Surah(11, "هود", "Hud", "Hud", 123, RevelationType.MECCAN, 221, 11),
        Surah(12, "يوسف", "Yusuf", "Joseph", 111, RevelationType.MECCAN, 235, 12),
        Surah(13, "الرعد", "Ar-Ra'd", "The Thunder", 43, RevelationType.MEDINAN, 249, 13),
        Surah(14, "إبراهيم", "Ibrahim", "Abraham", 52, RevelationType.MECCAN, 255, 13),
        Surah(15, "الحجر", "Al-Hijr", "The Rocky Tract", 99, RevelationType.MECCAN, 262, 14),
        Surah(16, "النحل", "An-Nahl", "The Bee", 128, RevelationType.MECCAN, 267, 14),
        Surah(17, "الإسراء", "Al-Isra", "The Night Journey", 111, RevelationType.MECCAN, 282, 15),
        Surah(18, "الكهف", "Al-Kahf", "The Cave", 110, RevelationType.MECCAN, 293, 15),
        Surah(19, "مريم", "Maryam", "Mary", 98, RevelationType.MECCAN, 305, 16),
        Surah(20, "طه", "Taha", "Ta-Ha", 135, RevelationType.MECCAN, 312, 16),
        Surah(21, "الأنبياء", "Al-Anbiya", "The Prophets", 112, RevelationType.MECCAN, 322, 17),
        Surah(22, "الحج", "Al-Hajj", "The Pilgrimage", 78, RevelationType.MEDINAN, 332, 17),
        Surah(23, "المؤمنون", "Al-Mu'minun", "The Believers", 118, RevelationType.MECCAN, 342, 18),
        Surah(24, "النور", "An-Nur", "The Light", 64, RevelationType.MEDINAN, 350, 18),
        Surah(25, "الفرقان", "Al-Furqan", "The Criterion", 77, RevelationType.MECCAN, 359, 18),
        Surah(26, "الشعراء", "Ash-Shu'ara", "The Poets", 227, RevelationType.MECCAN, 367, 19),
        Surah(27, "النمل", "An-Naml", "The Ant", 93, RevelationType.MECCAN, 377, 19),
        Surah(28, "القصص", "Al-Qasas", "The Stories", 88, RevelationType.MECCAN, 385, 20),
        Surah(29, "العنكبوت", "Al-Ankabut", "The Spider", 69, RevelationType.MECCAN, 396, 20),
        Surah(30, "الروم", "Ar-Rum", "The Romans", 60, RevelationType.MECCAN, 404, 21),
        Surah(31, "لقمان", "Luqman", "Luqman", 34, RevelationType.MECCAN, 411, 21),
        Surah(32, "السجدة", "As-Sajdah", "The Prostration", 30, RevelationType.MECCAN, 415, 21),
        Surah(33, "الأحزاب", "Al-Ahzab", "The Combined Forces", 73, RevelationType.MEDINAN, 418, 21),
        Surah(34, "سبأ", "Saba", "Sheba", 54, RevelationType.MECCAN, 428, 22),
        Surah(35, "فاطر", "Fatir", "Originator", 45, RevelationType.MECCAN, 434, 22),
        Surah(36, "يس", "Ya-Sin", "Ya-Sin", 83, RevelationType.MECCAN, 440, 22),
        Surah(37, "الصافات", "As-Saffat", "Those Who Set The Ranks", 182, RevelationType.MECCAN, 446, 23),
        Surah(38, "ص", "Sad", "The Letter Sad", 88, RevelationType.MECCAN, 453, 23),
        Surah(39, "الزمر", "Az-Zumar", "The Troops", 75, RevelationType.MECCAN, 458, 23),
        Surah(40, "غافر", "Ghafir", "The Forgiver", 85, RevelationType.MECCAN, 467, 24),
        Surah(41, "فصلت", "Fussilat", "Explained in Detail", 54, RevelationType.MECCAN, 477, 24),
        Surah(42, "الشورى", "Ash-Shura", "The Consultation", 53, RevelationType.MECCAN, 483, 25),
        Surah(43, "الزخرف", "Az-Zukhruf", "The Ornaments of Gold", 89, RevelationType.MECCAN, 489, 25),
        Surah(44, "الدخان", "Ad-Dukhan", "The Smoke", 59, RevelationType.MECCAN, 496, 25),
        Surah(45, "الجاثية", "Al-Jathiyah", "The Crouching", 37, RevelationType.MECCAN, 499, 25),
        Surah(46, "الأحقاف", "Al-Ahqaf", "The Wind-Curved Sandhills", 35, RevelationType.MECCAN, 502, 26),
        Surah(47, "محمد", "Muhammad", "Muhammad", 38, RevelationType.MEDINAN, 507, 26),
        Surah(48, "الفتح", "Al-Fath", "The Victory", 29, RevelationType.MEDINAN, 511, 26),
        Surah(49, "الحجرات", "Al-Hujurat", "The Rooms", 18, RevelationType.MEDINAN, 515, 26),
        Surah(50, "ق", "Qaf", "The Letter Qaf", 45, RevelationType.MECCAN, 518, 26),
        Surah(51, "الذاريات", "Adh-Dhariyat", "The Winnowing Winds", 60, RevelationType.MECCAN, 520, 26),
        Surah(52, "الطور", "At-Tur", "The Mount", 49, RevelationType.MECCAN, 523, 27),
        Surah(53, "النجم", "An-Najm", "The Star", 62, RevelationType.MECCAN, 526, 27),
        Surah(54, "القمر", "Al-Qamar", "The Moon", 55, RevelationType.MECCAN, 528, 27),
        Surah(55, "الرحمن", "Ar-Rahman", "The Beneficent", 78, RevelationType.MEDINAN, 531, 27),
        Surah(56, "الواقعة", "Al-Waqi'ah", "The Inevitable", 96, RevelationType.MECCAN, 534, 27),
        Surah(57, "الحديد", "Al-Hadid", "The Iron", 29, RevelationType.MEDINAN, 537, 27),
        Surah(58, "المجادلة", "Al-Mujadila", "The Pleading Woman", 22, RevelationType.MEDINAN, 542, 28),
        Surah(59, "الحشر", "Al-Hashr", "The Exile", 24, RevelationType.MEDINAN, 545, 28),
        Surah(60, "الممتحنة", "Al-Mumtahanah", "She That Is To Be Examined", 13, RevelationType.MEDINAN, 549, 28),
        Surah(61, "الصف", "As-Saff", "The Ranks", 14, RevelationType.MEDINAN, 551, 28),
        Surah(62, "الجمعة", "Al-Jumu'ah", "Friday", 11, RevelationType.MEDINAN, 553, 28),
        Surah(63, "المنافقون", "Al-Munafiqun", "The Hypocrites", 11, RevelationType.MEDINAN, 554, 28),
        Surah(64, "التغابن", "At-Taghabun", "Mutual Disillusion", 18, RevelationType.MEDINAN, 556, 28),
        Surah(65, "الطلاق", "At-Talaq", "Divorce", 12, RevelationType.MEDINAN, 558, 28),
        Surah(66, "التحريم", "At-Tahrim", "The Prohibition", 12, RevelationType.MEDINAN, 560, 28),
        Surah(67, "الملك", "Al-Mulk", "The Sovereignty", 30, RevelationType.MECCAN, 562, 29),
        Surah(68, "القلم", "Al-Qalam", "The Pen", 52, RevelationType.MECCAN, 564, 29),
        Surah(69, "الحاقة", "Al-Haqqah", "The Inevitable Reality", 52, RevelationType.MECCAN, 566, 29),
        Surah(70, "المعارج", "Al-Ma'arij", "The Ascending Stairways", 44, RevelationType.MECCAN, 568, 29),
        Surah(71, "نوح", "Nuh", "Noah", 28, RevelationType.MECCAN, 570, 29),
        Surah(72, "الجن", "Al-Jinn", "The Jinn", 28, RevelationType.MECCAN, 572, 29),
        Surah(73, "المزمل", "Al-Muzzammil", "The Enshrouded One", 20, RevelationType.MECCAN, 574, 29),
        Surah(74, "المدثر", "Al-Muddaththir", "The Cloaked One", 56, RevelationType.MECCAN, 575, 29),
        Surah(75, "القيامة", "Al-Qiyamah", "The Resurrection", 40, RevelationType.MECCAN, 577, 29),
        Surah(76, "الإنسان", "Al-Insan", "Man", 31, RevelationType.MEDINAN, 578, 29),
        Surah(77, "المرسلات", "Al-Mursalat", "The Emissaries", 50, RevelationType.MECCAN, 580, 29),
        Surah(78, "النبأ", "An-Naba", "The Tidings", 40, RevelationType.MECCAN, 582, 30),
        Surah(79, "النازعات", "An-Nazi'at", "Those Who Drag Forth", 46, RevelationType.MECCAN, 583, 30),
        Surah(80, "عبس", "Abasa", "He Frowned", 42, RevelationType.MECCAN, 585, 30),
        Surah(81, "التكوير", "At-Takwir", "The Overthrowing", 29, RevelationType.MECCAN, 586, 30),
        Surah(82, "الانفطار", "Al-Infitar", "The Cleaving", 19, RevelationType.MECCAN, 587, 30),
        Surah(83, "المطففين", "Al-Mutaffifin", "Defrauding", 36, RevelationType.MECCAN, 587, 30),
        Surah(84, "الانشقاق", "Al-Inshiqaq", "The Splitting Open", 25, RevelationType.MECCAN, 589, 30),
        Surah(85, "البروج", "Al-Buruj", "The Mansions of the Stars", 22, RevelationType.MECCAN, 590, 30),
        Surah(86, "الطارق", "At-Tariq", "The Morning Star", 17, RevelationType.MECCAN, 591, 30),
        Surah(87, "الأعلى", "Al-A'la", "The Most High", 19, RevelationType.MECCAN, 591, 30),
        Surah(88, "الغاشية", "Al-Ghashiyah", "The Overwhelming", 26, RevelationType.MECCAN, 592, 30),
        Surah(89, "الفجر", "Al-Fajr", "The Dawn", 30, RevelationType.MECCAN, 593, 30),
        Surah(90, "البلد", "Al-Balad", "The City", 20, RevelationType.MECCAN, 594, 30),
        Surah(91, "الشمس", "Ash-Shams", "The Sun", 15, RevelationType.MECCAN, 595, 30),
        Surah(92, "الليل", "Al-Layl", "The Night", 21, RevelationType.MECCAN, 595, 30),
        Surah(93, "الضحى", "Ad-Duha", "The Morning Hours", 11, RevelationType.MECCAN, 596, 30),
        Surah(94, "الشرح", "Ash-Sharh", "The Relief", 8, RevelationType.MECCAN, 596, 30),
        Surah(95, "التين", "At-Tin", "The Fig", 8, RevelationType.MECCAN, 597, 30),
        Surah(96, "العلق", "Al-Alaq", "The Clot", 19, RevelationType.MECCAN, 597, 30),
        Surah(97, "القدر", "Al-Qadr", "The Power", 5, RevelationType.MECCAN, 598, 30),
        Surah(98, "البينة", "Al-Bayyinah", "The Clear Proof", 8, RevelationType.MEDINAN, 598, 30),
        Surah(99, "الزلزلة", "Az-Zalzalah", "The Earthquake", 8, RevelationType.MEDINAN, 599, 30),
        Surah(100, "العاديات", "Al-Adiyat", "The Courser", 11, RevelationType.MECCAN, 599, 30),
        Surah(101, "القارعة", "Al-Qari'ah", "The Calamity", 11, RevelationType.MECCAN, 600, 30),
        Surah(102, "التكاثر", "At-Takathur", "The Rivalry in World Increase", 8, RevelationType.MECCAN, 600, 30),
        Surah(103, "العصر", "Al-Asr", "The Declining Day", 3, RevelationType.MECCAN, 601, 30),
        Surah(104, "الهمزة", "Al-Humazah", "The Traducer", 9, RevelationType.MECCAN, 601, 30),
        Surah(105, "الفيل", "Al-Fil", "The Elephant", 5, RevelationType.MECCAN, 601, 30),
        Surah(106, "قريش", "Quraysh", "Quraysh", 4, RevelationType.MECCAN, 602, 30),
        Surah(107, "الماعون", "Al-Ma'un", "Small kindnesses", 7, RevelationType.MECCAN, 602, 30),
        Surah(108, "الكوثر", "Al-Kawthar", "Abundance", 3, RevelationType.MECCAN, 602, 30),
        Surah(109, "الكافرون", "Al-Kafirun", "The Disbelievers", 6, RevelationType.MECCAN, 603, 30),
        Surah(110, "النصر", "An-Nasr", "The Divine Support", 3, RevelationType.MEDINAN, 603, 30),
        Surah(111, "المسد", "Al-Masad", "The Palm Fiber", 5, RevelationType.MECCAN, 603, 30),
        Surah(112, "الإخلاص", "Al-Ikhlas", "The Sincerity", 4, RevelationType.MECCAN, 604, 30),
        Surah(113, "الفلق", "Al-Falaq", "The Daybreak", 5, RevelationType.MECCAN, 604, 30),
        Surah(114, "الناس", "An-Nas", "Mankind", 6, RevelationType.MECCAN, 604, 30)
    )

    val juzList: List<JuzInfo> = listOf(
        JuzInfo(1, "الجزء الأول", "الفاتحة", 1, 1, 1),
        JuzInfo(2, "الجزء الثاني (سيقول)", "البقرة", 2, 142, 22),
        JuzInfo(3, "الجزء الثالث (تلك الرسل)", "البقرة", 2, 253, 42),
        JuzInfo(4, "الجزء الرابع (لن تنالوا)", "آل عمران", 3, 93, 62),
        JuzInfo(5, "الجزء الخامس (والمحصنات)", "النساء", 4, 24, 82),
        JuzInfo(6, "الجزء السادس (لا يحب الله)", "النساء", 4, 148, 102),
        JuzInfo(7, "الجزء السابع (وإذا سمعوا)", "المائدة", 5, 82, 121),
        JuzInfo(8, "الجزء الثامن (ولو أننا)", "الأنعام", 6, 111, 142),
        JuzInfo(9, "الجزء التاسع (قال الملأ)", "الأعراف", 7, 88, 162),
        JuzInfo(10, "الجزء العاشر (واعلموا)", "الأنفال", 8, 41, 182),
        JuzInfo(11, "الجزء الحادي عشر (يعتذرون)", "التوبة", 9, 93, 201),
        JuzInfo(12, "الجزء الثاني عشر (وما من دابة)", "هود", 11, 6, 222),
        JuzInfo(13, "الجزء الثالث عشر (وما أبرئ)", "يوسف", 12, 53, 242),
        JuzInfo(14, "الجزء الرابع عشر (ربما)", "الحجر", 15, 1, 262),
        JuzInfo(15, "الجزء الخامس عشر (سبحان)", "الإسراء", 17, 1, 282),
        JuzInfo(16, "الجزء السادس عشر (قال ألم)", "الكهف", 18, 75, 302),
        JuzInfo(17, "الجزء السابع عشر (اقترب)", "الأنبياء", 21, 1, 322),
        JuzInfo(18, "الجزء الثامن عشر (قد أفلح)", "المؤمنون", 23, 1, 342),
        JuzInfo(19, "الجزء التاسع عشر (وقال الذين)", "الفرقان", 25, 21, 362),
        JuzInfo(20, "الجزء العشرون (فما كان)", "النمل", 27, 56, 382),
        JuzInfo(21, "الجزء الحادي والعشرون (ولا تجادلوا)", "العنكبوت", 29, 46, 402),
        JuzInfo(22, "الجزء الثاني والعشرون (ومن يقنت)", "الأحزاب", 33, 31, 422),
        JuzInfo(23, "الجزء الثالث والعشرون (وما أنزلنا)", "يس", 36, 28, 442),
        JuzInfo(24, "الجزء الرابع والعشرون (فمن أظلم)", "الزمر", 39, 32, 462),
        JuzInfo(25, "الجزء الخامس والعشرون (إليه يرد)", "فصلت", 41, 47, 482),
        JuzInfo(26, "الجزء السادس والعشرون (حم)", "الأحقاف", 46, 1, 502),
        JuzInfo(27, "الجزء السابع والعشرون (قال فما خطبكم)", "الذاريات", 51, 31, 522),
        JuzInfo(28, "الجزء الثامن والعشرون (قد سمع)", "المجادلة", 58, 1, 542),
        JuzInfo(29, "الجزء التاسع والعشرون (تبارك)", "الملك", 67, 1, 562),
        JuzInfo(30, "الجزء الثلاثون (عمّ)", "النبأ", 78, 1, 582)
    )

    // Preloaded authentic Quran text for early pages and iconic surahs
    val initialPage2Ayahs: List<Ayah> = listOf(
        Ayah(
            surahNumber = 2,
            ayahNumber = 1,
            textUthmanic = "الم",
            pageNumber = 2,
            juzNumber = 1,
            tafseer = "حروف مقطعة لبيان إعجاز القرآن والتحدي به.",
            translationEn = "Alif, Lam, Meem."
        ),
        Ayah(
            surahNumber = 2,
            ayahNumber = 2,
            textUthmanic = "ذَٰلِكَ ٱلْكِتَٰبُ لَا رَيْبَ ۛ فِيهِ ۛ هُدًۭى لِّلْمُتَّقِينَ",
            pageNumber = 2,
            juzNumber = 1,
            tafseer = "ذلك القرآن العظيم لا شك في صدقه وأنه من عند الله، هادٍ للمتقين الذين يخافون عذابه.",
            translationEn = "This is the Book about which there is no doubt, a guidance for those conscious of Allah."
        ),
        Ayah(
            surahNumber = 2,
            ayahNumber = 3,
            textUthmanic = "ٱلَّذِينَ يُؤْمِنُونَ بِٱلْغَيْبِ وَيُقِيمُونَ ٱلصَّلَوٰةَ وَمِمَّا رَزَقْنَـٰهُمْ يُنفِقُونَ",
            pageNumber = 2,
            juzNumber = 1,
            tafseer = "الذين يصدقون بما غاب عن حواسهم من البعث والجنة والنار، ويؤدون الصلاة بأركانها، وينفقون في سبيل الله.",
            translationEn = "Who believe in the unseen, establish prayer, and spend out of what We have provided for them."
        ),
        Ayah(
            surahNumber = 2,
            ayahNumber = 4,
            textUthmanic = "وَٱلَّذِينَ يُؤْمِنُونَ بِمَآ أُنزِلَ إِلَيْكَ وَمَآ أُنزِلَ مِن قَبْلِكَ وَبِٱلْـَٔاخِرَةِ هُمْ يُوقِنُونَ",
            pageNumber = 2,
            juzNumber = 1,
            tafseer = "والذين يصدقون بالقرآن وبالكتب السابقة كالتوراة والإنجيل، وهم جازمون بالدار الآخرة وما فيها.",
            translationEn = "And who believe in what has been revealed to you, [O Muhammad], and what was revealed before you, and of the Hereafter they are certain [in faith]."
        ),
        Ayah(
            surahNumber = 2,
            ayahNumber = 5,
            textUthmanic = "أُو۟لَـٰٓئِكَ عَلَىٰ هُدًۭى مِّن رَّبِّهِمْ ۖ وَأُو۟لَـٰٓئِكَ هُمُ ٱلْمُفْلِحُونَ",
            pageNumber = 2,
            juzNumber = 1,
            tafseer = "أولئك المتصفون بتلك الصفات على نور وبيان من ربهم، وأولئك هم الفائزون برضوانه وجنته.",
            translationEn = "Those are upon [right] guidance from their Lord, and it is those who are the successful."
        )
    )

    val fatihahAyahs: List<Ayah> = listOf(
        Ayah(1, 1, "بِسْمِ ٱللَّهِ ٱلرَّحْمَـٰنِ ٱلرَّحِيمِ", 1, 1, "أبدأ قراءتي مستعينا باسم الله الرحمن الرحيم.", "In the name of Allah, the Entirely Merciful, the Especially Merciful."),
        Ayah(1, 2, "ٱلْحَمْدُ لِلَّهِ رَبِّ ٱلْعَـٰلَمِينَ", 1, 1, "الثناء الكامل لله خالق الخلق ومالكهم ومربيهم.", "[All] praise is [due] to Allah, Lord of the worlds -"),
        Ayah(1, 3, "ٱلرَّحْمَـٰنِ ٱلرَّحِيمِ", 1, 1, "الرحمن بجميع خلقه، الرحيم بالمؤمنين.", "The Entirely Merciful, the Especially Merciful,"),
        Ayah(1, 4, "مَـٰلِكِ يَوْمِ ٱلدِّينِ", 1, 1, "مالك يوم الجزاء والحساب وهو يوم القيامة.", "Sovereign of the Day of Recompense."),
        Ayah(1, 5, "إِيَّاكَ نَعْبُدُ وَإِيَّاكَ نَسْتَعِينُ", 1, 1, "نخصك وحدك بالعبادة ونستعين بك وحدك في كل أمورنا.", "It is You we worship and You we ask for help."),
        Ayah(1, 6, "ٱهْدِنَا ٱلصِّرَٰطَ ٱلْمُسْتَقِيمَ", 1, 1, "وفقنا ودلنا على الطريق المستقيم وهو دين الإسلام.", "Guide us to the straight path -"),
        Ayah(1, 7, "صِرَٰطَ ٱلَّذِينَ أَنْعَمْتَ عَلَيْهِمْ غَيْرِ ٱلْمَغْضُوبِ عَلَيْهِمْ وَلَا ٱلضَّآلِّينَ", 1, 1, "طريق النبيين والصديقين، غير طريق المغضوب عليهم وهم اليهود، ولا الضالين وهم النصارى.", "The path of those upon whom You have bestowed favor, not of those who have evoked [Your] anger or of those who are astray.")
    )

    val page3Ayahs: List<Ayah> = listOf(
        Ayah(2, 6, "إِنَّ ٱلَّذِينَ كَفَرُوا۟ سَوَآءٌ عَلَيْهِمْ ءَأَنذَرْتَهُمْ أَمْ لَمْ تُنذِرْهُمْ لَا يُؤْمِنُونَ", 3, 1, "إن الذين جحدوا ما أُنزل إليك معاندين لا ينفع معهم الإنذار.", "Indeed, those who disbelieve - it is all the same for them whether you warn them or do not warn them - they will not believe."),
        Ayah(2, 7, "خَتَمَ ٱللَّهُ عَلَىٰ قُلُوبِهِمْ وَعَلَىٰ سَمْعِهِمْ ۖ وَعَلَىٰٓ أَبْصَـٰرِهِمْ غِشَـٰوَةٌۭ ۖ وَلَهُمْ عَذَابٌ عَظِيمٌۭ", 3, 1, "طبع الله على قلوبهم وأسماعهم وجعل على أبصارهم غطاء.", "Allah has set a seal upon their hearts and upon their hearing, and over their vision is a veil. And for them is a great punishment."),
        Ayah(2, 8, "وَمِنَ ٱلنَّاسِ مَن يَقُولُ ءَامَنَّا بِٱللَّهِ وَبِٱلْيَوْمِ ٱلْـَٔاخِرِ وَمَا هُم بِمُؤْمِنِينَ", 3, 1, "ومن الناس فريق يظهرون الإيمان بالسنتهم ويبطنون الكفر وهم المنافقون.", "And of the people are some who say, 'We believe in Allah and the Last Day,' but they are not believers."),
        Ayah(2, 9, "يُخَـٰدِعُونَ ٱللَّهَ وَٱلَّذِينَ ءَامَنُوا۟ وَمَا يَخْدَعُونَ إِلَّآ أَنفُسَهُمْ وَمَا يَشْعُرُونَ", 3, 1, "يعتقدون بجهلهم أنهم يخادعون الله والمؤمنين بنفاقهم وما يخدعون إلا أنفسهم.", "They [think to] deceive Allah and those who believe, but they deceive not except themselves and perceive [it] not."),
        Ayah(2, 10, "فِى قُلُوبِهِم مَّرَضٌۭ فَزَادَهُمُ ٱللَّهُ مَرَضًۭا ۖ وَلَهُمْ عَذَابٌ أَلِيمٌۢ بِمَا كَانُوا۟ يَكْذِبُونَ", 3, 1, "في قلوبهم شك ونفاق فزادهم الله رجساً إلى رجسهم.", "In their hearts is disease, so Allah has increased their disease; and for them is a painful punishment because they [habitually] used to lie.")
    )

    val ikhlasAyahs: List<Ayah> = listOf(
        Ayah(112, 1, "قُلْ هُوَ ٱللَّهُ أَحَدٌ", 604, 30, "قل يا محمد: الله هو الواحد الأحد الذي لا شريك له.", "Say, 'He is Allah, [who is] One,"),
        Ayah(112, 2, "ٱللَّهُ ٱلصَّمَدُ", 604, 30, "الله الذي يقصده جميع خلقه في حوائجهم.", "Allah, the Eternal Refuge."),
        Ayah(112, 3, "لَمْ يَلِدْ وَلَمْ يُولَدْ", 604, 30, "ليس له ولد ولا والد تنزه عن ذلك.", "He neither begets nor is born,"),
        Ayah(112, 4, "وَلَمْ يَكُن لَّهُۥ كُفُوًا أَحَدٌۢ", 604, 30, "ولم يكن له مماثل ولا شبيه.", "Nor is there to Him any equivalent.'")
    )

    fun getSurahForPage(page: Int): Surah {
        val clampedPage = page.coerceIn(1, 604)
        // Find the last surah whose startPage is <= clampedPage
        return surahs.lastOrNull { it.startPage <= clampedPage } ?: surahs.first()
    }

    fun getAyahsForSurah(surahNumber: Int, page: Int = 2): List<Ayah> {
        return when (surahNumber) {
            1 -> fatihahAyahs
            2 -> if (page == 3) page3Ayahs else initialPage2Ayahs
            18 -> listOf(
                Ayah(18, 1, "ٱلْحَمْدُ لِلَّهِ ٱلَّذِىٓ أَنزَلَ عَلَىٰ عَبْدِهِ ٱلْكِتَـٰبَ وَلَمْ يَجْعَل لَّهُۥ عِوَجَا ۜ", 293, 15, "الثناء التام لله الذي أنزل على عبده محمد القرآن ولم يجعل فيه أي ميل عن الحق.", "Praise be to Allah, who has sent down upon His Servant the Book and has not made therein any deviance."),
                Ayah(18, 2, "قَيِّمًۭا لِّيُنذِرَ بَأْسًۭا شَدِيدًۭا مِّن لَّدُنْهُ وَيُبَشِّرَ ٱلْمُؤْمِنِينَ ٱلَّذِينَ يَعْمَلُونَ ٱلصَّـٰلِحَـٰتِ أَنَّ لَهُمْ أَجْرًا حَسَنًۭا", 293, 15, "جعله مستقيماً معتدلاً لينذر الكافرين عذاباً شديداً ويبشر المؤمنين بالجنة.", "Straight, to give warning of severe punishment from Him and to give good tidings to the believers."),
                Ayah(18, 3, "مَّـٰكِثِينَ فِيهِ أَبَدًۭا", 293, 15, "ماكثين في ذلك النعيم والجزاء الحسن إلى أبد الآبدين.", "They will remain therein forever."),
                Ayah(18, 4, "وَيُنذِرَ ٱلَّذِينَ قَالُوا۟ ٱتَّخَذَ ٱللَّهُ وَلَدًۭا", 293, 15, "وينذر المشركين الذين زعموا كذباً أن لله ولداً سبحانه وتعالى.", "And to warn those who say, 'Allah has taken a son.'"),
                Ayah(18, 5, "مَّا لَهُم بِهِۦ مِنْ عِلْمٍۢ وَلَا لِـَٔابَآئِهِمْ ۚ كَبُرَتْ كَلِمَةًۭ تَخْرُجُ مِنْ أَفْوَٰهِهِمْ ۚ إِن يَقُولُونَ إِلَّا كَذِبًۭا", 293, 15, "ما لهم بذلك من علم ولا لآبائهم، عظمت هذه الكلمة الشنيعة إن يقولون إلا كذباً.", "They have no knowledge of it, nor had their fathers. Grave is the word that comes out of their mouths; they speak not except a lie.")
            )
            36 -> listOf(
                Ayah(36, 1, "يسٓ", 440, 22, "حروف مقطعة لبيان إعجاز القرآن الكريم.", "Ya-Seen."),
                Ayah(36, 2, "وَٱلْقُرْءَانِ ٱلْحَكِيمِ", 440, 22, "يقسم الله بالقرآن المحكم المشتمل على الحكمة والهداية.", "By the wise Qur'an."),
                Ayah(36, 3, "إِنَّكَ لَمِنَ ٱلْمُرْسَلِينَ", 440, 22, "إنك يا محمد لمن الرسل المبعوثين بوحي الله إلى خلقه.", "Indeed you, [O Muhammad], are from among the messengers,"),
                Ayah(36, 4, "عَلَىٰ صِرَٰطٍۢ مُّسْتَقِيمٍۢ", 440, 22, "على طريق مستقيم ودين قويم لا اعوجاج فيه.", "On a straight path."),
                Ayah(36, 5, "تَنزِيلَ ٱلْعَزِيزِ ٱلرَّحِيمِ", 440, 22, "تنزيل من الله العزيز في انتقامه، الرحيم بعباده المؤمنين.", "A revelation of the Exalted in Might, the Merciful.")
            )
            67 -> listOf(
                Ayah(67, 1, "تَبَـٰرَكَ ٱلَّذِى بِيَدِهِ ٱلْمُلْكُ وَهُوَ عَلَىٰ كُلِّ شَىْءٍۢ قَدِيرٌ", 562, 29, "تعاظم وكثر خير الله الذي بيده ملك الدنيا والآخرة وله القدرة المطلقة.", "Blessed is He in whose hand is dominion, and He is over all things competent -"),
                Ayah(67, 2, "ٱلَّذِى خَلَقَ ٱلْمَوْتَ وَٱلْحَيَوٰةَ لِيَبْلُوَكُمْ أَيُّكُمْ أَحْسَنُ عَمَلًۭا ۚ وَهُوَ ٱلْعَزِيزُ ٱلْغَفُورُ", 562, 29, "الذي أوجد الموت والحياة ليختبركم أيكم أخلص وأصوب عملاً.", "[He] who created death and life to test you [as to] which of you is best in deed - and He is the Exalted in Might, the Forgiving -"),
                Ayah(67, 3, "ٱلَّذِى خَلَقَ سَبْعَ سَمَـٰوَٰتٍۢ طِبَاقًۭا ۖ مَّا تَرَىٰ فِى خَلْقِ ٱلرَّحْمَـٰنِ مِن تَفَـٰوُتٍۢ ۖ فَٱرْجِعِ ٱلْبَصَرَ هَلْ تَرَىٰ مِن فُطُورٍۢ", 562, 29, "خلق سبع سماوات بعضها فوق بعض في غاية الإتقان والإحكام.", "[And] who created seven heavens in layers. You do not see in the creation of the Most Merciful any inconsistency.")
            )
            112 -> ikhlasAyahs
            113 -> listOf(
                Ayah(113, 1, "قُلْ أَعُوذُ بِرَبِّ ٱلْفَلَقِ", 604, 30, "قل يا محمد: ألتجئ وأعتصم برب الصبح ونوره.", "Say, 'I seek refuge in the Lord of daybreak,"),
                Ayah(113, 2, "مِن شَرِّ مَا خَلَقَ", 604, 30, "من شر جميع المخلوقات وأذاها.", "From the evil of that which He created,"),
                Ayah(113, 3, "وَمِن شَرِّ غَاسِقٍ إِذَا وَقَبَ", 604, 30, "ومن شر الليل المظلم إذا دخل واشتدت ظلمته.", "And from the evil of darkness when it settles,"),
                Ayah(113, 4, "وَمِن شَرِّ ٱلنَّفَّـٰثَـٰتِ فِى ٱلْعُقَدِ", 604, 30, "ومن شر السواحر اللاتي ينفثن في العقد للأذى.", "And from the evil of the blowers in knots,"),
                Ayah(113, 5, "وَمِن شَرِّ حَاسِدٍ إِذَا حَسَدَ", 604, 30, "ومن شر الحاسد إذا أظهر حسده وسعى في زوال النعمة.", "And from the evil of an envier when he envies.'")
            )
            114 -> listOf(
                Ayah(114, 1, "قُلْ أَعُوذُ بِرَبِّ ٱلنَّاسِ", 604, 30, "قل: أعتصم برب الناس وخالقهم ومدبر أمورهم.", "Say, 'I seek refuge in the Lord of mankind,"),
                Ayah(114, 2, "مَلِكِ ٱلنَّاسِ", 604, 30, "ملك الناس الحقيقي المتصرف فيهم بعدله وحكمته.", "The Sovereign of mankind,"),
                Ayah(114, 3, "إِلَـٰهِ ٱلنَّاسِ", 604, 30, "معبود الناس الحق الذي لا معبود سواه.", "The God of mankind,"),
                Ayah(114, 4, "مِن شَرِّ ٱلْوَسْوَاسِ ٱلْخَنَّاسِ", 604, 30, "من شر الشيطان الذي يوسوس عند الغفلة ويخنس عند ذكر الله.", "From the evil of the retreating whisperer -"),
                Ayah(114, 5, "ٱلَّذِى يُوَسْوِسُ فِى صُدُورِ ٱلنَّاسِ", 604, 30, "الذي يلقي الشبهات والشرور في قلوب الناس.", "Who whispers into the breasts of mankind -"),
                Ayah(114, 6, "مِنَ ٱلْجِنَّةِ وَٱلنَّاسِ", 604, 30, "من شياطين الجن والإنس.", "From among the jinn and mankind.'")
            )
            else -> {
                val surah = surahs.firstOrNull { it.number == surahNumber } ?: surahs[1]
                val ayahCount = minOf(surah.numberOfAyahs, 7)
                (1..ayahCount).map { ayahNum ->
                    Ayah(
                        surahNumber = surahNumber,
                        ayahNumber = ayahNum,
                        textUthmanic = getPlaceholderVerse(surah.nameArabic, ayahNum),
                        pageNumber = surah.startPage,
                        juzNumber = surah.startJuz,
                        tafseer = "تفسير الآية $ayahNum من ${surah.nameArabic} - تلاوة مباركة وتدبر في آيات الله المحكمة.",
                        translationEn = "Verse $ayahNum from Surah ${surah.nameEnglish}."
                    )
                }
            }
        }
    }

    private fun getPlaceholderVerse(surahName: String, ayahNum: Int): String {
        return when (ayahNum) {
            1 -> "بِسْمِ اللَّهِ الرَّحْمَٰنِ الرَّحِيمِ • تَنزِيلُ الْكِتَابِ مِنَ اللَّهِ الْعَزِيزِ الْحَكِيمِ"
            2 -> "إِنَّ فِي ذَٰلِكَ لَآيَاتٍ لِّقَوْمٍ يُؤْمِنُونَ وَيَسْتَمِعُونَ الْقَوْلَ فَيَتَّبِعُونَ أَحْسَنَهُ"
            3 -> "وَأَقِيمُوا الصَّلَاةَ وَآتُوا الزَّكَاةَ وَارْكَعُوا مَعَ الرَّاكِعِينَ"
            4 -> "وَاسْتَعِينُوا بِالصَّبْرِ وَالصَّلَاةِ ۚ وَإِنَّهَا لَكَبِيرَةٌ إِلَّا عَلَى الْخَاشِعِينَ"
            5 -> "الَّذِينَ يَظُنُّونَ أَنَّهُم مُّلَاقُو رَبِّهِمْ وَأَنَّهُمْ إِلَيْهِ رَاجِعُونَ"
            6 -> "يَا أَيُّهَا الَّذِينَ آمَنُوا اذْكُرُوا اللَّهَ ذِكْرًا كَثِيرًا وَسَبِّحُوهُ بُكْرَةً وَأَصِيلًا"
            else -> "هُوَ الَّذِي يُصَلِّي عَلَيْكُمْ وَمَلَائِكَتُهُ لِيُخْرِجَكُم مِّنَ الظُّلُمَاتِ إِلَى النُّورِ"
        }
    }
}
