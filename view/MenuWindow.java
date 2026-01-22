package view;

import javax.swing.*;
import java.awt.*;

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
    public MenuWindow()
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
        titleLabel = new JLabel("TENNIS MATCH MANAGER 3.0");    // change to use Language enum later
        titleLabel.setAlignmentX(CENTER_ALIGNMENT);
        line1Panel.add(titleLabel);
        mainPanel.add(line1Panel);

        line2Panel = new JPanel();
        line2Panel.setLayout(new FlowLayout());
        newMatchButton = new JButton("NEW MATCH");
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
        loadMatchButton = new JButton("LOAD MATCH");
        loadMatchButton.setAlignmentX(CENTER_ALIGNMENT);
        line3Panel.add(loadMatchButton);
        mainPanel.add(line3Panel);

        line4Panel = new JPanel();
        line4Panel.setLayout(new FlowLayout());
        settingsButton = new JButton("SETTINGS");   
        settingsButton.setAlignmentX(CENTER_ALIGNMENT);
        line4Panel.add(settingsButton);
        mainPanel.add(line4Panel);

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
}
