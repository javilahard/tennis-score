package view.window;

import javax.swing.JFrame;

import model.general.Theme;
import view.screen.*;

public class MainWindow extends JFrame
{
    /*
    public MainWindow(Theme theme, Language language)
    {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
    }
    */
    private Theme theme;
    public MainWindow(Theme theme)
    {
        this.theme = theme;
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
    }
    public void showMenuScreen()
    {
        this.getContentPane().removeAll();
        MenuScreen menuScreen = new MenuScreen(theme);
        this.add(menuScreen);
        this.revalidate();
        this.repaint();
        this.setVisible(true);
        setResizable(false);
        setLocationRelativeTo(null);
        pack();
    }
    public void showSettingsScreen()
    {
        this.getContentPane().removeAll();
        SettingsScreen settingsScreen = new SettingsScreen(theme);
        this.add(settingsScreen);
        this.revalidate();
        this.repaint();
        this.setVisible(true);
        setResizable(false);
        pack();
    }
    public void showMatchFormatScreen()
    {
        this.getContentPane().removeAll();
        MatchFormatScreen matchFormatScreen = new MatchFormatScreen(theme);
        this.add(matchFormatScreen);
        this.revalidate();
        this.repaint();
        this.setVisible(true);
        setResizable(false);
        pack();
    }
    public void setTheme(Theme theme)
    {
        this.theme = theme;
    }
}
