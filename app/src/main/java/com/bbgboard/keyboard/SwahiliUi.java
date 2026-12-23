package com.bbgboard.keyboard;

import java.util.HashMap;
import java.util.Map;

/**
 * Swahili text for the keyboard's own drawers (clipboard, emoji, GIF, text editing), keyed by the
 * English string the drawer code already carries. Anything missing falls back to the English text.
 */
final class SwahiliUi {
    private SwahiliUi() {}

    private static final Map<String, String> TEXT = new HashMap<>();
    static {
        TEXT.put("From", "Kutoka");
        TEXT.put("To", "Kwenda");
        TEXT.put("Translate", "Tafsiri");
        TEXT.put("Type to translate...", "Andika ili kutafsiri...");
        TEXT.put("Translation isn't available in password fields", "Tafsiri haipatikani kwenye sehemu za nenosiri");
        TEXT.put("Translation isn't available in number fields", "Tafsiri haipatikani kwenye sehemu za namba");
        TEXT.put("Translation is off in incognito mode", "Tafsiri imezimwa katika hali fiche");
        TEXT.put("Add %s to the keyboard's languages to type in it", "Ongeza %s kwenye lugha za kibodi ili uandike kwa lugha hiyo");
        TEXT.put("Add a Latin-letter language to the keyboard to type %s", "Ongeza lugha ya herufi za Kilatini kwenye kibodi ili uandike %s");
        TEXT.put("No internet connection for translation", "Hakuna muunganisho wa intaneti kwa kutafsiri");
        TEXT.put("Today's free translation limit is used up", "Kikomo cha tafsiri za bure cha leo kimeisha");
        TEXT.put("Couldn't translate, try again", "Imeshindwa kutafsiri, jaribu tena");
        TEXT.put("To translate, only the text you type in the translate field is sent to MyMemory (mymemory.translated.net). Nothing else you type is sent, and nothing at all while the field is closed.", "Ili kutafsiri, maandishi unayoandika kwenye sehemu ya tafsiri pekee ndiyo hutumwa kwa MyMemory (mymemory.translated.net). Hakuna kingine unachoandika kinachotumwa, na hakuna chochote kinachotumwa wakati sehemu imefungwa.");
        TEXT.put("Cancel", "Ghairi");
        TEXT.put("Agree", "Kubali");
        TEXT.put("Screenshot copied — paste it here", "Picha ya skrini imenakiliwa — ibandike hapa");
        TEXT.put("Delete", "Futa");
        TEXT.put("Screenshot", "Picha ya skrini");
        TEXT.put("Incognito mode is on\nClipboard is hidden and nothing new is being saved", "Hali fiche imewashwa\nUbao wa kunakili umefichwa na hakuna kipya kinachohifadhiwa");
        TEXT.put("Nothing copied yet", "Bado hakuna kilichonakiliwa");
        TEXT.put("Unpin", "Ondoa juu");
        TEXT.put("Pin", "Weka juu");
        TEXT.put("Expand", "Onyesha zaidi");
        TEXT.put("Collapse", "Onyesha kidogo");
        TEXT.put("Powered by KLIPY", "Inaendeshwa na KLIPY");
        TEXT.put("Search KLIPY...", "Tafuta KLIPY...");
        TEXT.put("Search emoji...", "Tafuta emoji...");
        TEXT.put("No emoji found", "Hakuna emoji iliyopatikana");
        TEXT.put("Undo", "Tendua");
        TEXT.put("No recent emojis yet", "Bado hakuna emoji za hivi karibuni");
        TEXT.put("  •  Long-press any emoji to delete it", "  •  Bonyeza emoji kwa muda kuifuta");
        TEXT.put("  •  Long-press any GIF to delete it", "  •  Bonyeza GIF kwa muda kuifuta");
        TEXT.put("Loading...", "Inapakia...");
        TEXT.put("Couldn't load: ", "Imeshindwa kupakia: ");
        TEXT.put("No results", "Hakuna matokeo");
        TEXT.put("Recently used", "Zilizotumika hivi karibuni");
        TEXT.put("Search results", "Matokeo ya utafutaji");
        TEXT.put("Trending now", "Zinazovuma sasa");
        TEXT.put("This app doesn't allow sending GIFs here", "Programu hii hairuhusu kutuma GIF hapa");
        TEXT.put("This app doesn't allow sending screenshots here", "Programu hii hairuhusu kutuma picha za skrini hapa");
        TEXT.put("Couldn't load GIF", "Imeshindwa kupakia GIF");
        TEXT.put("Couldn't load the sticker", "Imeshindwa kupakia kibandiko");
        TEXT.put("Microphone permission is needed", "Ruhusa ya maikrofoni inahitajika");
        TEXT.put("No internet connection for voice typing", "Hakuna intaneti kwa kuandika kwa sauti");
        TEXT.put("Voice typing failed", "Kuandika kwa sauti kumeshindikana");
        TEXT.put("Voice typing isn't available on this device", "Kuandika kwa sauti hakupatikani kwenye kifaa hiki");
        TEXT.put("GIF copied — paste it here", "GIF imenakiliwa — ibandike hapa");
        TEXT.put("Text editing", "Kuhariri maandishi");
        TEXT.put("Settings", "Mipangilio");
        TEXT.put("Emoji", "Emoji");
        TEXT.put("Clipboard", "Ubao wa kunakili");
        TEXT.put("Classic", "Za kawaida");
        TEXT.put("Smiling", "Tabasamu");
        TEXT.put("Love", "Upendo");
        TEXT.put("Hugging", "Kukumbatia");
        TEXT.put("Flexing", "Nguvu");
        TEXT.put("Animals", "Wanyama");
        TEXT.put("Sad", "Huzuni");
        TEXT.put("Angry", "Hasira");
        TEXT.put("Surprised", "Mshangao");
        TEXT.put("Shrug", "Kuinua mabega");
        TEXT.put("One-handed", "Mkono mmoja");
        TEXT.put("Resize", "Badilisha ukubwa");
        TEXT.put("Themes", "Mandhari");
        TEXT.put("Languages", "Lugha");
        TEXT.put("Preferences", "Mapendeleo");
        TEXT.put("Shortcuts", "Njia za mkato");
        TEXT.put("Incognito mode", "Hali fiche");
        TEXT.put("Share", "Shiriki");
        TEXT.put("Stickers", "Vibandiko");
        TEXT.put("My stickers", "Vibandiko vyangu");
        TEXT.put("  •  Long-press your sticker to delete it", "  •  Bonyeza kibandiko chako kwa muda kukifuta");
        TEXT.put("New sticker", "Kibandiko kipya");
        TEXT.put("Type your sticker's words...", "Andika maneno ya kibandiko...");
        TEXT.put("Tap the sticker to change its color", "Gusa kibandiko kubadilisha rangi yake");
        TEXT.put("My sticker", "Kibandiko changu");
        TEXT.put("  •  Long-press any sticker to delete it", "  •  Bonyeza kibandiko kwa muda kukifuta");
        TEXT.put("All stickers", "Vibandiko vyote");
        TEXT.put("This app doesn't allow sending stickers here", "Programu hii hairuhusu kutuma vibandiko hapa");
        TEXT.put("Tap + or − to pick the bar's tools", "Gusa + au − kuchagua zana za upau");
        TEXT.put("The bar is full; remove a tool first", "Upau umejaa; ondoa zana kwanza");
        TEXT.put("Select", "Chagua");
        TEXT.put("Select all", "Chagua zote");
        TEXT.put("Copy", "Nakili");
        TEXT.put("Paste", "Bandika");
    }

    /** Swahili for the given English drawer text, or the English text itself if not translated yet. */
    static String get(String english) {
        String sw = TEXT.get(english);
        return sw != null ? sw : english;
    }

    static final String[] EMOJI_CATEGORIES = {
        "Zilizotumika hivi karibuni",
        "Nyuso na hisia",
        "Watu na mwili",
        "Asili na matukio",
        "Wanyama",
        "Chakula na vinywaji",
        "Safari na maeneo",
        "Alama na bendera"
    };
}
