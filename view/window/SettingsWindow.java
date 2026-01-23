package view.window;

import javax.swing.*;
import java.awt.*;

public class SettingsWindow extends JFrame
{
    private JPanel mainPanel;
    private JPanel line1Panel;
    private JPanel line2Panel;
    private JPanel line3Panel;
    private JPanel line4Panel;
    private JPanel line5Panel;
    private JLabel titleLabel;
    private JButton languageButton;
    private JButton themeButton;
    private JButton soundButton;
    private JButton backButton;
    public SettingsWindow()
    {
        initializeComponents();
    }
    private void initializeComponents()
    {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));

        line1Panel = new JPanel();
        line1Panel.setLayout(new FlowLayout());
        titleLabel = new JLabel("SETTINGS");    // change to use Language enum later
        titleLabel.setAlignmentX(CENTER_ALIGNMENT);
        line1Panel.add(titleLabel);
        mainPanel.add(line1Panel);

        line2Panel = new JPanel();
        line2Panel.setLayout(new FlowLayout());
        languageButton = new JButton("LANGUAGE");
        languageButton.setAlignmentX(CENTER_ALIGNMENT);
        line2Panel.add(languageButton);
        mainPanel.add(line2Panel);

        line3Panel = new JPanel();
        line3Panel.setLayout(new FlowLayout());
        themeButton = new JButton("THEME");
        themeButton.setAlignmentX(CENTER_ALIGNMENT);
        line3Panel.add(themeButton);
        mainPanel.add(line3Panel);

        line4Panel = new JPanel();
        line4Panel.setLayout(new FlowLayout());
        soundButton = new JButton("SOUND");
        soundButton.setAlignmentX(CENTER_ALIGNMENT);
        line4Panel.add(soundButton);
        mainPanel.add(line4Panel);

        line5Panel = new JPanel();
        line5Panel.setLayout(new FlowLayout());
        backButton = new JButton("BACK");
        backButton.setAlignmentX(CENTER_ALIGNMENT);
        line5Panel.add(backButton);
        mainPanel.add(line5Panel);

        backButton.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                backButtonActionPerformed(evt);
            }
        });

        add(mainPanel);
        pack();
        setLocationRelativeTo(null);
        setResizable(false);
        setVisible(true);
    }
    private void backButtonActionPerformed(java.awt.event.ActionEvent evt)
    {
        new MenuWindow();
        this.dispose();
    }
}
