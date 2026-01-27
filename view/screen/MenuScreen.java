package view.screen;

import java.awt.Cursor;
import javax.swing.*;
import java.awt.event.ActionListener;
import model.general.Theme;

public class MenuScreen extends JPanel
{
    private JPanel line1JPanel;
    private JPanel line2JPanel;
    private JPanel line3JPanel;
    private JPanel line4JPanel;
    private JLabel titleJLabel;
    private JButton newMatchJButton;
    private JButton loadMatchJButton;
    private JButton settingsJButton;
    
    public MenuScreen(Theme theme)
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
        newMatchJButton = new JButton();
        loadMatchJButton = new JButton();
        settingsJButton = new JButton();

        this.setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));

        newMatchJButton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        loadMatchJButton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        settingsJButton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        line1JPanel.add(titleJLabel);
        line2JPanel.add(newMatchJButton);
        line3JPanel.add(loadMatchJButton);
        line4JPanel.add(settingsJButton);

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
        
        titleJLabel.setText(" Tennis Match Manager ");
        titleJLabel.setFont(theme.getTitleFont());
        titleJLabel.setForeground(theme.getTertiaryColor());

        newMatchJButton.setText("New Match");
        newMatchJButton.setFont(theme.getTextFont());
        newMatchJButton.setBackground(theme.getSecondaryColor());
        newMatchJButton.setForeground(theme.getTertiaryColor());
        newMatchJButton.setFocusPainted(false);

        loadMatchJButton.setText("Load Match");
        loadMatchJButton.setFont(theme.getTextFont());
        loadMatchJButton.setBackground(theme.getSecondaryColor());
        loadMatchJButton.setForeground(theme.getTertiaryColor());
        loadMatchJButton.setFocusPainted(false);

        settingsJButton.setText("Settings");
        settingsJButton.setFont(theme.getTextFont());
        settingsJButton.setBackground(theme.getSecondaryColor());
        settingsJButton.setForeground(theme.getTertiaryColor());
        settingsJButton.setFocusPainted(false);

        this.setBorder(
        BorderFactory.createLineBorder(theme.getSecondaryColor(), 4, true));
    }
    // Adicionar Listeners dos botões
    public void setNewMatchListener(ActionListener listener)
    {
        newMatchJButton.addActionListener(listener);
    }
    public void setLoadMatchListener(ActionListener listener)
    {
        loadMatchJButton.addActionListener(listener);
    }
    public void setSettingsListener(ActionListener listener)
    {
        settingsJButton.addActionListener(listener);
    }
}
