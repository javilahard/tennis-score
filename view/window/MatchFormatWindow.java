package view.window;

import javax.swing.*;
import java.awt.*;

public class MatchFormatWindow extends JFrame
{
    private JPanel mainPanel;
    private JPanel line1Panel;
    private JPanel line2Panel;
    private JPanel line3Panel;
    private JPanel line4Panel;
    private JLabel titleLabel;
    private JButton singlesButton;
    private JButton doublesButton;
    private JButton backButton;
    private JButton confirmButton;
    public MatchFormatWindow()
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
        titleLabel = new JLabel("SELECT MATCH FORMAT");    // change to use Language enum later
        titleLabel.setAlignmentX(CENTER_ALIGNMENT);
        line1Panel.add(titleLabel);
        mainPanel.add(line1Panel);

        line2Panel = new JPanel();
        line2Panel.setLayout(new FlowLayout());
        singlesButton = new JButton("SINGLES");
        singlesButton.setAlignmentX(CENTER_ALIGNMENT);
        line2Panel.add(singlesButton);
        mainPanel.add(line2Panel);

        singlesButton.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                singlesButtonActionPerformed(evt);
            }
        });

        line3Panel = new JPanel();
        line3Panel.setLayout(new FlowLayout());
        doublesButton = new JButton("DOUBLES");
        doublesButton.setAlignmentX(CENTER_ALIGNMENT);
        line3Panel.add(doublesButton);
        mainPanel.add(line3Panel);

        doublesButton.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                doublesButtonActionPerformed(evt);
            }
        });

        line4Panel = new JPanel();
        line4Panel.setLayout(new FlowLayout());
        backButton = new JButton("BACK");
        backButton.setAlignmentX(CENTER_ALIGNMENT);
        line4Panel.add(backButton);
        confirmButton = new JButton("CONFIRM");
        confirmButton.setAlignmentX(CENTER_ALIGNMENT);
        line4Panel.add(confirmButton);
        mainPanel.add(line4Panel);

        add(mainPanel);

        pack();
        setLocationRelativeTo(null);
        setTitle("Match Format Selection");
        setResizable(false);
        setVisible(true);
    }
    private void singlesButtonActionPerformed(java.awt.event.ActionEvent evt)
    {
        singlesButton.setForeground(Color.BLUE);
    }
    private void doublesButtonActionPerformed(java.awt.event.ActionEvent evt)
    {
        doublesButton.setForeground(Color.BLUE);
    }
}
