package controller;

import model.general.Theme;
import view.screen.MatchFormatScreen;
import view.screen.MenuScreen;
import view.screen.SettingsScreen;
import view.window.MainWindow;
import view.window.MainWindow;
import java.awt.event.ActionListener;

// classe responsável por gerenciar as telas na janela principal
public class WindowController
{
    Theme theme;
    MenuScreen menuScreen;
    SettingsScreen settingsScreen;
    MatchFormatScreen matchFormatScreen;
    public WindowController(MainWindow mainWindow)
    {
        theme = mainWindow.getTheme();  // Faz sentido estar aqui pois ele poderá trocar o tema depois
        menuScreen = new MenuScreen(theme);
        settingsScreen = new SettingsScreen(theme);
        matchFormatScreen = new MatchFormatScreen(theme);
        mainWindow.showScreen(menuScreen);
        setupListeners(mainWindow);
    }
    public void setupListeners(MainWindow mainWindow)
    {           
        menuScreen.setSettingsListener(new ActionListener()
        {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent e)
            {
                mainWindow.showScreen(settingsScreen);
            }
        });
        menuScreen.setNewMatchListener(new ActionListener()
        {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent e)
            {
                mainWindow.showScreen(matchFormatScreen);
            }
        });
        /*
        menuScreen.setLoadMatchListener(new ActionListener()
        {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent e)
            {
                // Lógica para carregar uma partida salva
            }
        });
        */
        /*
        settingsScreen.setChangeThemeListener(new ActionListener()
        {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent e)
            {
                // Lógica para alterar o tema
            }
        });
        */
        /*
        settingsScreen.setChangeLanguageListener(new ActionListener()
        {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent e)
            {
                // Lógica para alterar o idioma
            }
        });
        */
        settingsScreen.setBackListener(new ActionListener()
        {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent e)
            {
                mainWindow.showScreen(menuScreen);
            }
        });
        
    }
}