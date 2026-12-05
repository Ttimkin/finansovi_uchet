package my.finuch;

import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.text.AbstractDocument;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;

public class Main {
    private static JTextField zarabotok, dolg;
    private static JPanel dopOtchislenia, checks, dopRashodi;
    private static JTextArea itogi;

    public static void main(String[] args) {
        System.setProperty("awt.useSystemAAFontSettings", "lcd");
        System.setProperty("swing.aatext", "true");

        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {}

        Font uiFont = new Font("Segoe UI", Font.PLAIN, 14);
        Font boldFont = uiFont.deriveFont(Font.BOLD);
        UIManager.put("Label.font", boldFont);
        UIManager.put("TextField.font", uiFont);
        UIManager.put("Button.font", uiFont);
        UIManager.put("TextArea.font", uiFont);


        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Финансовый учёт за неделю");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(600, 800);
            frame.setLayout(new GridLayout(1, 2, 4, 4));
    
            JPanel leftPanel  = new JPanel();
            leftPanel.setLayout(new BoxLayout(leftPanel, BoxLayout.Y_AXIS));
            leftPanel.setBackground(Color.WHITE);
            leftPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 0, 1, Color.GRAY),
                BorderFactory.createEmptyBorder(5, 5, 5, 5)
            ));

            JScrollPane leftScroll = new JScrollPane(leftPanel);
            leftScroll.setBorder(BorderFactory.createMatteBorder(0, 0, 0, 1, Color.GRAY));
            leftScroll.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
            leftScroll.getVerticalScrollBar().setUnitIncrement(16);

            JPanel rightPanel = new JPanel();
            rightPanel.setLayout(new BoxLayout(rightPanel, BoxLayout.Y_AXIS));
            rightPanel.setBackground(Color.WHITE);
    
            frame.add(leftScroll);
            frame.add(rightPanel);
            

            // LEFT PANEL
            leftPanel.add(new JLabel("Заработок:"));
            zarabotok = new JTextField();
            zarabotok.setPreferredSize(new Dimension(200, 26));
            zarabotok.setMaximumSize(new Dimension(200, 26));
            zarabotok.setAlignmentX(Component.LEFT_ALIGNMENT);
            leftPanel.add(zarabotok);
            makeNumeric(zarabotok);
    
            leftPanel.add(new JLabel("Личный долг:"));
            dolg = new JTextField();
            dolg.setPreferredSize(new Dimension(200, 26));
            dolg.setMaximumSize(new Dimension(200, 26));
            dolg.setAlignmentX(Component.LEFT_ALIGNMENT);
            leftPanel.add(dolg);
            makeNumeric(dolg);

            dopOtchislenia = new JPanel();
            dopOtchislenia.setLayout(new BoxLayout(dopOtchislenia, BoxLayout.Y_AXIS));
            dopOtchislenia.setBackground(Color.WHITE);
            dopOtchislenia.setAlignmentX(Component.LEFT_ALIGNMENT);
            leftPanel.add(dopOtchislenia);
            dopOtchislenia.add(new JLabel("Доп. отчисления:"));
            dopOtchislenia.add(new LinkedDoubleField(dopOtchislenia, Main::updateRightPanel));
    
            checks = new JPanel();
            checks.setLayout(new BoxLayout(checks, BoxLayout.Y_AXIS));
            checks.setBackground(Color.WHITE);
            checks.setAlignmentX(Component.LEFT_ALIGNMENT);
            leftPanel.add(checks);
            checks.add(new JLabel("Чеки:"));
            checks.add(new LinkedJTextField(checks, Main::updateRightPanel));
    
            dopRashodi = new JPanel();
            dopRashodi.setLayout(new BoxLayout(dopRashodi, BoxLayout.Y_AXIS));
            dopRashodi.setBackground(Color.WHITE);
            dopRashodi.setAlignmentX(Component.LEFT_ALIGNMENT);
            leftPanel.add(dopRashodi);
            dopRashodi.add(new JLabel("Доп. расходы:"));
            dopRashodi.add(new LinkedDoubleField(dopRashodi, Main::updateRightPanel));
    

            // RIGHT PANEL
            itogi = new JTextArea();
            itogi.setEditable(false);
            itogi.setBackground(Color.WHITE);
            itogi.setLineWrap(true);
            itogi.setWrapStyleWord(true);
            // itogi.setBorder(null);
            itogi.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));

            JScrollPane rightScroll = new JScrollPane(itogi);
            rightScroll.setBorder(null);
            rightScroll.setAlignmentX(Component.LEFT_ALIGNMENT);
            rightScroll.setMaximumSize(new Dimension(Integer.MAX_VALUE, Integer.MAX_VALUE));
            rightScroll.getViewport().setBackground(Color.WHITE);
            rightScroll.getVerticalScrollBar().setUnitIncrement(16);
            rightPanel.add(rightScroll);

            DocumentListener mainListener = new DocumentListener() {
                @Override public void insertUpdate(DocumentEvent e)  { updateRightPanel(); }
                @Override public void removeUpdate(DocumentEvent e)  { updateRightPanel(); }
                @Override public void changedUpdate(DocumentEvent e) { updateRightPanel(); }
            };
            zarabotok.getDocument().addDocumentListener(mainListener);
            dolg.getDocument().addDocumentListener(mainListener);
            updateRightPanel();

            frame.setVisible(true);
        });
    }


    private static void makeNumeric(JTextField field) {
        ((AbstractDocument) field.getDocument()).setDocumentFilter(new NumberDocumentFilter());
    }

    private static float parse(String text) {
        if (text == null || text.trim().isEmpty()) return 0;
        try {
            return Float.parseFloat(text.trim());
        } catch (NumberFormatException e) {
            return 0;
        }
    }

    private static void updateRightPanel() {
        float zarabotok_Amount = parse(zarabotok.getText());

        float cheks_Amount = 0;
        for (Component c : checks.getComponents()) {
            if (c instanceof LinkedJTextField) {
                cheks_Amount += parse(((LinkedJTextField) c).getText());
            }
        }

        float DO_Amount = 0;
        StringBuilder DO_Names = new StringBuilder();
        for (Component c : dopOtchislenia.getComponents()) {
            if (c instanceof LinkedDoubleField) {
                LinkedDoubleField f = (LinkedDoubleField) c;
                float val = parse(f.getNumberField().getText());
                if (val > 0) {
                    DO_Amount += val;
                    String name = f.getTextField().getText();
                    // if (name.isEmpty()) name = "";
                    if (DO_Names.length() > 0) DO_Names.append(",");
                    DO_Names.append(name);
                }
            }
        }

        float DR_Amount = 0;
        StringBuilder DR_Names = new StringBuilder();
        for (Component c : dopRashodi.getComponents()) {
            if (c instanceof LinkedDoubleField) {
                LinkedDoubleField f = (LinkedDoubleField) c;
                float val = parse(f.getNumberField().getText());
                if (val > 0) {
                    DR_Amount += val;
                    String name = f.getTextField().getText();
                    // if (name.isEmpty()) name = "без названия";
                    if (DR_Names.length() > 0) DR_Names.append(",");
                    DR_Names.append(name);
                }
            }
        }

        float itog = zarabotok_Amount;
        StringBuilder sb = new StringBuilder();
        itog *= 0.96F;
        sb.append(String.format("-4%% (налог) = %.2f\n", itog));
        itog *= 0.3F;
        sb.append(String.format("30%% = %.2f\n", itog));
        if (DO_Amount > 0) {
            for (Component c : dopOtchislenia.getComponents()) {
                if (c instanceof LinkedDoubleField) {
                    LinkedDoubleField f = (LinkedDoubleField) c;
                    float f_Num = parse(f.getNumberField().getText());
                    if (f_Num != 0) {
                        itog += f_Num;
                        sb.append(String.format("+%.2f (%s) = %.2f\n",  f_Num, f.getTextField().getText(), itog));
                    }
                }
            }
        }
        if (cheks_Amount > 0) {
            itog -= cheks_Amount;
            sb.append(String.format("-%.2f (чеки) = %.2f\n", cheks_Amount, itog));
        }
        if (DR_Amount > 0) {
            for (Component c : dopRashodi.getComponents()) {
                if (c instanceof LinkedDoubleField) {
                    LinkedDoubleField f = (LinkedDoubleField) c;
                    float f_Num = parse(f.getNumberField().getText());
                    if (f_Num != 0) {
                        itog -= f_Num;
                        sb.append(String.format("-%.2f (%s) = %.2f\n",  f_Num, f.getTextField().getText(), itog));
                    }
                }
            }
        }
        sb.append(String.format("Итог: %.2f\n", itog));

        sb.append("\n---------------\n");
        sb.append(String.format("Сумма зачисления: %.2f (-500)", zarabotok_Amount - itog + DR_Amount - DO_Amount + parse(dolg.getText()) - cheks_Amount - 500));

        itogi.setText(sb.toString());
    }
}