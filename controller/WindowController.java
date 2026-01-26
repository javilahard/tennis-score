package controller;

import view.window.MainWindow;

// classe responsável por gerenciar as telas na janela principal
public class WindowController
{
    public WindowController(MainWindow mainWindow)
    {
        mainWindow.showMenuScreen();
    }
}
