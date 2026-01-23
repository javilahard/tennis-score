package view.theme;

import java.awt.Color;

public abstract class Theme
{
    protected String name;
    protected Color primaryColor;
    protected Color secondaryColor;
    protected Color tertiaryColor;
    protected String fontName; // change to Font object if needed
    protected String fontStyle; // e.g., "Bold", "Italic"
    public String getName()
    {
        return name;
    }
    public Color getPrimaryColor()
    {
        return primaryColor;
    }
    public Color getSecondaryColor()
    {
        return secondaryColor;
    }
    public Color getTertiaryColor()
    {
        return tertiaryColor;
    }
    public String getFontName()
    {
        return fontName;
    }
    public String getFontStyle()
    {
        return fontStyle;
    }
}
