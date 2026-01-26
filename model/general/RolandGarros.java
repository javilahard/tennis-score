package model.general;

import java.awt.Color;
import java.awt.Font;

public class RolandGarros extends Theme
{
    public RolandGarros()
    {
        this.name = "Roland Garros";
        this.primaryColor = new Color(211, 82, 32); // Orange
        this.secondaryColor = new Color(5, 72, 47); // Green
        this.tertiaryColor = new Color(255, 255, 255); // White
        this.titleFont = new Font("Times New Roman", Font.BOLD, 45);
        this.textFont = new Font("Times New Roman", Font.BOLD, 30);
    }
}