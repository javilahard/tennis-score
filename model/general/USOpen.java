package model.general;

import java.awt.Color;
import java.awt.Font;

public class USOpen extends Theme
{
    public USOpen()
    {
        this.name = "US Open";
        this.primaryColor = new Color(0, 39, 140); // Blue
        this.secondaryColor = new Color(255, 212, 1); // Yellow
        this.tertiaryColor = new Color(255, 255, 255); // White
        this.titleFont = new Font("Arial", Font.ITALIC, 45);
        this.textFont = new Font("Arial", Font.ITALIC, 30);
    }
}
