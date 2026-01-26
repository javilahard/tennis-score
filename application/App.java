package application;

import controller.ThemeController;
import controller.WindowController;
import model.general.AustralianOpen;
import model.general.RolandGarros;
import model.general.Theme;
import model.general.USOpen;
import model.general.Wimbledon;
import view.window.MainWindow;

public class App {
    public static void main(String[] args) {
        // Inicialização dos controladores com suas respectias entidasdes
        Theme theme = new AustralianOpen(); // Futuramente pegar isso de um arquivo externo
        ThemeController themeController = new ThemeController(theme);
        // Language language = new English();
        // LanguageController languageController = new LanguageController();
        MainWindow mainWindow = new MainWindow(theme);
        WindowController windowController = new WindowController(mainWindow);

        // Inicializar as entidades
        // Inicializar as regras de negócio

        //ThemeController themeManager = new ThemeController();
        //Theme theme = themeManager.getCurrentTheme();
        //LanguageManager languageManager = new LanguageManager();
        // Language language = languageManager.getCurrentLanguage();
        // WindowController windowManager = new WindowController(theme);
    }
}
