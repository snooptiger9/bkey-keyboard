package com.bbgboard.keyboard;

/**
 * The last 90 characters before the cursor, kept between keystrokes so typing does not wait on
 * the app to send them again. After a plain commit at the cursor the committed text is added to
 * what is known; the app's next cursor report confirms it (the cursor is where it should be) or
 * the text is dropped and read again. Plain Java, so it is tested on its own.
 */
final class TypingTextCache {
    static final int SIZE = 90;
    static final long MAX_AGE_MS = 1500L;

    private String text = null;
    private long time = 0L;
    private int selStart = -1, selEnd = -1, candidatesStart = -1;
    /** Where the cursor should land after each of our commits the app has not reported yet,
     *  oldest first (fast typing sends several before the first report comes back). */
    private final java.util.ArrayDeque<Integer> pending = new java.util.ArrayDeque<>();

    /** The known text, or null when it must be read from the app. */
    String get(long now) {
        return text != null && now - time < MAX_AGE_MS ? text : null;
    }

    /** Text just read from the app. */
    void put(String s, long now) {
        text = s;
        time = now;
    }

    void invalidate() {
        text = null;
        pending.clear();
    }

    /** A new text field: nothing is known; the cursor is where the app says. */
    void newField(int initialSelStart, int initialSelEnd) {
        invalidate();
        selStart = initialSelStart;
        selEnd = initialSelEnd;
        candidatesStart = -1;
    }

    /**
     * Text committed at the cursor. Kept only when nothing is selected or composing and the
     * known text is fresh; anything else drops it.
     */
    void onCommit(CharSequence committed, int newCursorPosition, boolean composing, long now) {
        int base = pending.isEmpty() ? selEnd : pending.peekLast();
        if (text == null || committed == null || newCursorPosition != 1 || composing || candidatesStart >= 0
                || base < 0 || selStart != selEnd || now - time >= MAX_AGE_MS) {
            invalidate();
            return;
        }
        String all = text + committed.toString().replace('￼', ' ');
        text = all.length() > SIZE ? all.substring(all.length() - SIZE) : all;
        time = now;
        if (pending.size() >= 64) { invalidate(); return; }
        pending.addLast(base + committed.length());
    }

    /**
     * The app's cursor report. One of our own commits landing where expected (also a late report
     * of an earlier one) keeps the text and returns true; anything else drops it.
     */
    boolean onSelection(int newSelStart, int newSelEnd, int newCandidatesStart) {
        boolean ours = newSelStart == newSelEnd && newCandidatesStart < 0 && text != null
                && pending.contains(newSelStart);
        selStart = newSelStart;
        selEnd = newSelEnd;
        candidatesStart = newCandidatesStart;
        if (ours) {
            while (!pending.isEmpty()) {
                if (pending.pollFirst() == newSelStart) break;
            }
        } else {
            invalidate();
        }
        return ours;
    }
}
