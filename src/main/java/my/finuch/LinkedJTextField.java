package my.finuch;

import java.awt.Component;
import java.awt.Dimension;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.text.AbstractDocument;

public class LinkedJTextField  extends JTextField{
    private final JPanel CONTAINER;
    private LinkedJTextField next;

    public LinkedJTextField(JPanel CONTAINER) {
        this.CONTAINER = CONTAINER;

        setPreferredSize(new Dimension(200, 26));
        setMinimumSize(new Dimension(200, 26));
        setMaximumSize(new Dimension(200, 26));
        setAlignmentX(Component.LEFT_ALIGNMENT);
        setBorder(UIManager.getBorder("TextField.border"));

        ((AbstractDocument) getDocument()).setDocumentFilter(new NumberDocumentFilter());

        getDocument().addDocumentListener(new DocumentListener() {
            @Override public void insertUpdate(DocumentEvent e)  { handleChange(); }
            @Override public void removeUpdate(DocumentEvent e)  { handleChange(); }
            @Override public void changedUpdate(DocumentEvent e) { handleChange(); }
        });
    }

    private void handleChange() {
        SwingUtilities.invokeLater(() -> {
            if (getText().isEmpty()) {
                dropNext();
            } else if (next == null) {
                next = new LinkedJTextField(CONTAINER);
                CONTAINER.add(next);
                CONTAINER.revalidate();
                CONTAINER.repaint();
                SwingUtilities.invokeLater(() -> next.scrollRectToVisible(next.getBounds()));
            }
        });
    }

    private void dropNext() {
        if (next != null) {
            next.dropNext();
            CONTAINER.remove(next);
            next = null;
            CONTAINER.revalidate();
            CONTAINER.repaint();
        }
    }
}
