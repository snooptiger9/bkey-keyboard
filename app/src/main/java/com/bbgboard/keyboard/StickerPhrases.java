package com.bbgboard.keyboard;

import java.util.HashMap;
import java.util.Map;

/**
 * The words on the stickers, per keyboard language. The keyboard draws each sticker from its
 * words when it is shown or sent (StickerRenderer), so no pictures are stored.
 */
final class StickerPhrases {
    private StickerPhrases() {}

    private static final Map<String, String[]> PHRASES = new HashMap<>();

    static {
        PHRASES.put(KeyboardPreferences.LANG_EN, new String[]{"Thanks!", "OK", "Haha", "Good morning", "Good night",
                "Congrats!", "Love you", "Miss you", "Sorry", "Wow!", "Hello!", "Bye!", "On my way", "Happy birthday!",
                "Yes!", "No way!"});
        PHRASES.put(KeyboardPreferences.LANG_AR, new String[]{"شكراً", "تم", "هههه", "صباح الخير", "تصبح على خير",
                "مبروك", "أحبك", "وحشتني", "آسف", "واو!", "يا هلا", "مع السلامة", "في الطريق", "عيد ميلاد سعيد",
                "إيه", "مستحيل!", "الله يعافيك", "إن شاء الله", "الحمدلله"});
        PHRASES.put(KeyboardPreferences.LANG_ES, new String[]{"¡Gracias!", "OK", "Jajaja", "Buenos días", "Buenas noches",
                "¡Felicidades!", "Te quiero", "Te extraño", "Lo siento", "¡Guau!", "¡Hola!", "¡Adiós!", "Voy en camino",
                "¡Feliz cumpleaños!", "¡Sí!", "¡Ni loco!"});
        PHRASES.put(KeyboardPreferences.LANG_FR, new String[]{"Merci !", "OK", "Mdr", "Bonjour", "Bonne nuit",
                "Félicitations !", "Je t'aime", "Tu me manques", "Désolé", "Waouh !", "Salut !", "Bye !", "J'arrive",
                "Joyeux anniversaire !", "Oui !", "Jamais !"});
        PHRASES.put(KeyboardPreferences.LANG_DE, new String[]{"Danke!", "OK", "Haha", "Guten Morgen", "Gute Nacht",
                "Glückwunsch!", "Hab dich lieb", "Vermiss dich", "Sorry", "Wow!", "Hallo!", "Tschüss!", "Bin unterwegs",
                "Alles Gute!", "Ja!", "Niemals!"});
        PHRASES.put(KeyboardPreferences.LANG_IT, new String[]{"Grazie!", "OK", "Ahah", "Buongiorno", "Buonanotte",
                "Congratulazioni!", "Ti voglio bene", "Mi manchi", "Scusa", "Wow!", "Ciao!", "A presto!", "Sto arrivando",
                "Buon compleanno!", "Sì!", "Neanche per sogno!"});
        PHRASES.put(KeyboardPreferences.LANG_PT, new String[]{"Obrigado!", "OK", "Ahah", "Bom dia", "Boa noite",
                "Parabéns!", "Amo-te", "Tenho saudades", "Desculpa", "Uau!", "Olá!", "Adeus!", "A caminho",
                "Feliz aniversário!", "Sim!", "Nem pensar!"});
        PHRASES.put(KeyboardPreferences.LANG_PT_BR, new String[]{"Obrigado!", "OK", "Kkkkk", "Bom dia", "Boa noite",
                "Parabéns!", "Te amo", "Saudade", "Desculpa", "Uau!", "Oi!", "Tchau!", "Tô chegando",
                "Feliz aniversário!", "Sim!", "Nem pensar!"});
        PHRASES.put(KeyboardPreferences.LANG_NL, new String[]{"Bedankt!", "OK", "Haha", "Goedemorgen", "Welterusten",
                "Gefeliciteerd!", "Hou van je", "Mis je", "Sorry", "Wauw!", "Hoi!", "Doei!", "Ik kom eraan",
                "Fijne verjaardag!", "Ja!", "Echt niet!"});
        PHRASES.put(KeyboardPreferences.LANG_PL, new String[]{"Dzięki!", "OK", "Haha", "Dzień dobry", "Dobranoc",
                "Gratulacje!", "Kocham cię", "Tęsknię", "Przepraszam", "Wow!", "Cześć!", "Pa pa!", "Już jadę",
                "Sto lat!", "Tak!", "Nie ma mowy!"});
        PHRASES.put(KeyboardPreferences.LANG_RO, new String[]{"Mulțumesc!", "OK", "Haha", "Bună dimineața", "Noapte bună",
                "Felicitări!", "Te iubesc", "Mi-e dor de tine", "Scuze", "Uau!", "Salut!", "Pa!", "Sunt pe drum",
                "La mulți ani!", "Da!", "Nici vorbă!"});
        PHRASES.put(KeyboardPreferences.LANG_CS, new String[]{"Díky!", "OK", "Haha", "Dobré ráno", "Dobrou noc",
                "Gratuluju!", "Miluju tě", "Chybíš mi", "Promiň", "Páni!", "Ahoj!", "Čau!", "Už jedu",
                "Všechno nejlepší!", "Jo!", "Ani náhodou!"});
        PHRASES.put(KeyboardPreferences.LANG_CA, new String[]{"Gràcies!", "D'acord", "Ja ja ja", "Bon dia", "Bona nit",
                "Felicitats!", "T'estimo", "Et trobo a faltar", "Ho sento", "Uau!", "Hola!", "Adéu!", "Ja vinc",
                "Per molts anys!", "Sí!", "Ni parlar-ne!"});
        PHRASES.put(KeyboardPreferences.LANG_SV, new String[]{"Tack!", "OK", "Haha", "God morgon", "God natt",
                "Grattis!", "Älskar dig", "Saknar dig", "Förlåt", "Wow!", "Hej!", "Hej då!", "Är på väg",
                "Grattis på födelsedagen!", "Ja!", "Aldrig!"});
        PHRASES.put(KeyboardPreferences.LANG_TR, new String[]{"Teşekkürler!", "Tamam", "Hahaha", "Günaydın", "İyi geceler",
                "Tebrikler!", "Seni seviyorum", "Seni özledim", "Özür dilerim", "Vay!", "Merhaba!", "Görüşürüz!",
                "Yoldayım", "İyi ki doğdun!", "Evet!", "Asla!"});
        PHRASES.put(KeyboardPreferences.LANG_ID, new String[]{"Makasih!", "Oke", "Wkwkwk", "Selamat pagi", "Selamat tidur",
                "Selamat!", "Sayang kamu", "Kangen kamu", "Maaf", "Wah!", "Halo!", "Dah!", "Lagi di jalan",
                "Selamat ulang tahun!", "Iya!", "Nggak mungkin!"});
        PHRASES.put(KeyboardPreferences.LANG_MS, new String[]{"Terima kasih!", "Okey", "Hahaha", "Selamat pagi",
                "Selamat malam", "Tahniah!", "Sayang awak", "Rindu awak", "Maaf", "Wah!", "Hai!", "Bye!",
                "Dalam perjalanan", "Selamat hari jadi!", "Ya!", "Tak mungkin!"});
        PHRASES.put(KeyboardPreferences.LANG_FIL, new String[]{"Salamat!", "Sige", "Hahaha", "Magandang umaga",
                "Magandang gabi", "Congrats!", "Mahal kita", "Miss na kita", "Sorry", "Wow!", "Hello!", "Bye!",
                "Papunta na", "Maligayang kaarawan!", "Oo!", "Ayoko!"});
        PHRASES.put(KeyboardPreferences.LANG_SW, new String[]{"Asante!", "Sawa", "Hahaha", "Habari za asubuhi",
                "Usiku mwema", "Hongera!", "Nakupenda", "Nimekumiss", "Samahani", "Lo!", "Habari!", "Kwaheri!",
                "Niko njiani", "Heri ya kuzaliwa!", "Ndiyo!", "Hapana!"});
        PHRASES.put(KeyboardPreferences.LANG_RU, new String[]{"Спасибо!", "ОК", "Ахаха", "Доброе утро", "Спокойной ночи",
                "Поздравляю!", "Люблю тебя", "Скучаю", "Прости", "Вау!", "Привет!", "Пока!", "Уже еду",
                "С днём рождения!", "Да!", "Ни за что!"});
        PHRASES.put(KeyboardPreferences.LANG_UK, new String[]{"Дякую!", "ОК", "Ахаха", "Доброго ранку", "На добраніч",
                "Вітаю!", "Кохаю тебе", "Сумую", "Вибач", "Вау!", "Привіт!", "Бувай!", "Вже їду",
                "З днем народження!", "Так!", "Нізащо!"});
        PHRASES.put(KeyboardPreferences.LANG_HI, new String[]{"धन्यवाद!", "ठीक है", "हाहाहा", "सुप्रभात", "शुभ रात्रि",
                "बधाई हो!", "प्यार है", "याद आ रही है", "माफ़ करना", "वाह!", "नमस्ते!", "अलविदा!", "आ रहा हूँ",
                "जन्मदिन मुबारक!", "हाँ!", "बिल्कुल नहीं!"});
        PHRASES.put(KeyboardPreferences.LANG_BN, new String[]{"ধন্যবাদ!", "ঠিক আছে", "হাহাহা", "শুভ সকাল", "শুভ রাত্রি",
                "অভিনন্দন!", "ভালোবাসি", "মিস করছি", "দুঃখিত", "বাহ!", "হ্যালো!", "বিদায়!", "আসছি",
                "শুভ জন্মদিন!", "হ্যাঁ!", "কখনোই না!"});
        PHRASES.put(KeyboardPreferences.LANG_FA, new String[]{"مرسی!", "باشه", "خخخخ", "صبح بخیر", "شب بخیر",
                "تبریک!", "دوستت دارم", "دلم برات تنگ شده", "ببخشید", "وای!", "سلام!", "خداحافظ!", "دارم میام",
                "تولدت مبارک!", "آره!", "عمراً!"});
        PHRASES.put(KeyboardPreferences.LANG_UR, new String[]{"شکریہ!", "ٹھیک ہے", "ہاہاہا", "صبح بخیر", "شب بخیر",
                "مبارک ہو!", "پیار ہے", "یاد آ رہی ہے", "معاف کیجیے", "واہ!", "السلام علیکم", "خدا حافظ!",
                "آ رہا ہوں", "سالگرہ مبارک!", "جی ہاں!", "ہرگز نہیں!"});
    }

    /** The stickers' words for a keyboard language; English where a language has none. */
    static String[] forLanguage(String code) {
        String[] p = code == null ? null : PHRASES.get(code);
        return p != null ? p : PHRASES.get(KeyboardPreferences.LANG_EN);
    }
}
