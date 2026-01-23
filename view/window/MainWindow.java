package view.window;

import javax.swing.JFrame;

import screen.MenuScreen;
import view.theme.Theme;

public class MainWindow extends JFrame
{
    public MainWindow(Theme theme)
    {
        MenuScreen menuScreen = new MenuScreen(theme);
        this.add(menuScreen);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(800, 600); // Adjust dimensions as needed
        this.setVisible(true);
    }
}
