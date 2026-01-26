package model.general;

import java.awt.Color;
import java.awt.Font;

public class Wimbledon extends Theme
{
    public Wimbledon()
    {
        this.name = "Wimbledon";
        this.primaryColor = new Color(0, 118, 73); // Dark Green
        this.secondaryColor = new Color(89, 57, 135); // Purple
        this.tertiaryColor = new Color(255, 255, 255); // White
        this.titleFont = new Font("Bauhaus 93", Font.ITALIC, 45);
        this.textFont = new Font("Bauhaus 93", Font.ITALIC, 30);
    }
}
