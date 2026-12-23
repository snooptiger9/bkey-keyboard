package com.bbgboard.keyboard;

import java.util.HashMap;
import java.util.Map;

/**
 * Russian text for the keyboard's own drawers (clipboard, emoji, GIF), keyed by the English
 * string the drawer code already carries. Anything missing falls back to the English text.
 */
final class RussianUi {
    private RussianUi() {}

    private static final Map<String, String> TEXT = new HashMap<>();
    static {
        TEXT.put("From", "С");
        TEXT.put("To", "На");
        TEXT.put("Translate", "Перевести");
        TEXT.put("Type to translate...", "Введите текст для перевода...");
        TEXT.put("Translation isn't available in password fields", "Перевод недоступен в полях для паролей");
        TEXT.put("Translation isn't available in number fields", "Перевод недоступен в числовых полях");
        TEXT.put("Translation is off in incognito mode", "Перевод отключён в режиме инкогнито");
        TEXT.put("Add %s to the keyboard's languages to type in it", "Добавьте %s в языки клавиатуры, чтобы печатать на этом языке");
        TEXT.put("Add a Latin-letter language to the keyboard to type %s", "Добавьте на клавиатуру язык с латинскими буквами, чтобы печатать на языке «%s»");
        TEXT.put("No internet connection for translation", "Нет подключения к интернету для перевода");
        TEXT.put("Today's free translation limit is used up", "Бесплатный лимит переводов на сегодня исчерпан");
        TEXT.put("Couldn't translate, try again", "Не удалось перевести, попробуйте ещё раз");
        TEXT.put("To translate, only the text you type in the translate field is sent to MyMemory (mymemory.translated.net). Nothing else you type is sent, and nothing at all while the field is closed.", "Для перевода в MyMemory (mymemory.translated.net) отправляется только текст, который вы вводите в поле перевода. Ничего другого из того, что вы печатаете, не отправляется, а пока поле закрыто, не отправляется ничего.");
        TEXT.put("Cancel", "Отмена");
        TEXT.put("Agree", "Принять");
        TEXT.put("Screenshot copied — paste it here", "Скриншот скопирован — вставьте его сюда");
        TEXT.put("Delete", "Удалить");
        TEXT.put("Screenshot", "Скриншот");
        TEXT.put("Incognito mode is on\nClipboard is hidden and nothing new is being saved", "Режим инкогнито включён\nБуфер обмена скрыт, и ничего нового не сохраняется");
        TEXT.put("Nothing copied yet", "Пока ничего не скопировано");
        TEXT.put("Unpin", "Открепить");
        TEXT.put("Pin", "Закрепить");
        TEXT.put("Expand", "Развернуть");
        TEXT.put("Collapse", "Свернуть");
        TEXT.put("Powered by KLIPY", "Работает на KLIPY");
        TEXT.put("Search KLIPY...", "Поиск в KLIPY...");
        TEXT.put("Search emoji...", "Поиск эмодзи...");
        TEXT.put("No emoji found", "Эмодзи не найдены");
        TEXT.put("Undo", "Отменить");
        TEXT.put("No recent emojis yet", "Пока нет недавних эмодзи");
        TEXT.put("  •  Long-press any emoji to delete it", "  •  Нажмите и удерживайте эмодзи, чтобы удалить его");
        TEXT.put("  •  Long-press any GIF to delete it", "  •  Нажмите и удерживайте GIF, чтобы удалить его");
        TEXT.put("Loading...", "Загрузка...");
        TEXT.put("Couldn't load: ", "Не удалось загрузить: ");
        TEXT.put("No results", "Ничего не найдено");
        TEXT.put("Recently used", "Недавние");
        TEXT.put("Search results", "Результаты поиска");
        TEXT.put("Trending now", "Сейчас в тренде");
        TEXT.put("This app doesn't allow sending GIFs here", "Это приложение не позволяет отправлять сюда GIF");
        TEXT.put("This app doesn't allow sending screenshots here", "Это приложение не позволяет отправлять сюда скриншоты");
        TEXT.put("Couldn't load GIF", "Не удалось загрузить GIF");
        TEXT.put("Couldn't load the sticker", "Не удалось загрузить стикер");
        TEXT.put("Microphone permission is needed", "Нужно разрешение на микрофон");
        TEXT.put("No internet connection for voice typing", "Нет подключения к интернету для голосового ввода");
        TEXT.put("Voice typing failed", "Не удалось выполнить голосовой ввод");
        TEXT.put("Voice typing isn't available on this device", "Голосовой ввод недоступен на этом устройстве");
        TEXT.put("GIF copied — paste it here", "GIF скопирован — вставьте его сюда");
        TEXT.put("Text editing", "Редактирование текста");
        TEXT.put("Shortcuts", "Сокращения");
        TEXT.put("Incognito mode", "Режим инкогнито");
        TEXT.put("Share", "Поделиться");
        TEXT.put("Stickers", "Стикеры");
        TEXT.put("My stickers", "Мои стикеры");
        TEXT.put("  •  Long-press your sticker to delete it", "  •  Нажмите и удерживайте свой стикер, чтобы удалить его");
        TEXT.put("New sticker", "Новый стикер");
        TEXT.put("Type your sticker's words...", "Введите слова для стикера...");
        TEXT.put("Tap the sticker to change its color", "Нажмите на стикер, чтобы сменить цвет");
        TEXT.put("My sticker", "Мой стикер");
        TEXT.put("  •  Long-press any sticker to delete it", "  •  Нажмите и удерживайте стикер, чтобы удалить его");
        TEXT.put("All stickers", "Все стикеры");
        TEXT.put("This app doesn't allow sending stickers here", "Это приложение не позволяет отправлять стикеры здесь");
        TEXT.put("Preferences", "Предпочтения");
        TEXT.put("Settings", "Настройки");
        TEXT.put("Emoji", "Эмодзи");
        TEXT.put("Clipboard", "Буфер обмена");
        TEXT.put("Classic", "Классика");
        TEXT.put("Smiling", "Улыбки");
        TEXT.put("Love", "Любовь");
        TEXT.put("Hugging", "Объятия");
        TEXT.put("Flexing", "Сила");
        TEXT.put("Animals", "Животные");
        TEXT.put("Sad", "Грусть");
        TEXT.put("Angry", "Злость");
        TEXT.put("Surprised", "Удивление");
        TEXT.put("Shrug", "Пожимание плечами");
        TEXT.put("One-handed", "Одной рукой");
        TEXT.put("Resize", "Изменить размер");
        TEXT.put("Themes", "Темы");
        TEXT.put("Languages", "Языки");
        TEXT.put("Tap + or − to pick the bar's tools", "Нажмите + или −, чтобы выбрать инструменты панели");
        TEXT.put("The bar is full; remove a tool first", "Панель заполнена; сначала уберите инструмент");
        TEXT.put("Select", "Выделить");
        TEXT.put("Select all", "Выделить всё");
        TEXT.put("Copy", "Копировать");
        TEXT.put("Paste", "Вставить");
    }

    /** Russian for the given English drawer text, or the English text itself if not translated yet. */
    static String get(String english) {
        String ru = TEXT.get(english);
        return ru != null ? ru : english;
    }

    static final String[] EMOJI_CATEGORIES = {
        "Недавние",
        "Смайлики и эмоции",
        "Люди и тело",
        "Природа и праздники",
        "Животные",
        "Еда и напитки",
        "Путешествия и места",
        "Символы и флаги"
    };
}
