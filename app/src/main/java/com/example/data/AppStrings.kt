package com.example.data

import com.example.model.AppLanguage
import com.example.model.BeatStrength
import com.example.model.ChangelogEntry
import com.example.model.RhythmPreset
import com.example.model.SupportTier

data class LocalizedStrings(
    val appTitle: String,
    val appSlogan: String,
    val instruction: String,
    val scaleLabel: String,
    val rootLabel: String,
    val accLabel: String,
    val copied: String,
    val copyTooltip: String,
    val playScale: String,
    val stopScale: String,
    val loopScale: String,
    val stopLoopScale: String,
    val footer: String,
    val aboutLink: String,
    val aboutTitle: String,
    val aboutDesc: String,
    val vaziriLink: String,
    val vaziriTitle: String,
    val vaziriDesc: String,
    val backBtn: String,
    val supportBtn: String,
    val supportTitle: String,
    val supportDesc: String,
    val favoritesTab: String,
    val calculatorTab: String,
    val metronomeTab: String,
    val vaziriTab: String,
    val emptyFavorites: String,
    val emptyFavoritesDesc: String,
    val removeFavorite: String,
    val favoriteAdded: String,
    val favoriteRemoved: String,
    val notePlaceholder: String,
    val saveNote: String,
    val addNote: String,
    val editNote: String,
    val scales: Map<String, String>,
    val accidentals: Map<String, String>,
    val notes: Map<String, String>,
    val scaleDescriptions: Map<String, String>
)

