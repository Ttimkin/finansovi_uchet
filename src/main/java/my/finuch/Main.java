package my.finuch;

import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import javax.swing.text.AbstractDocument;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;

public class Main {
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

            JScrollPane scrollPane = new JScrollPane(leftPanel);
            scrollPane.setBorder(BorderFactory.createMatteBorder(0, 0, 0, 1, Color.GRAY));
            scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
            scrollPane.getVerticalScrollBar().setUnitIncrement(16);

            JPanel rightPanel = new JPanel();
            rightPanel.setLayout(new BoxLayout(rightPanel, BoxLayout.Y_AXIS));
            rightPanel.setBackground(Color.WHITE);
    
            frame.add(scrollPane);
            frame.add(rightPanel);
            

            // LEFT PANEL
            leftPanel.add(new JLabel("Заработок:"));
            JTextField zarabotok = new JTextField();
            zarabotok.setPreferredSize(new Dimension(200, 26));
            zarabotok.setMaximumSize(new Dimension(200, 26));
            zarabotok.setAlignmentX(Component.LEFT_ALIGNMENT);
            leftPanel.add(zarabotok);
            makeNumeric(zarabotok);
    
            leftPanel.add(new JLabel("Личный долг:"));
            JTextField dolg = new JTextField();
            dolg.setPreferredSize(new Dimension(200, 26));
            dolg.setMaximumSize(new Dimension(200, 26));
            dolg.setAlignmentX(Component.LEFT_ALIGNMENT);
            leftPanel.add(dolg);
            makeNumeric(dolg);

            JPanel dopOtchislenia = new JPanel();
            dopOtchislenia.setLayout(new BoxLayout(dopOtchislenia, BoxLayout.Y_AXIS));
            dopOtchislenia.setBackground(Color.WHITE);
            dopOtchislenia.setAlignmentX(Component.LEFT_ALIGNMENT);
            leftPanel.add(dopOtchislenia);
            dopOtchislenia.add(new JLabel("Доп. отчисления:"));
            dopOtchislenia.add(new LinkedDoubleField(dopOtchislenia));
    
            JPanel checks = new JPanel();
            checks.setLayout(new BoxLayout(checks, BoxLayout.Y_AXIS));
            checks.setBackground(Color.WHITE);
            checks.setAlignmentX(Component.LEFT_ALIGNMENT);
            leftPanel.add(checks);
            checks.add(new JLabel("Чеки:"));
            checks.add(new LinkedJTextField(checks));
    
            JPanel dopRashodi = new JPanel();
            dopRashodi.setLayout(new BoxLayout(dopRashodi, BoxLayout.Y_AXIS));
            dopRashodi.setBackground(Color.WHITE);
            dopRashodi.setAlignmentX(Component.LEFT_ALIGNMENT);
            leftPanel.add(dopRashodi);
            dopRashodi.add(new JLabel("Доп. расходы:"));
            dopRashodi.add(new LinkedDoubleField(dopRashodi));
    

            // RIGHT PANEL
            // JTextField itogi = new JTextField();
            // itogi.setPreferredSize(new Dimension(200, Integer.MAX_VALUE));
            // itogi.setMaximumSize(new Dimension(200, Integer.MAX_VALUE));
            // itogi.setAlignmentX(Component.LEFT_ALIGNMENT);
            // itogi.setEditable(false);
            // rightPanel.add(itogi);

            frame.setVisible(true);
        });
    }

    private static void makeNumeric(JTextField field) {
        ((AbstractDocument) field.getDocument()).setDocumentFilter(new NumberDocumentFilter());
    }
}