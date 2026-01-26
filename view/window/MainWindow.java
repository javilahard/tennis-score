package view.window;

import javax.swing.JFrame;
import javax.swing.JPanel;
import model.general.Theme;

public class MainWindow extends JFrame
{
    private Theme theme;
    public MainWindow(Theme theme)
    {
        this.theme = theme;
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
    }
    public void showScreen(JPanel screen)
    {
        this.getContentPane().removeAll();
        this.add(screen);
        this.revalidate();
        this.repaint();
        this.setVisible(true);
        setResizable(false);
        pack();
    }
    public Theme getTheme()
    {
        return theme;
    }
    public void setTheme(Theme theme)
    {
        this.theme = theme;
    }
}