object AppStrings {
    val fa = LocalizedStrings(
        appTitle = "کُرنوسُری",
        appSlogan = "روایت عدد و نغمه",
        instruction = "برای محاسبه فواصل و درجات\nدستگاه مورد نظر و نت پایه را انتخاب کنید",
        scaleLabel = "دستگاه مدنظر خود را انتخاب کنید:",
        rootLabel = "نت پایه (تونیک)",
        accLabel = "علامت عرضی",
        copied = "کپی شد",
        copyTooltip = "کپی کردن نت‌ها",
        playScale = "شنیدن گام دستگاه",
        stopScale = "توقف صدا",
        loopScale = "پخش خودکار توالی گام (تکرار)",
        stopLoopScale = "توقف پخش توالی",
        footer = "ساخته شده با عشق به موسیقی ایرانی ❤️",
        aboutLink = "درباره ما",
        aboutTitle = "درباره کُرنوسُری",
        aboutDesc = "• کُرنوسُری روایتی است از عدد و نغمه؛ ابزاری دقیق و تخصصی برای محاسبه فواصل و درجات هفت دستگاه اصلی موسیقی ایرانی؛ بدون تبلیغ و رایگان\n• سال‌ها پیش، کلنل علینقی خان وزیری با نگاهی نو، علم را با هنر ایرانی درآمیخت و بنیانی علمی برای آموزش موسیقی ایران پایه‌گذاری کرد؛ ما نیز در کُرنوسُری، با الهام از همان نگاه، کوشیده‌ایم پلی میان فناوری امروز و میراث ارزشمند موسیقی ایرانی بسازیم.\n• پیش از این، نسخه‌ای اولیه از چنین ابزاری برای اندروید به همت آقای فاضل مستخدمین حسینی طراحی و منتشر شده بود. ایده و تلاش ارزشمند ایشان، انگیزه‌بخش آغاز این مسیر برای ما بوده است؛ بدین‌وسیله مراتب قدردانی خود را اعلام می‌داریم.\n• این نسخه از کُرنوسُری با بهره‌گیری از هوش مصنوعی توسعه یافته است.\n• ناظر فنی و کیفی: عارف هاشمی راد   @arefashemi",
        vaziriLink = "درباره وزیری",
        vaziriTitle = "کلنل علینقی خان وزیری",
        vaziriDesc = "کلنل علینقی وزیری (۱۲۶۵-۱۳۵۸) موسیقی‌دان برجسته و بنیان‌گذار تئوری نوین موسیقی ایران است که با ابداع علامت‌های «سُری» و «کُرُن»، راه را برای نگارش و آموزش آکادمیک موسیقی ایرانی هموار کرد.",
        backBtn = "بازگشت",
        supportBtn = "حمایت از توسعه",
        supportTitle = "حمایت از توسعه کُرنوسُری",
        supportDesc = "کُرنوسُری یک ابزار تخصصی، رایگان و بدون تبلیغات است. پشتیبانی و همراهی شما به استمرار توسعه و بهبود امکانات برنامه کمک می‌کند.",
        favoritesTab = "نشان‌شده",
        calculatorTab = "محاسبه‌گر",
        metronomeTab = "مترونوم",
        vaziriTab = "درباره",
        emptyFavorites = "هیچ دستگاهی نشان نشده است.",
        emptyFavoritesDesc = "دستگاه‌های مورد علاقه خود را با فشردن دکمه ستاره (⭐️) ذخیره کنید تا در این بخش نمایش داده شوند.",
        removeFavorite = "حذف",
        favoriteAdded = "به نشان‌شده‌ها اضافه شد",
        favoriteRemoved = "از نشان‌شده‌ها حذف شد",
        notePlaceholder = "یادداشت شخصی (مثلاً: تمرین قطعه، کوک خاص)...",
        saveNote = "ذخیره یادداشت",
        addNote = "افزودن یادداشت",
        editNote = "ویرایش یادداشت",
        scales = mapOf(
            "شور" to "شور",
            "سه گاه" to "سه‌گاه",
            "چهارگاه" to "چهارگاه",
            "ماهور" to "ماهور",
            "همایون" to "همایون",
            "نوا" to "نوا",
            "راست پنجگاه" to "راست‌پنجگاه"
        ),
        accidentals = mapOf(
            "بکار" to "بکار",
            "دیز" to "دیز",
            "بمل" to "بمل",
            "سری" to "سری",
            "کرن" to "کرن",
            "دوبل دیز" to "دوبل دیز",
            "دوبل بمل" to "دوبل بمل",
            "دیز سری" to "دیز سُری",
            "بمل کرن" to "بمل کُرُن"
        ),
        notes = mapOf(
            "دو" to "دو", "ر" to "ر", "می" to "می", "فا" to "فا",
            "سل" to "سل", "لا" to "لا", "سی" to "سی"
        ),
        scaleDescriptions = mapOf(
            "شور" to "دستگاه شور؛ مادر موسیقی دستگاهی ایران. فواصل آن شامل ریزپرده‌های شاخص (کرن) بوده و فضایی عمیق، حزن‌انگیز و در عین حال پرصلابت دارد.",
            "سه گاه" to "دستگاه سه‌گاه؛ دارای بیشترین کاربرد ربع‌پرده‌ها در درجات پایه. حسی سرشار از رهایی، شوق معنوی و نجابت ایرانی را تداعی می‌کند.",
            "چهارگاه" to "دستگاه چهارگاه؛ باشکوه، حماسی و پرحرارت. با داشتن دو فاصله دوم بیش‌افزوده متوالی در دانگ‌های منفصل، هویتی فوق‌العاده قاطع و رزمی دارد.",
            "ماهور" to "دستگاه ماهور؛ بیانگر شادی، وقار، امید و عظمت. شباهت فواصلی با گام ماژور غربی با تحریرها و حس غنی موسیقی اصیل ایرانی.",
            "همایون" to "دستگاه همایون؛ مجلل، اشرافی و عاطفی. فواصل آن توازنی بی‌نظیر میان حزن عاشقانه و شکوه شهریاری خلق می‌کند.",
            "نوا" to "دستگاه نوا؛ عمیق، متفکرانه، عارفانه و آرامش‌بخش. دستگاهی خلوت‌گزین که فواصلی نزدیک به شور دارد اما با هویتی کاملاً مستقل و منحصربه‌فرد.",
            "راست پنجگاه" to "دستگاه راست‌پنجگاه؛ از کهن‌ترین و غنی‌ترین دستگاه‌های موسیقی ایران با امکانات وسیع مرکب‌خوانی و سفرهای مدال به تمام دستگاه‌های دیگر."
        )
    )

