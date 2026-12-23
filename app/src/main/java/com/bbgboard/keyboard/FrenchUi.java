package com.bbgboard.keyboard;

import java.util.HashMap;
import java.util.Map;

/**
 * French text for the keyboard's own drawers (clipboard, emoji, GIF), keyed by the English
 * string the drawer code already carries. Anything missing falls back to the English text.
 */
final class FrenchUi {
    private FrenchUi() {}

    private static final Map<String, String> TEXT = new HashMap<>();
    static {
        TEXT.put("From", "De");
        TEXT.put("To", "Vers");
        TEXT.put("Translate", "Traduire");
        TEXT.put("Type to translate...", "Écrivez pour traduire...");
        TEXT.put("Translation isn't available in password fields", "La traduction n’est pas disponible dans les champs de mot de passe");
        TEXT.put("Translation isn't available in number fields", "La traduction n’est pas disponible dans les champs numériques");
        TEXT.put("Translation is off in incognito mode", "La traduction est désactivée en mode navigation privée");
        TEXT.put("Add %s to the keyboard's languages to type in it", "Ajoutez %s aux langues du clavier pour écrire dans cette langue");
        TEXT.put("Add a Latin-letter language to the keyboard to type %s", "Ajoutez une langue à lettres latines au clavier pour écrire en %s");
        TEXT.put("No internet connection for translation", "Pas de connexion Internet pour traduire");
        TEXT.put("Today's free translation limit is used up", "La limite gratuite de traductions du jour est atteinte");
        TEXT.put("Couldn't translate, try again", "Impossible de traduire, réessayez");
        TEXT.put("To translate, only the text you type in the translate field is sent to MyMemory (mymemory.translated.net). Nothing else you type is sent, and nothing at all while the field is closed.", "Pour traduire, seul le texte que vous écrivez dans le champ de traduction est envoyé à MyMemory (mymemory.translated.net). Rien d’autre de ce que vous écrivez n’est envoyé, et rien du tout tant que le champ est fermé.");
        TEXT.put("Cancel", "Annuler");
        TEXT.put("Agree", "Accepter");
        TEXT.put("Screenshot copied — paste it here", "Capture d’écran copiée — collez-la ici");
        TEXT.put("Delete", "Supprimer");
        TEXT.put("Screenshot", "Capture d’écran");
        TEXT.put("Incognito mode is on\nClipboard is hidden and nothing new is being saved",
                "Le mode navigation privée est activé\nLe presse-papiers est masqué et rien de nouveau n’est enregistré");
        TEXT.put("Nothing copied yet", "Rien n’a encore été copié");
        TEXT.put("Unpin", "Détacher");
        TEXT.put("Pin", "Épingler");
        TEXT.put("Expand", "Développer");
        TEXT.put("Collapse", "Réduire");
        TEXT.put("Powered by KLIPY", "Propulsé par KLIPY");
        TEXT.put("Search KLIPY...", "Rechercher sur KLIPY...");
        TEXT.put("Search emoji...", "Rechercher un emoji...");
        TEXT.put("No emoji found", "Aucun emoji trouvé");
        TEXT.put("Undo", "Annuler");
        TEXT.put("No recent emojis yet", "Aucun emoji récent pour l’instant");
        TEXT.put("  •  Long-press any emoji to delete it", "  •  Appuyez longuement sur un emoji pour le supprimer");
        TEXT.put("  •  Long-press any GIF to delete it", "  •  Appuyez longuement sur un GIF pour le supprimer");
        TEXT.put("Loading...", "Chargement...");
        TEXT.put("Couldn't load: ", "Chargement impossible : ");
        TEXT.put("No results", "Aucun résultat");
        TEXT.put("Recently used", "Récemment utilisés");
        TEXT.put("Search results", "Résultats de recherche");
        TEXT.put("Trending now", "Tendances du moment");
        TEXT.put("This app doesn't allow sending GIFs here", "Cette application ne permet pas d’envoyer des GIF ici");
        TEXT.put("This app doesn't allow sending screenshots here", "Cette application ne permet pas d’envoyer des captures d’écran ici");
        TEXT.put("Couldn't load GIF", "Impossible de charger le GIF");
        TEXT.put("Couldn't load the sticker", "Impossible de charger le sticker");
        TEXT.put("Microphone permission is needed", "L'autorisation du micro est nécessaire");
        TEXT.put("No internet connection for voice typing", "Pas de connexion Internet pour la saisie vocale");
        TEXT.put("Voice typing failed", "La saisie vocale a échoué");
        TEXT.put("Voice typing isn't available on this device", "La saisie vocale n'est pas disponible sur cet appareil");
        TEXT.put("GIF copied — paste it here", "GIF copié — collez-le ici");
        TEXT.put("Text editing", "Modification du texte");
        TEXT.put("Shortcuts", "Raccourcis");
        TEXT.put("Incognito mode", "Mode privé");
        TEXT.put("Share", "Partager");
        TEXT.put("Stickers", "Autocollants");
        TEXT.put("My stickers", "Mes autocollants");
        TEXT.put("  •  Long-press your sticker to delete it", "  •  Appuyez longuement sur votre autocollant pour le supprimer");
        TEXT.put("New sticker", "Nouvel autocollant");
        TEXT.put("Type your sticker's words...", "Tapez les mots de l'autocollant...");
        TEXT.put("Tap the sticker to change its color", "Touchez l'autocollant pour changer sa couleur");
        TEXT.put("My sticker", "Mon autocollant");
        TEXT.put("  •  Long-press any sticker to delete it", "  •  Appuyez longuement sur un autocollant pour le supprimer");
        TEXT.put("All stickers", "Tous les autocollants");
        TEXT.put("This app doesn't allow sending stickers here", "Cette application ne permet pas d'envoyer des autocollants ici");
        TEXT.put("Preferences", "Préférences");
        TEXT.put("Settings", "Paramètres");
        TEXT.put("Emoji", "Emoji");
        TEXT.put("Clipboard", "Presse-papiers");
        TEXT.put("Classic", "Classiques");
        TEXT.put("Smiling", "Sourires");
        TEXT.put("Love", "Amour");
        TEXT.put("Hugging", "Câlins");
        TEXT.put("Flexing", "Muscles");
        TEXT.put("Animals", "Animaux");
        TEXT.put("Sad", "Tristesse");
        TEXT.put("Angry", "Colère");
        TEXT.put("Surprised", "Surprise");
        TEXT.put("Shrug", "Bof");
        TEXT.put("One-handed", "Une main");
        TEXT.put("Resize", "Redimensionner");
        TEXT.put("Themes", "Thèmes");
        TEXT.put("Languages", "Langues");
        TEXT.put("Tap + or − to pick the bar's tools", "Touchez + ou − pour choisir les outils de la barre");
        TEXT.put("The bar is full; remove a tool first", "La barre est pleine ; retirez d'abord un outil");
        TEXT.put("Select", "Sélectionner");
        TEXT.put("Select all", "Tout sélectionner");
        TEXT.put("Copy", "Copier");
        TEXT.put("Paste", "Coller");
    }

    /** French for the given English drawer text, or the English text itself if not translated yet. */
    static String get(String english) {
        String fr = TEXT.get(english);
        return fr != null ? fr : english;
    }

    static final String[] EMOJI_CATEGORIES = {
        "Récemment utilisés",
        "Visages et émotions",
        "Personnes et corps",
        "Nature et événements",
        "Animaux",
        "Nourriture et boissons",
        "Voyages et lieux",
        "Symboles et drapeaux"
    };
}
