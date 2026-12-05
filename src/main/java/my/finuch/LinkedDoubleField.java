package my.finuch;

import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.text.AbstractDocument;

public class LinkedDoubleField extends JPanel {
    private final JPanel CONTAINER;
    private LinkedDoubleField next;
    private final JTextField TEXT_FIELD;
    private final JTextField NUM_FIELD;
    private final Runnable ON_UPDATE;

    public LinkedDoubleField(JPanel CONTAINER, Runnable ON_UPDATE) {
        this.CONTAINER = CONTAINER;
        this.ON_UPDATE = ON_UPDATE;

        setLayout(new BoxLayout(this, BoxLayout.X_AXIS));
        setBackground(Color.WHITE);
        setAlignmentX(Component.LEFT_ALIGNMENT);
        setPreferredSize(new Dimension(200, 26));
        setMaximumSize(new Dimension(200, 26));

        TEXT_FIELD = new JTextField();
        TEXT_FIELD.setPreferredSize(new Dimension(99, 26));
        TEXT_FIELD.setMaximumSize(new Dimension(99, 26));
        TEXT_FIELD.setBorder(UIManager.getBorder("TextField.border"));

        NUM_FIELD = new JTextField();
        NUM_FIELD.setPreferredSize(new Dimension(99, 26));
        NUM_FIELD.setMaximumSize(new Dimension(99, 26));
        NUM_FIELD.setBorder(UIManager.getBorder("TextField.border"));
        ((AbstractDocument) NUM_FIELD.getDocument()).setDocumentFilter(new NumberDocumentFilter());

        add(TEXT_FIELD);
        add(Box.createHorizontalStrut(2));
        add(NUM_FIELD);

        DocumentListener listener = new DocumentListener() {
            @Override public void insertUpdate(DocumentEvent e)  { handleChange(); }
            @Override public void removeUpdate(DocumentEvent e)  { handleChange(); }
            @Override public void changedUpdate(DocumentEvent e) { handleChange(); }
        };
        TEXT_FIELD.getDocument().addDocumentListener(listener);
        NUM_FIELD.getDocument().addDocumentListener(listener);
    }

    public JTextField getTextField() {return TEXT_FIELD;}
    public JTextField getNumberField() {return NUM_FIELD;}

    private void handleChange() {
        SwingUtilities.invokeLater(() -> {
            boolean isBothEmpty = TEXT_FIELD.getText().isEmpty() && NUM_FIELD.getText().isEmpty();

            if (isBothEmpty) {
                dropNext();
            } else if (next == null) {
                next = new LinkedDoubleField(CONTAINER, ON_UPDATE);
                CONTAINER.add(next);
                CONTAINER.revalidate();
                CONTAINER.repaint();
                SwingUtilities.invokeLater(() -> next.scrollRectToVisible(next.getBounds()));
            }
            if (ON_UPDATE != null) ON_UPDATE.run();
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