    val en = LocalizedStrings(
        appTitle = "Koronosori",
        appSlogan = "A Tale of Number & Melody",
        instruction = "To calculate scale degrees & intervals,\nselect the desired Dastgah and root note.",
        scaleLabel = "Select your desired Dastgah:",
        rootLabel = "Root Note (Tonic)",
        accLabel = "Accidental",
        copied = "Copied",
        copyTooltip = "Copy notes",
        playScale = "Play Dastgah Scale",
        stopScale = "Stop Audio",
        loopScale = "Auto Loop Scale Sequence",
        stopLoopScale = "Stop Sequence Playback",
        footer = "Crafted with love for Iranian music ❤️",
        aboutLink = "About Us",
        aboutTitle = "About Koronosori",
        aboutDesc = "• Koronosori is a tale of numbers and melodies; a precise and specialized tool for calculating intervals and scale degrees of the seven primary Dastgahs of Iranian classical music; ad-free and free of charge.\n• Years ago, Col. Alinaqi Khan Vaziri brought a fresh perspective by uniting science with Iranian art, establishing a scientific foundation for Iranian music education; inspired by that very vision, we at Koronosori have endeavored to bridge modern technology with the precious heritage of Iranian music.\n• Previously, an initial version of such a tool was designed and published for Android through the efforts of Mr. Fazel Mostakhdemin Hosseini. His valuable idea and effort inspired the beginning of this journey for us; we hereby express our sincere gratitude to him.\n• This version of Koronosori has been developed utilizing Artificial Intelligence.\n• Technical and Quality Supervisor: Aref Hashemi Rad   @arefashemi",
        vaziriLink = "About Vaziri",
        vaziriTitle = "Col. Alinaqi Khan Vaziri",
        vaziriDesc = "Colonel Alinaqi Vaziri (1887–1979) was a prominent musician and the founder of modern Iranian music theory who paved the way for the academic notation and teaching of Iranian music by inventing the \"Sori\" and \"Koron\" symbols.",
        backBtn = "Back",
        supportBtn = "Support Development",
        supportTitle = "Support Koronosori",
        supportDesc = "Koronosori is 100% free, independent, and ad-free. Your support directly sustains ongoing development and new features.",
        favoritesTab = "Favorites",
        calculatorTab = "Calculator",
        metronomeTab = "Metronome",
        vaziriTab = "About",
        emptyFavorites = "No Dastgahs have been favorited yet.",
        emptyFavoritesDesc = "Save your favorite Dastgahs by pressing the star button (⭐️) to display them in this section.",
        removeFavorite = "Remove",
        favoriteAdded = "Added to favorites",
        favoriteRemoved = "Removed from favorites",
        notePlaceholder = "Personal note (e.g. piece practice, specific tuning)...",
        saveNote = "Save Note",
        addNote = "Add Note",
        editNote = "Edit Note",
        scales = mapOf(
            "شور" to "Shur",
            "سه گاه" to "Segah",
            "چهارگاه" to "Chahargah",
            "ماهور" to "Mahur",
            "همایون" to "Homayoun",
            "نوا" to "Nava",
            "راست پنجگاه" to "Rast-Panjgah"
        ),
        accidentals = mapOf(
            "بکار" to "Natural",
            "دیز" to "Sharp",
            "بمل" to "Flat",
            "سری" to "Sori",
            "کرن" to "Koron",
            "دوبل دیز" to "Double Sharp",
            "دوبل بمل" to "Double Flat",
            "دیز سری" to "Sharp Sori",
            "بمل کرن" to "Flat Koron"
        ),
        notes = mapOf(
            "دو" to "Do", "ر" to "Re", "می" to "Mi", "فا" to "Fa",
            "سل" to "Sol", "لا" to "La", "سی" to "Si"
        ),
        scaleDescriptions = mapOf(
            "شور" to "Dastgah Shur; The mother of Iranian modal music. Its intervals feature prominent microtones (Koron), creating a deep, melancholic, yet majestic atmosphere.",
            "سه گاه" to "Dastgah Segah; Features the highest usage of quarter-tones across base degrees. It evokes a feeling filled with liberation, spiritual longing, and Iranian nobility.",
            "چهارگاه" to "Dastgah Chahargah; Magnificent, epic, and fervent. Containing two consecutive augmented second intervals across disjunct tetrachords, it possesses a decisive and martial identity.",
            "ماهور" to "Dastgah Mahur; Expressing joy, dignity, hope, and grandeur. While sharing interval similarities with the Western Major scale, it is enriched with authentic Iranian vocal ornaments and feeling.",
            "همایون" to "Dastgah Homayoun; Regal, aristocratic, and emotional. Its intervals create an unmatched balance between romantic melancholy and imperial majesty.",
            "نوا" to "Dastgah Nava; Deep, contemplative, mystical, and soothing. A reclusive Dastgah with intervals close to Shur, yet possessing an entirely independent and unique identity.",
            "راست پنجگاه" to "Dastgah Rast-Panjgah; One of the most ancient and richest Dastgahs of Iranian music, offering vast possibilities for modulation (Morakkab-Khani) and modal journeys to all other Dastgahs."
        )
    )

