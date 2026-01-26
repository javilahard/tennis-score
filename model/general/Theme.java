package model.general;

import java.awt.Color;
import java.awt.Font;

public abstract class Theme
{
    protected String name;
    protected Color primaryColor;
    protected Color secondaryColor;
    protected Color tertiaryColor;
    protected Font titleFont;
    protected Font textFont;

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
    public Font getTitleFont()
    {
        return titleFont;
    }
    public Font getTextFont()
    {
        return textFont;
    }
}
