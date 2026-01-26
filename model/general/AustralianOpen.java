package model.general;

import java.awt.Color;
import java.awt.Font;

public class AustralianOpen extends Theme
{
    public AustralianOpen()
    {
        this.name = "Australian Open";
        this.primaryColor = new Color(25, 145, 208); // Light Blue
        this.secondaryColor = new Color(10, 60, 87); // Dark Blue
        this.tertiaryColor = new Color(255, 255, 255); // White
        this.titleFont = new Font("Century Gothic", Font.BOLD, 45);
        this.textFont = new Font("Century Gothic", Font.BOLD, 30);
    }
}
