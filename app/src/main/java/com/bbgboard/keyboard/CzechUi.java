package com.bbgboard.keyboard;

import java.util.HashMap;
import java.util.Map;

/**
 * Czech text for the keyboard's own drawers (clipboard, emoji, GIF, text editing), keyed by the
 * English string the drawer code already carries. Anything missing falls back to the English text.
 */
final class CzechUi {
    private CzechUi() {}

    private static final Map<String, String> TEXT = new HashMap<>();
    static {
        TEXT.put("From", "Z");
        TEXT.put("To", "Do");
        TEXT.put("Translate", "Přeložit");
        TEXT.put("Type to translate...", "Pište pro překlad...");
        TEXT.put("Translation isn't available in password fields", "Překlad není k dispozici v polích pro hesla");
        TEXT.put("Translation isn't available in number fields", "Překlad není k dispozici v číselných polích");
        TEXT.put("Translation is off in incognito mode", "Překlad je v anonymním režimu vypnutý");
        TEXT.put("Add %s to the keyboard's languages to type in it", "Přidejte %s mezi jazyky klávesnice, abyste v něm mohli psát");
        TEXT.put("Add a Latin-letter language to the keyboard to type %s", "Přidejte do klávesnice jazyk s latinkou, abyste mohli psát %s");
        TEXT.put("No internet connection for translation", "Pro překlad chybí připojení k internetu");
        TEXT.put("Today's free translation limit is used up", "Dnešní bezplatný limit překladů je vyčerpán");
        TEXT.put("Couldn't translate, try again", "Překlad se nezdařil, zkuste to znovu");
        TEXT.put("To translate, only the text you type in the translate field is sent to MyMemory (mymemory.translated.net). Nothing else you type is sent, and nothing at all while the field is closed.", "Pro překlad se do MyMemory (mymemory.translated.net) odesílá pouze text, který napíšete do pole pro překlad. Nic jiného, co píšete, se neodesílá, a když je pole zavřené, neodesílá se vůbec nic.");
        TEXT.put("Cancel", "Zrušit");
        TEXT.put("Agree", "Souhlasím");
        TEXT.put("Screenshot copied — paste it here", "Snímek obrazovky zkopírován — vložte ho sem");
        TEXT.put("Delete", "Smazat");
        TEXT.put("Screenshot", "Snímek obrazovky");
        TEXT.put("Incognito mode is on\nClipboard is hidden and nothing new is being saved", "Anonymní režim je zapnutý\nSchránka je skrytá a nic nového se neukládá");
        TEXT.put("Nothing copied yet", "Zatím nic zkopírováno");
        TEXT.put("Unpin", "Odepnout");
        TEXT.put("Pin", "Připnout");
        TEXT.put("Expand", "Rozbalit");
        TEXT.put("Collapse", "Sbalit");
        TEXT.put("Powered by KLIPY", "Využívá KLIPY");
        TEXT.put("Search KLIPY...", "Hledat v KLIPY...");
        TEXT.put("Search emoji...", "Hledat emoji...");
        TEXT.put("No emoji found", "Žádné emoji nenalezeno");
        TEXT.put("Undo", "Zpět");
        TEXT.put("No recent emojis yet", "Zatím žádné nedávné emoji");
        TEXT.put("  •  Long-press any emoji to delete it", "  •  Emoji smažete dlouhým stisknutím");
        TEXT.put("  •  Long-press any GIF to delete it", "  •  GIF smažete dlouhým stisknutím");
        TEXT.put("Loading...", "Načítání...");
        TEXT.put("Couldn't load: ", "Nelze načíst: ");
        TEXT.put("No results", "Žádné výsledky");
        TEXT.put("Recently used", "Nedávno použité");
        TEXT.put("Search results", "Výsledky hledání");
        TEXT.put("Trending now", "Právě populární");
        TEXT.put("This app doesn't allow sending GIFs here", "Tato aplikace sem nedovoluje posílat GIFy");
        TEXT.put("This app doesn't allow sending screenshots here", "Tato aplikace sem nedovoluje posílat snímky obrazovky");
        TEXT.put("Couldn't load GIF", "GIF nelze načíst");
        TEXT.put("Couldn't load the sticker", "Nálepku nelze načíst");
        TEXT.put("Microphone permission is needed", "Je potřeba oprávnění k mikrofonu");
        TEXT.put("No internet connection for voice typing", "Pro hlasové zadávání chybí připojení k internetu");
        TEXT.put("Voice typing failed", "Hlasové zadávání selhalo");
        TEXT.put("Voice typing isn't available on this device", "Hlasové zadávání není na tomto zařízení dostupné");
        TEXT.put("GIF copied — paste it here", "GIF zkopírován — vložte ho sem");
        TEXT.put("Text editing", "Úprava textu");
        TEXT.put("Shortcuts", "Zkratky");
        TEXT.put("Incognito mode", "Anonymní režim");
        TEXT.put("Share", "Sdílet");
        TEXT.put("Stickers", "Nálepky");
        TEXT.put("My stickers", "Moje nálepky");
        TEXT.put("  •  Long-press your sticker to delete it", "  •  Nálepku smažete dlouhým stisknutím");
        TEXT.put("New sticker", "Nová nálepka");
        TEXT.put("Type your sticker's words...", "Napište slova nálepky...");
        TEXT.put("Tap the sticker to change its color", "Klepnutím na nálepku změníte barvu");
        TEXT.put("My sticker", "Moje nálepka");
        TEXT.put("  •  Long-press any sticker to delete it", "  •  Nálepku smažete dlouhým stisknutím");
        TEXT.put("All stickers", "Všechny nálepky");
        TEXT.put("This app doesn't allow sending stickers here", "Tato aplikace zde nepovoluje posílat nálepky");
        TEXT.put("Preferences", "Předvolby");
        TEXT.put("Settings", "Nastavení");
        TEXT.put("Emoji", "Emoji");
        TEXT.put("Clipboard", "Schránka");
        TEXT.put("Classic", "Klasika");
        TEXT.put("Smiling", "Úsměvy");
        TEXT.put("Love", "Láska");
        TEXT.put("Hugging", "Objetí");
        TEXT.put("Flexing", "Síla");
        TEXT.put("Animals", "Zvířata");
        TEXT.put("Sad", "Smutek");
        TEXT.put("Angry", "Vztek");
        TEXT.put("Surprised", "Překvapení");
        TEXT.put("Shrug", "Pokrčení");
        TEXT.put("One-handed", "Jedna ruka");
        TEXT.put("Resize", "Změnit velikost");
        TEXT.put("Themes", "Motivy");
        TEXT.put("Languages", "Jazyky");
        TEXT.put("Tap + or − to pick the bar's tools", "Klepnutím na + nebo − vyberte nástroje lišty");
        TEXT.put("The bar is full; remove a tool first", "Lišta je plná; nejdřív odeberte nástroj");
        TEXT.put("Select", "Vybrat");
        TEXT.put("Select all", "Vybrat vše");
        TEXT.put("Copy", "Kopírovat");
        TEXT.put("Paste", "Vložit");
    }

    /** Czech for the given English drawer text, or the English text itself if not translated yet. */
    static String get(String english) {
        String cs = TEXT.get(english);
        return cs != null ? cs : english;
    }

    static final String[] EMOJI_CATEGORIES = {
        "Nedávno použité",
        "Smajlíci a emoce",
        "Lidé a tělo",
        "Příroda a události",
        "Zvířata",
        "Jídlo a pití",
        "Cestování a místa",
        "Symboly a vlajky"
    };
}
