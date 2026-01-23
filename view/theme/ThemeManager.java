package view.theme;

public class ThemeManager
{
    private Theme currentTheme;

    public ThemeManager()
    {
        // Default to WIMBLEDON theme
        currentTheme = new Wimbledon();
    }
    public ThemeManager(ThemesList themeChoice)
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
                currentTheme = new Wimbledon(); // Default theme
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