    fun forLang(lang: AppLanguage): LocalizedStrings = if (lang == AppLanguage.FA) fa else en

    val rhythmPresets = listOf(
        RhythmPreset("4/4", "۴/۴ ساده", "4/4 Common", 4, 4, listOf(BeatStrength.ACCENT, BeatStrength.NORMAL, BeatStrength.MEDIUM, BeatStrength.NORMAL)),
        RhythmPreset("3/4", "۳/۴ سنگین / رنگ", "3/4 Waltz / Reng", 3, 4, listOf(BeatStrength.ACCENT, BeatStrength.NORMAL, BeatStrength.NORMAL)),
        RhythmPreset("2/4", "۲/۴ مارش / ضربی", "2/4 March", 2, 4, listOf(BeatStrength.ACCENT, BeatStrength.NORMAL)),
        RhythmPreset("6/8", "۶/۸ شش‌هشتم ایرانی", "6/8 Persian", 6, 8, listOf(BeatStrength.ACCENT, BeatStrength.NORMAL, BeatStrength.NORMAL, BeatStrength.MEDIUM, BeatStrength.NORMAL, BeatStrength.NORMAL)),
        RhythmPreset("5/8", "۵/۸ لنگ (۳+۲)", "5/8 Odd (3+2)", 5, 8, listOf(BeatStrength.ACCENT, BeatStrength.NORMAL, BeatStrength.NORMAL, BeatStrength.MEDIUM, BeatStrength.NORMAL)),
        RhythmPreset("7/8", "۷/۸ لنگ (۲+۲+۳)", "7/8 Odd (2+2+3)", 7, 8, listOf(BeatStrength.ACCENT, BeatStrength.NORMAL, BeatStrength.MEDIUM, BeatStrength.NORMAL, BeatStrength.MEDIUM, BeatStrength.NORMAL, BeatStrength.NORMAL)),
        RhythmPreset("10/8", "۱۰/۸ ده ضربی سنتی", "10/8 Traditional", 10, 8, listOf(BeatStrength.ACCENT, BeatStrength.NORMAL, BeatStrength.NORMAL, BeatStrength.MEDIUM, BeatStrength.NORMAL, BeatStrength.MEDIUM, BeatStrength.NORMAL, BeatStrength.MEDIUM, BeatStrength.NORMAL, BeatStrength.NORMAL))
    )

