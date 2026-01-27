package view.screen;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import java.awt.event.ActionListener;
import model.general.Theme;

import java.awt.Cursor;

public class SelectFormatScreen extends JPanel
{
    private JPanel line1JPanel;
    private JPanel line2JPanel;
    private JPanel line3JPanel;
    private JPanel line4JPanel;
    private JLabel titleJLabel;
    private JButton singlesJButton;
    private JButton doublesJButton;
    private JButton backJButton;
    public SelectFormatScreen(Theme theme)
    {
        initializeComponents();
        apllyTheme(theme);
    }
    private void initializeComponents()
    {
        line1JPanel = new JPanel();
        line2JPanel = new JPanel();
        line3JPanel = new JPanel();
        line4JPanel = new JPanel();
        titleJLabel = new JLabel();
        singlesJButton = new JButton();
        doublesJButton = new JButton();
        backJButton = new JButton();

        this.setLayout(new javax.swing.BoxLayout(this, javax.swing.BoxLayout.Y_AXIS));

        singlesJButton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        doublesJButton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        backJButton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        line1JPanel.add(titleJLabel);
        line2JPanel.add(singlesJButton);
        line3JPanel.add(doublesJButton);
        line4JPanel.add(backJButton);

        this.add(line1JPanel);
        this.add(line2JPanel);
        this.add(line3JPanel);
        this.add(line4JPanel);
    }
    private void apllyTheme(Theme theme)
    {
        line1JPanel.setBackground(theme.getPrimaryColor());
        line2JPanel.setBackground(theme.getPrimaryColor());
        line3JPanel.setBackground(theme.getPrimaryColor());
        line4JPanel.setBackground(theme.getPrimaryColor());
        
        titleJLabel.setText(" Select Match Format ");
        titleJLabel.setFont(theme.getTitleFont());
        titleJLabel.setForeground(theme.getTertiaryColor());

        singlesJButton.setText("Singles");
        singlesJButton.setFont(theme.getTextFont());
        singlesJButton.setBackground(theme.getTertiaryColor());
        singlesJButton.setForeground(theme.getSecondaryColor());
        singlesJButton.setFocusPainted(false);

        doublesJButton.setText("Doubles");
        doublesJButton.setFont(theme.getTextFont());
        doublesJButton.setBackground(theme.getTertiaryColor());
        doublesJButton.setForeground(theme.getSecondaryColor());
        doublesJButton.setFocusPainted(false);

        backJButton.setText("Back");
        backJButton.setFont(theme.getTextFont());
        backJButton.setBackground(theme.getSecondaryColor());
        backJButton.setForeground(theme.getTertiaryColor());
        backJButton.setFocusPainted(false);

        this.setBorder(
        BorderFactory.createLineBorder(theme.getSecondaryColor(), 4, true));
    }
    public void setSinglesListener(ActionListener listener)
    {
        singlesJButton.addActionListener(listener);
    }
    public void setDoublesListener(ActionListener listener)
    {
        doublesJButton.addActionListener(listener);
    }
    public void setBackListener(ActionListener listener)
    {
        backJButton.addActionListener(listener);
    }
}
