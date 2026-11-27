package my.finuch;

import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.GridLayout;

public class Main {
    public static void main(String[] args) {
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
        JPanel rightPanel = new JPanel();
        rightPanel.setLayout(new BoxLayout(rightPanel, BoxLayout.Y_AXIS));
        rightPanel.setBackground(Color.WHITE);

        frame.add(leftPanel);
        frame.add(rightPanel);
        
        
        leftPanel.add(new JLabel("Заработок:"));
        JTextField zarabotok = new JTextField();
        zarabotok.setMaximumSize(new Dimension(300, 20));
        leftPanel.add(zarabotok);

        leftPanel.add(new JLabel("Личный долг:"));
        JTextField dolg = new JTextField();
        dolg.setMaximumSize(new Dimension(300, 20));
        leftPanel.add(dolg);

        JPanel checks = new JPanel();
        checks.setLayout(new BoxLayout(checks, BoxLayout.Y_AXIS));
        checks.setBackground(Color.WHITE);
        leftPanel.add(checks);
        
        checks.add(new JLabel("Чек 1:"));
        JTextField check1 = new JTextField();
        check1.setMaximumSize(new Dimension(300, 20));
        checks.add(check1);

        JPanel dopRashodi = new JPanel();
        dopRashodi.setLayout(new BoxLayout(dopRashodi, BoxLayout.Y_AXIS));
        dopRashodi.setBackground(Color.WHITE);
        leftPanel.add(dopRashodi);

        dopRashodi.add(new JLabel("Доп. расходы 1:"));
        JTextField dop1 = new JTextField();
        dop1.setMaximumSize(new Dimension(300, 20));
        dopRashodi.add(dop1);
        
        // check1.getDocument().addDocumentListener();

        frame.setVisible(true);
    }
}