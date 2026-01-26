package view.screen;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import java.awt.event.ActionListener;
import model.general.Theme;

import java.awt.Cursor;

public class SettingsScreen extends JPanel
{
    private JPanel line1JPanel;
    private JPanel line2JPanel;
    private JPanel line3JPanel;
    private JPanel line4JPanel;
    private JLabel titleJLabel;
    private JButton themeJButton;
    private JButton languageJButton;
    private JButton backJButton;
    public SettingsScreen(Theme theme)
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
        themeJButton = new JButton();
        languageJButton = new JButton();
        backJButton = new JButton();

        this.setLayout(new javax.swing.BoxLayout(this, javax.swing.BoxLayout.Y_AXIS));

        themeJButton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        languageJButton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        backJButton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        line1JPanel.add(titleJLabel);
        line2JPanel.add(themeJButton);
        line3JPanel.add(languageJButton);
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
        
        titleJLabel.setText(" Settings ");
        titleJLabel.setFont(theme.getTitleFont());
        titleJLabel.setForeground(theme.getTertiaryColor());

        themeJButton.setText("Theme");
        themeJButton.setFont(theme.getTextFont());
        themeJButton.setBackground(theme.getSecondaryColor());
        themeJButton.setForeground(theme.getTertiaryColor());
        themeJButton.setFocusPainted(false);

        languageJButton.setText("Language");
        languageJButton.setFont(theme.getTextFont());
        languageJButton.setBackground(theme.getSecondaryColor());
        languageJButton.setForeground(theme.getTertiaryColor());
        languageJButton.setFocusPainted(false);

        backJButton.setText("Back");
        backJButton.setFont(theme.getTextFont());
        backJButton.setBackground(theme.getSecondaryColor());
        backJButton.setForeground(theme.getTertiaryColor());
        backJButton.setFocusPainted(false);

        this.setBorder(
        BorderFactory.createLineBorder(theme.getSecondaryColor(), 4, true));
    }
    public void setThemeChangeListener(ActionListener listener)
    {
        themeJButton.addActionListener(listener);
    }
    public void setLanguageChangeListener(ActionListener listener)
    {
        languageJButton.addActionListener(listener);
    }
    public void setBackListener(ActionListener listener)
    {
        backJButton.addActionListener(listener);
    }
}