    val changelogEntries = listOf(
        ChangelogEntry(
            version = "1.0.0",
            dateFa = "آذر ۱۴۰۵",
            dateEn = "November 2026",
            notesFa = listOf(
                "انتشار رسمی نسخه پایدار اصلی (۱.۰.۰) با یکپارچگی کامل طراحی و عملکرد",
                "افزودن نوار ناوبری پایینی اختصاصی با انیمیشن کراس‌فید روان بین تمام صفحات",
                "قرارگیری هوشمندانه تب نشان‌شده در کنار محاسبه‌گر و تجمیع بخش‌های «درباره ما»، «وزیری» و «نسخه‌ها»",
                "طراحی آیکون‌های وکتور مدرن و یکدست در تمام بخش‌های درباره و حمایت",
                "افزودن مترونوم اختصاصی و دقیق با سنتز صوتی بومی بدون تأخیر"
            ),
            notesEn = listOf(
                "Official v1.0.0 main stable release with unified design and performance.",
                "Dedicated mobile Bottom Navigation Bar with smooth cross-fade view transitions.",
                "Favorites tab beside Calculator and unified About Us, Vaziri, and Changelog in Tab 4.",
                "Consistent modern line-art vector icons across About and Support views.",
                "High-precision Persian Metronome powered by zero-latency native AudioTrack synthesis."
            )
        ),
        ChangelogEntry(
            version = "0.4.0",
            dateFa = "مرداد ۱۴۰۵",
            dateEn = "August 2026",
            notesFa = listOf(
                "تمرکز کامل بر ۷ دستگاه اصلی موسیقی اصیل ایرانی",
                "بهینه‌سازی عمیق سرعت و پاسخ‌دهی صوتی با سیستم نگاشت فواصل O(1)",
                "بازطراحی مدرن و جذاب صفحه اسپلش (Splash Screen)"
            ),
            notesEn = listOf(
                "Dedicated focus exclusively on the 7 primary Persian Dastgahs.",
                "Optimized audio synthesis engine with O(1) interval mapping.",
                "Modern Splash Screen redesign inspired by Persian musical aesthetics."
            )
        ),
        ChangelogEntry(
            version = "0.3.0",
            dateFa = "تیر ۱۴۰۵",
            dateEn = "July 2026",
            notesFa = listOf(
                "طراحی باکس کپسولی مات برای دکمه‌های هدر با تفکیک خطوط عمودی",
                "بهبود پایداری، بازخورد لمسی و هماهنگی بصری المان‌ها",
                "پشتیبانی کامل از تم تاریک و روشن"
            ),
            notesEn = listOf(
                "Capsule header action bar design with elegant vertical dividers.",
                "Enhanced UI stability and haptic touch feedback.",
                "Full support for dark and light themes."
            )
        ),
        ChangelogEntry(
            version = "0.2.0",
            dateFa = "خرداد ۱۴۰۵",
            dateEn = "June 2026",
            notesFa = listOf(
                "بازطراحی کامل رابط کاربری با تم لایم و دارک‌مود مدرن",
                "بازنویسی موتور صوتی با فرکانس‌های دقیق ربع‌پرده‌ای موسیقی ایرانی",
                "دوزبانه شدن کامل و هوشمند برنامه (پشتیبانی کامل از فارسی و انگلیسی)"
            ),
            notesEn = listOf(
                "Complete UI redesign with Lime theme and advanced dark mode.",
                "Rewrote audio engine for precise microtonal frequencies of Persian classical music.",
                "Full bilingual support with instant translation switch (Persian & English)."
            )
        ),
        ChangelogEntry(
            version = "0.1.0",
            dateFa = "آبان ۱۴۰۴",
            dateEn = "November 2025",
            notesFa = listOf(
                "انتشار پیش‌نسخه اولیه (آلفا) با پشتیبانی از دستگاه‌های اصلی موسیقی ایران",
                "تبدیل هوشمند درجات گام به نت‌های متناظر همراه با ربع‌پرده‌ها"
            ),
            notesEn = listOf(
                "Initial alpha release supporting main Dastgahs of Persian classical music.",
                "Smart conversion of scale degrees to equivalent notes including quarter-tones."
            )
        )
    )

    val supportTiers = listOf(
        SupportTier(
            id = 1,
            type = "coffee",
            amountFa = "۵۰,۰۰۰ تومان",
            amountEn = "50,000 Tomans ($1)",
            titleFa = "یک فنجان قهوه",
            titleEn = "A Cup of Coffee",
            descFa = "انرژی و دلگرمی برای توسعه، بهبود و نگهداری برنامه",
            descEn = "Heartwarming energy for development and maintenance"
        ),
        SupportTier(
            id = 2,
            type = "music",
            amountFa = "۱۵۰,۰۰۰ تومان",
            amountEn = "150,000 Tomans ($3)",
            titleFa = "حامی نغمه‌ها و دستگاه‌ها",
            titleEn = "Scales & Rhythms Patron",
            descFa = "پشتیبانی از توسعه مستمر و گسترش امکانات کاربردی جدید",
            descEn = "Supporting continuous development and practical new features"
        ),
        SupportTier(
            id = 3,
            type = "server",
            amountFa = "۳۵۰,۰۰۰ تومان",
            amountEn = "350,000 Tomans ($7)",
            titleFa = "پایداری و زیرساخت سرور",
            titleEn = "Server & Features Supporter",
            descFa = "کمک به پایداری سرورها، بروزرسانی‌های مداوم و توسعه هوش مصنوعی",
            descEn = "Sustaining ultra-fast hosting and continuous updates"
        ),
        SupportTier(
            id = 4,
            type = "patron",
            amountFa = "۷۰۰,۰۰۰ تومان",
            amountEn = "700,000 Tomans ($14)",
            titleFa = "حامی ویژه کُرنوسُری",
            titleEn = "Golden Patron",
            descFa = "همراهی ویژه جهت ثبت نام در تالار افتخار دوستداران هنر موسیقی ایرانی",
            descEn = "Honorary mention in our Iranian Classical Music Supporter Wall"
        )
    )
}
