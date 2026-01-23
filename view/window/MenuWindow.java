package view.window;

import javax.swing.*;
import javax.swing.border.Border;
import java.awt.*;
import view.theme.Theme;
import view.theme.ThemeManager;
import view.theme.ThemesList;

public class MenuWindow extends JFrame
{
    private JPanel mainPanel;
    private JPanel line1Panel;
    private JPanel line2Panel;
    private JPanel line3Panel;
    private JPanel line4Panel;
    private JLabel titleLabel;
    private JButton newMatchButton;
    private JButton loadMatchButton;
    private JButton settingsButton;
    private String name;
    private Color primaryColor;
    private Color secondaryColor;
    private Color tertiaryColor;
    private String fontName; // change to Font object if needed
    private String fontStyle; // e.g., "Bold", "Italic"
    public MenuWindow(ThemesList themeChoice)
    {
        ThemeManager themeManager = new ThemeManager(themeChoice);
        initializeComponents();
    }
    private void initializeComponents()
    {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        Border bordaColorida = BorderFactory.createLineBorder(yellowUsOpenColor, 5);
        
        mainPanel.setBorder(bordaColorida);

        line1Panel = new JPanel();
        line1Panel.setLayout(new FlowLayout());
        line1Panel.setBackground(blueUsOpenColor);
        titleLabel = new JLabel("tennis match manager 3.0");    // change to use Language enum later
        titleLabel.setFont(new Font("Arial", Font.ITALIC, 30));
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setAlignmentX(CENTER_ALIGNMENT);
        line1Panel.add(titleLabel);
        mainPanel.add(line1Panel);

        line2Panel = new JPanel();
        line2Panel.setLayout(new FlowLayout());
        line2Panel.setBackground(blueUsOpenColor);
        newMatchButton = new JButton("new match");
        newMatchButton.setBackground(yellowUsOpenColor);
        newMatchButton.setFont(new Font("Arial", Font.ITALIC, 16));
        newMatchButton.setForeground(blueUsOpenColor);
        newMatchButton.setFocusPainted(false);
        newMatchButton.setAlignmentX(CENTER_ALIGNMENT);
        line2Panel.add(newMatchButton);
        mainPanel.add(line2Panel);

        newMatchButton.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                newMatchButtonActionPerformed(evt);
            }
        });

        line3Panel = new JPanel();
        line3Panel.setLayout(new FlowLayout());
        line3Panel.setBackground(blueUsOpenColor);
        loadMatchButton = new JButton("load match");
        loadMatchButton.setFont(new Font("Arial", Font.ITALIC, 16));
        loadMatchButton.setBackground(yellowUsOpenColor);
        loadMatchButton.setForeground(blueUsOpenColor);
        loadMatchButton.setFocusPainted(false);
        loadMatchButton.setAlignmentX(CENTER_ALIGNMENT);
        line3Panel.add(loadMatchButton);
        mainPanel.add(line3Panel);

        line4Panel = new JPanel();
        line4Panel.setLayout(new FlowLayout());
        line4Panel.setBackground(blueUsOpenColor);
        settingsButton = new JButton("settings");
        settingsButton.setFont(new Font("Arial", Font.ITALIC, 16));
        settingsButton.setBackground(yellowUsOpenColor);
        settingsButton.setForeground(blueUsOpenColor);
        settingsButton.setFocusPainted(false);   
        settingsButton.setAlignmentX(CENTER_ALIGNMENT);
        line4Panel.add(settingsButton);
        mainPanel.add(line4Panel);

        settingsButton.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                settingsButtonActionPerformed(evt);
            }
        });

        add(mainPanel);
        pack();
        setLocationRelativeTo(null);
        setResizable(false);
        setVisible(true);
    }
    private void newMatchButtonActionPerformed(java.awt.event.ActionEvent evt)
    {
        new MatchFormatWindow();
        this.dispose();
    }
    private void settingsButtonActionPerformed(java.awt.event.ActionEvent evt)
    {
        new SettingsWindow();
        this.dispose();
    }
}
