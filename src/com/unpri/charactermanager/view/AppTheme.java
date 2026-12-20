package com.unpri.charactermanager.view;

import com.unpri.charactermanager.model.CharacterType;

import java.awt.Color;
import java.awt.Font;
import javax.swing.BorderFactory;
import javax.swing.border.Border;

public class AppTheme {

    // Background colors
    public static final Color BG_MAIN = new Color(19, 19, 31);
    public static final Color BG_CARD = new Color(30, 30, 45);

    // Text colors
    public static final Color TEXT_MAIN = new Color(223, 230, 233);
    public static final Color TEXT_LIGHT = Color.WHITE;
    public static final Color GOLD = new Color(253, 203, 110);

    // Character colors
    public static final Color WARRIOR_COLOR = new Color(214, 48, 49);
    public static final Color MAGE_COLOR = new Color(9, 132, 227);
    public static final Color ARCHER_COLOR = new Color(0, 184, 148);

    // Validation colors
    public static final Color ERROR_COLOR = new Color(214, 48, 49);
    public static final Color SUCCESS_COLOR = new Color(0, 184, 148);

    // Fonts
    public static final Font FONT_TITLE =
            new Font("SansSerif", Font.BOLD, 22);

    public static final Font FONT_NORMAL =
            new Font("SansSerif", Font.PLAIN, 14);

    public static final Font FONT_MONO =
            new Font("Monospaced", Font.PLAIN, 13);

    public static final Font FONT_HIGHLIGHT =
            new Font("SansSerif", Font.BOLD, 14);

    // Borders
    public static final Border PANEL_BORDER =
            BorderFactory.createEmptyBorder(12, 12, 12, 12);

    public static final Border CARD_BORDER =
            BorderFactory.createEmptyBorder(8, 12, 8, 12);

    // Level highlight
    public static final int HIGH_LEVEL_LIMIT = 7;

    // Get character color
    public static Color colorFor(CharacterType type) {
        if (type == null) {
            return TEXT_MAIN;
        }

        switch (type) {
            case WARRIOR:
                return WARRIOR_COLOR;

            case MAGE:
                return MAGE_COLOR;

            case ARCHER:
                return ARCHER_COLOR;

            default:
                return TEXT_MAIN;
        }
    }

    // Get character border color
    public static Border borderFor(CharacterType type) {
        return BorderFactory.createLineBorder(colorFor(type), 2);
    }

    // Get character tooltip
    public static String tooltipFor(CharacterType type) {
        if (type == null) {
            return "Unknown character";
        }

        switch (type) {
            case WARRIOR:
                return "Warrior: Strong in defense and physical attacks.";

            case MAGE:
                return "Mage: Uses magical power for attacks.";

            case ARCHER:
                return "Archer: Specializes in ranged attacks.";

            default:
                return "Unknown character";
        }
    }
}