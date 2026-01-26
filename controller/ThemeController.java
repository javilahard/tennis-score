package controller;

import model.general.AustralianOpen;
import model.general.RolandGarros;
import model.general.Theme;
import model.general.ThemesList;
import model.general.USOpen;
import model.general.Wimbledon;

public class ThemeController
{
    private Theme currentTheme;

    public ThemeController(Theme theme)
    {
        this.currentTheme = theme;
    }
    public ThemeController(ThemesList themeChoice)
    {
        switch (themeChoice)
        {
            case AUSTRALIAN_OPEN:
                currentTheme = new AustralianOpen();
                break;
            case ROLAND_GARROS:
                currentTheme = new RolandGarros();
                break;
            case WIMBLEDON:
                currentTheme = new Wimbledon();
                break;
            case US_OPEN:
                currentTheme = new USOpen();
                break;
            default:
                currentTheme = new AustralianOpen(); // Default theme
        }
    }

    public Theme getCurrentTheme()
    {
        return currentTheme;
    }

    public void setCurrentTheme(Theme theme)
    {
        this.currentTheme = theme;
    }
}
