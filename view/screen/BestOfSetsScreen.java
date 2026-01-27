package view.screen;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import java.awt.event.ActionListener;
import model.general.Theme;

public class BestOfSetsScreen extends JPanel
{
    private JPanel line1JPanel;
    private JPanel line2JPanel;
    private JPanel line3JPanel;
    private JPanel line4JPanel;
    private JLabel titleJLabel;
    private JButton oneJButton;
    private JButton threeJButton;
    private JButton fiveJButton;
    private JButton backJButton;

    public BestOfSetsScreen(Theme theme)
    {
        initializeComponents();
        apllyThreme(theme);
    }
    private void initializeComponents()
    {
        line1JPanel = new JPanel();
        line2JPanel = new JPanel();
        line3JPanel = new JPanel();
        line4JPanel = new JPanel();
        titleJLabel = new JLabel();
        oneJButton = new JButton();
        threeJButton = new JButton();
        fiveJButton = new JButton();
        backJButton = new JButton();

        this.setLayout(new javax.swing.BoxLayout(this, javax.swing.BoxLayout.Y_AXIS));

        line1JPanel.add(titleJLabel);
        line2JPanel.add(oneJButton);
        line2JPanel.add(threeJButton);
        line2JPanel.add(fiveJButton);
        line3JPanel.add(backJButton);

        this.add(line1JPanel);
        this.add(line2JPanel);
        this.add(line3JPanel);
    }
    private void apllyThreme(Theme theme)
    {
        line1JPanel.setBackground(theme.getPrimaryColor());
        line2JPanel.setBackground(theme.getPrimaryColor());
        line3JPanel.setBackground(theme.getPrimaryColor());
        line4JPanel.setBackground(theme.getPrimaryColor());
        
        titleJLabel.setText("Select Best of Sets");
        titleJLabel.setFont(theme.getTitleFont());
        titleJLabel.setForeground(theme.getTertiaryColor());

        oneJButton.setText("1 Set");
        oneJButton.setFont(theme.getTextFont());
        oneJButton.setBackground(theme.getTertiaryColor());
        oneJButton.setForeground(theme.getSecondaryColor());
        oneJButton.setFocusPainted(false);

        threeJButton.setText("3 Sets");
        threeJButton.setFont(theme.getTextFont());
        threeJButton.setBackground(theme.getTertiaryColor());
        threeJButton.setForeground(theme.getSecondaryColor());
        threeJButton.setFocusPainted(false);

        fiveJButton.setText("5 Sets");
        fiveJButton.setFont(theme.getTextFont());
        fiveJButton.setBackground(theme.getTertiaryColor());
        fiveJButton.setForeground(theme.getSecondaryColor());
        fiveJButton.setFocusPainted(false);

        backJButton.setText("Back");
        backJButton.setFont(theme.getTextFont());
        backJButton.setBackground(theme.getSecondaryColor());
        backJButton.setForeground(theme.getTertiaryColor());
        backJButton.setFocusPainted(false);

        this.setBorder(
        BorderFactory.createLineBorder(theme.getSecondaryColor(), 4, true));
    }
    public void setOneSetListener(ActionListener listener)
    {
        oneJButton.addActionListener(listener);
    }
    public void setThreeSetsListener(ActionListener listener)
    {
        threeJButton.addActionListener(listener);
    }
    public void setFiveSetsListener(ActionListener listener)
    {
        fiveJButton.addActionListener(listener);
    }
    public void setBackListener(ActionListener listener)
    {
        backJButton.addActionListener(listener);
    }
}
