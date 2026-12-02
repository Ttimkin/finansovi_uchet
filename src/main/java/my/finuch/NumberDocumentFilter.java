package my.finuch;

import javax.swing.text.AttributeSet;
import javax.swing.text.BadLocationException;
import javax.swing.text.DocumentFilter;

public class NumberDocumentFilter extends DocumentFilter {
    @Override
    public void insertString(FilterBypass fb, int offset, String text, AttributeSet attrs) throws BadLocationException {
        replace(fb, offset, 0, text, attrs);
    }

    @Override
    public void replace(FilterBypass fb, int offset, int length, String text, AttributeSet attrs) throws BadLocationException {
        if (text == null) return;

        String cleaned = text.replace(',', '.');

        StringBuilder sb = new StringBuilder(cleaned.length());
        for (int i = 0; i < cleaned.length(); i++) {
            char c = cleaned.charAt(i);
            if (Character.isDigit(c) || c == '.') sb.append(c);
        }
        if (sb.length() == 0) return;

        String current = fb.getDocument().getText(0, fb.getDocument().getLength());
        String result = current.substring(0, offset)
                      + sb
                      + current.substring(offset + length);
        long dots = result.chars().filter(c -> c == '.').count();
        if (dots > 1) return;

        if (sb.toString().startsWith(".") && offset == 0) return;

        super.replace(fb, offset, length, sb.toString(), attrs);
    }
}