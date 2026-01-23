package application;

import view.language.Language;
import view.language.LanguageManager;
import view.theme.*;
import view.window.MainWindow;

public class App {
    public static void main(String[] args) {
        ThemeManager themeManager = new ThemeManager();
        Theme theme = themeManager.getCurrentTheme();
        //LanguageManager language = new LanguageManager();
        MainWindow mainWindow = new MainWindow(theme);
    }
}
