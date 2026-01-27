package controller;

import model.general.Theme;
import model.match.Nationality;
import view.screen.*;
import view.window.MainWindow;
import java.awt.event.ActionListener;
import java.util.Arrays;
import java.util.List;

// classe responsável por gerenciar as telas na janela principal
public class WindowController
{
    Theme theme;
    List<String> nationalities = Arrays.stream(Nationality.values())
        .map(Nationality::toString)
        .toList();
    MenuScreen menuScreen;
    SettingsScreen settingsScreen;
    SelectFormatScreen matchFormatScreen;
    SinglesPlayerInfoScreen singlesPlayerInfoScreen;
    BestOfSetsScreen bestOfSetsScreen;
    MatchSettingsController matchSettingsController;

    // Obtencao de dados
    String matchFormat;
    String player1Name;
    String player1Nationality;
    String player2Name;
    String player2Nationality;
    String player3Name;
    String player3Nationality;
    String player4Name;
    String player4Nationality;
    int bestOfSets;
    
    public WindowController(MainWindow mainWindow)
    {
        theme = mainWindow.getTheme();  // Faz sentido estar aqui pois ele poderá trocar o tema depois
        menuScreen = new MenuScreen(theme);
        settingsScreen = new SettingsScreen(theme);
        matchFormatScreen = new SelectFormatScreen(theme);
        singlesPlayerInfoScreen = new SinglesPlayerInfoScreen(theme, nationalities, 1);
        bestOfSetsScreen = new BestOfSetsScreen(theme);

        mainWindow.showScreen(menuScreen);
        setupListeners(mainWindow);
    }

    // Isso vai virar bagunça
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
        matchFormatScreen.setSinglesListener(new ActionListener()
        {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent e)
            {
                matchFormat = "Singles";
                mainWindow.showScreen(singlesPlayerInfoScreen);
            }
        });
        /*
        matchFormatScreen.setDoublesListener(new ActionListener()
        {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent e)
            {
                matchFormat = "Doubles";
                mainWindow.showScreen(doublesPlayerInfoScreen);
            }
        });
        */
        matchFormatScreen.setBackListener(new ActionListener()
        {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent e)
            {
                mainWindow.showScreen(menuScreen);
            }
        });
        singlesPlayerInfoScreen.setBackListener(new ActionListener()
        {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent e)
            {
                mainWindow.showScreen(matchFormatScreen);
            }
        });
        // logica para pegar os dados dos jogadores
        singlesPlayerInfoScreen.setConfirmListener(new ActionListener()
        {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent e)
            {
                if(player1Name == null)
                {
                    player1Name = singlesPlayerInfoScreen.getPlayerName();
                    player1Nationality = singlesPlayerInfoScreen.getPlayerNationality();
                    singlesPlayerInfoScreen.setPlayerNumber(2);
                    mainWindow.showScreen(singlesPlayerInfoScreen);
                }
                else
                {
                    player2Name = singlesPlayerInfoScreen.getPlayerName();
                    player2Nationality = singlesPlayerInfoScreen.getPlayerNationality();
                    System.out.println("Player 1: " + player1Name + " (" + player1Nationality + ")");
                    System.out.println("Player 2: " + player2Name + " (" + player2Nationality + ")");
                    mainWindow.showScreen(bestOfSetsScreen);
                }
            }
        });
        bestOfSetsScreen.setOneSetListener(new ActionListener()
        {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent e)
            {
                bestOfSets = 1;
            }
        });
        bestOfSetsScreen.setThreeSetsListener(new ActionListener()
        {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent e)
            {
                bestOfSets = 3;
            }
        });
        bestOfSetsScreen.setFiveSetsListener(new ActionListener()
        {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent e)
            {
                bestOfSets = 5;
            }
        });
        // precisa arrumar
        bestOfSetsScreen.setBackListener(new ActionListener()
        {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent e)
            {
                mainWindow.showScreen(singlesPlayerInfoScreen);
            }
        });
    }
}