package view.screen;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

import java.util.List;
import java.awt.event.ActionListener;
import model.general.Theme;

public class SinglesPlayerInfoScreen extends JPanel
{
    private JPanel line1JPanel;
    private JPanel line2JPanel;
    private JPanel line3JPanel;
    private JPanel line4JPanel;
    private JLabel titleJLabel;
    private JTextField playerNameJTextField;
    private JComboBox<String> playerNationalityJComboBox;
    private JButton backJButton;
    private JButton confirmJButton;
    public SinglesPlayerInfoScreen(Theme theme, List<String> nationalities, int playerNumber)
    {
        initializeComponents(nationalities);
        apllyTheme(theme, playerNumber);
    }
    private void initializeComponents(List<String> nationalities)
    {
        line1JPanel = new JPanel();
        line2JPanel = new JPanel();
        line3JPanel = new JPanel();
        line4JPanel = new JPanel();
        titleJLabel = new JLabel();
        playerNameJTextField = new JTextField();
        playerNationalityJComboBox = new JComboBox<>(nationalities.toArray(new String[0])); 
        backJButton = new JButton();
        confirmJButton = new JButton();

        this.setLayout(new javax.swing.BoxLayout(this, javax.swing.BoxLayout.Y_AXIS));

        line1JPanel.add(titleJLabel);
        line2JPanel.add(playerNameJTextField);
        line3JPanel.add(playerNationalityJComboBox);
        line4JPanel.add(backJButton);
        line4JPanel.add(confirmJButton);

        this.add(line1JPanel);
        this.add(line2JPanel);
        this.add(line3JPanel);
        this.add(line4JPanel);
    }
    private void apllyTheme(Theme theme, int playerNumber)
    {
        line1JPanel.setBackground(theme.getPrimaryColor());
        line2JPanel.setBackground(theme.getPrimaryColor());
        line3JPanel.setBackground(theme.getPrimaryColor());
        line4JPanel.setBackground(theme.getPrimaryColor());

        titleJLabel.setText("Enter Player " + playerNumber + " Information");
        titleJLabel.setFont(theme.getTitleFont());
        titleJLabel.setForeground(theme.getTertiaryColor());

        playerNameJTextField.setFont(theme.getTextFont());
        playerNameJTextField.setText("Player " + playerNumber + " Name");
        playerNameJTextField.setBackground(theme.getTertiaryColor());
        playerNameJTextField.setForeground(theme.getSecondaryColor());

        playerNationalityJComboBox.setFont(theme.getTextFont());
        playerNationalityJComboBox.setBackground(theme.getTertiaryColor());
        playerNationalityJComboBox.setForeground(theme.getSecondaryColor());
        backJButton.setText("Back");
        backJButton.setFont(theme.getTextFont());
        backJButton.setBackground(theme.getSecondaryColor());
        backJButton.setForeground(theme.getTertiaryColor());
        backJButton.setFocusPainted(false);

        confirmJButton.setText("Confirm");
        confirmJButton.setFont(theme.getTextFont());
        confirmJButton.setBackground(theme.getSecondaryColor());
        confirmJButton.setForeground(theme.getTertiaryColor());
        confirmJButton.setFocusPainted(false);

        this.setBorder(
        BorderFactory.createLineBorder(theme.getSecondaryColor(), 4, true));
    }
    public void setPlayerNumber(int playerNumber)
    {
        titleJLabel.setText("Enter Player " + playerNumber + " Information");
        playerNameJTextField.setText("Player " + playerNumber + " Name");
    }
    public void setConfirmListener(ActionListener listener)
    {
        confirmJButton.addActionListener(listener);
    }
    public void setBackListener(ActionListener listener)
    {
        backJButton.addActionListener(listener);
    }
    public String getPlayerName()
    {
        return playerNameJTextField.getText();
    }
    public String getPlayerNationality()
    {
        return (String) playerNationalityJComboBox.getSelectedItem();
    }
}
