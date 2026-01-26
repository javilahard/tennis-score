package view.window;

import javax.swing.JFrame;
import view.screen.*;
import view.theme.Theme;

public class MainWindow extends JFrame
{
    public MainWindow(Theme theme)
    {
        showMenuScreen(theme);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        this.setVisible(true);
        setResizable(false);
        pack();
    }
    public void showMenuScreen(Theme theme)
    {
        this.getContentPane().removeAll();
        MenuScreen menuScreen = new MenuScreen(theme);
        this.add(menuScreen);
        this.revalidate();
        this.repaint();
    }
    public void showSettingsScreen(Theme theme)
    {
        this.getContentPane().removeAll();
        SettingsScreen settingsScreen = new SettingsScreen();
        this.add(settingsScreen);
        this.revalidate();
        this.repaint();
    }
}
