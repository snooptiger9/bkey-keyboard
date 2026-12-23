package com.bbgboard.keyboard;

import java.util.HashMap;
import java.util.Map;

/**
 * Hindi text for the keyboard's own drawers (clipboard, emoji, GIF), keyed by the English
 * string the drawer code already carries. Anything missing falls back to the English text, so
 * a new drawer string is never blank in Hindi, just untranslated until it is added here.
 */
final class HindiUi {
    private HindiUi() {}

    private static final Map<String, String> TEXT = new HashMap<>();
    static {
        TEXT.put("From", "से");
        TEXT.put("To", "में");
        TEXT.put("Translate", "अनुवाद करें");
        TEXT.put("Type to translate...", "अनुवाद के लिए लिखें...");
        TEXT.put("Translation isn't available in password fields", "पासवर्ड फ़ील्ड में अनुवाद उपलब्ध नहीं है");
        TEXT.put("Translation isn't available in number fields", "नंबर फ़ील्ड में अनुवाद उपलब्ध नहीं है");
        TEXT.put("Translation is off in incognito mode", "इनकॉग्निटो मोड में अनुवाद बंद है");
        TEXT.put("Add %s to the keyboard's languages to type in it", "%s में लिखने के लिए इसे कीबोर्ड की भाषाओं में जोड़ें");
        TEXT.put("Add a Latin-letter language to the keyboard to type %s", "%s लिखने के लिए कीबोर्ड में लैटिन अक्षरों वाली कोई भाषा जोड़ें");
        TEXT.put("No internet connection for translation", "अनुवाद के लिए इंटरनेट कनेक्शन नहीं है");
        TEXT.put("Today's free translation limit is used up", "आज की मुफ़्त अनुवाद सीमा खत्म हो गई है");
        TEXT.put("Couldn't translate, try again", "अनुवाद नहीं हो सका, फिर से कोशिश करें");
        TEXT.put("To translate, only the text you type in the translate field is sent to MyMemory (mymemory.translated.net). Nothing else you type is sent, and nothing at all while the field is closed.", "अनुवाद के लिए, केवल वही टेक्स्ट MyMemory (mymemory.translated.net) को भेजा जाता है जो आप अनुवाद फ़ील्ड में लिखते हैं। आपके द्वारा लिखा गया और कुछ भी नहीं भेजा जाता, और फ़ील्ड बंद होने पर कुछ भी नहीं भेजा जाता।");
        TEXT.put("Cancel", "रद्द करें");
        TEXT.put("Agree", "सहमत हूँ");
        TEXT.put("Screenshot copied — paste it here", "स्क्रीनशॉट कॉपी हो गया — यहाँ पेस्ट करें");
        TEXT.put("Delete", "हटाएँ");
        TEXT.put("Screenshot", "स्क्रीनशॉट");
        TEXT.put("Incognito mode is on\nClipboard is hidden and nothing new is being saved",
                "इनकॉग्निटो मोड चालू है\nक्लिपबोर्ड छिपा है और कुछ नया सहेजा नहीं जा रहा");
        TEXT.put("Nothing copied yet", "अभी तक कुछ कॉपी नहीं किया");
        TEXT.put("Unpin", "अनपिन करें");
        TEXT.put("Pin", "पिन करें");
        TEXT.put("Expand", "विस्तार करें");
        TEXT.put("Collapse", "छोटा करें");
        TEXT.put("Powered by KLIPY", "KLIPY द्वारा संचालित");
        TEXT.put("Search KLIPY...", "KLIPY में खोजें...");
        TEXT.put("Search emoji...", "इमोजी खोजें...");
        TEXT.put("No emoji found", "कोई इमोजी नहीं मिला");
        TEXT.put("Undo", "पूर्ववत करें");
        TEXT.put("No recent emojis yet", "अभी तक कोई हाल का इमोजी नहीं");
        TEXT.put("  •  Long-press any emoji to delete it", "  •  किसी भी इमोजी को हटाने के लिए देर तक दबाएँ");
        TEXT.put("  •  Long-press any GIF to delete it", "  •  किसी भी GIF को हटाने के लिए देर तक दबाएँ");
        TEXT.put("Loading...", "लोड हो रहा है...");
        TEXT.put("Couldn't load: ", "लोड नहीं हो सका: ");
        TEXT.put("No results", "कोई परिणाम नहीं");
        TEXT.put("Recently used", "हाल में उपयोग किए गए");
        TEXT.put("Search results", "खोज परिणाम");
        TEXT.put("Trending now", "अभी ट्रेंडिंग");
        TEXT.put("This app doesn't allow sending GIFs here", "यह ऐप यहाँ GIF भेजने की अनुमति नहीं देता");
        TEXT.put("This app doesn't allow sending screenshots here", "यह ऐप यहाँ स्क्रीनशॉट भेजने की अनुमति नहीं देता");
        TEXT.put("Couldn't load GIF", "GIF लोड नहीं हो सका");
        TEXT.put("Couldn't load the sticker", "स्टिकर लोड नहीं हो सका");
        TEXT.put("Microphone permission is needed", "माइक्रोफ़ोन की अनुमति चाहिए");
        TEXT.put("No internet connection for voice typing", "वॉइस टाइपिंग के लिए इंटरनेट कनेक्शन नहीं है");
        TEXT.put("Voice typing failed", "वॉइस टाइपिंग नहीं हो सकी");
        TEXT.put("Voice typing isn't available on this device", "इस डिवाइस पर वॉइस टाइपिंग उपलब्ध नहीं है");
        TEXT.put("GIF copied — paste it here", "GIF कॉपी हो गया — यहाँ पेस्ट करें");
        TEXT.put("Text editing", "टेक्स्ट संपादन");
        TEXT.put("Shortcuts", "शॉर्टकट");
        TEXT.put("Incognito mode", "गुप्त मोड");
        TEXT.put("Share", "शेयर करें");
        TEXT.put("Stickers", "स्टिकर");
        TEXT.put("My stickers", "मेरे स्टिकर");
        TEXT.put("  •  Long-press your sticker to delete it", "  •  हटाने के लिए अपने स्टिकर को देर तक दबाएँ");
        TEXT.put("New sticker", "नया स्टिकर");
        TEXT.put("Type your sticker's words...", "स्टिकर के शब्द लिखें...");
        TEXT.put("Tap the sticker to change its color", "रंग बदलने के लिए स्टिकर पर टैप करें");
        TEXT.put("My sticker", "मेरा स्टिकर");
        TEXT.put("  •  Long-press any sticker to delete it", "  •  किसी भी स्टिकर को हटाने के लिए देर तक दबाएँ");
        TEXT.put("All stickers", "सभी स्टिकर");
        TEXT.put("This app doesn't allow sending stickers here", "यह ऐप यहाँ स्टिकर भेजने की अनुमति नहीं देता");
        TEXT.put("Preferences", "प्राथमिकताएँ");
        TEXT.put("Settings", "सेटिंग्स");
        TEXT.put("Emoji", "इमोजी");
        TEXT.put("Clipboard", "क्लिपबोर्ड");
        TEXT.put("Classic", "क्लासिक");
        TEXT.put("Smiling", "मुस्कान");
        TEXT.put("Love", "प्यार");
        TEXT.put("Hugging", "गले मिलना");
        TEXT.put("Flexing", "ताकत");
        TEXT.put("Animals", "जानवर");
        TEXT.put("Sad", "उदास");
        TEXT.put("Angry", "गुस्सा");
        TEXT.put("Surprised", "हैरान");
        TEXT.put("Shrug", "कंधे उचकाना");
        TEXT.put("One-handed", "एक हाथ");
        TEXT.put("Resize", "आकार बदलें");
        TEXT.put("Themes", "थीम");
        TEXT.put("Languages", "भाषाएं");
        TEXT.put("Tap + or − to pick the bar's tools", "बार के टूल चुनने के लिए + या − दबाएं");
        TEXT.put("The bar is full; remove a tool first", "बार भरा है; पहले एक टूल हटाएं");
        TEXT.put("Select", "चुनें");
        TEXT.put("Select all", "सभी चुनें");
        TEXT.put("Copy", "कॉपी करें");
        TEXT.put("Paste", "पेस्ट करें");
    }

    /** Hindi for the given English drawer text, or the English text itself if not translated yet. */
    static String get(String english) {
        String hi = TEXT.get(english);
        return hi != null ? hi : english;
    }

    static final String[] EMOJI_CATEGORIES = {
        "हाल में उपयोग किए गए",
        "चेहरे और भाव",
        "लोग और शरीर",
        "प्रकृति और आयोजन",
        "जानवर",
        "खाना और पेय",
        "यात्रा और स्थान",
        "चिह्न और झंडे"
    };
}
