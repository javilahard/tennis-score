package view.window;

import view.theme.Theme;

// classe responsável por gerenciar as telas na janela principal
public class WindowManager
{
    public WindowManager(Theme theme)
    {
        MainWindow mainWindow = new MainWindow(theme);
    }
}
