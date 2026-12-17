package com.unpri.charactermanager;

import javax.swing.SwingUtilities;
import com.unpri.charactermanager.model.Character;
import com.unpri.charactermanager.model.CharacterManager;
import com.unpri.charactermanager.model.CharacterType;
import com.unpri.charactermanager.view.MainWindow;

public class Main {
    public static void main(String[] args) {
        CharacterManager manager = new CharacterManager();

        manager.addCharacter(new Character("Aria", CharacterType.MAGE, 12));
        manager.addCharacter(new Character("Kael", CharacterType.WARRIOR, 15));
        manager.addCharacter(new Character("Lyra", CharacterType.ARCHER, 10));
        manager.addCharacter(new Character("Zane", CharacterType.ASSASSIN, 18));
        manager.addCharacter(new Character("Bram", CharacterType.WARRIOR, 14));
        manager.addCharacter(new Character("Nora", CharacterType.MAGE, 25));
        manager.addCharacter(new Character("Rina", CharacterType.ARCHER, 20));
        manager.addCharacter(new Character("Drax", CharacterType.ASSASSIN, 22));

        SwingUtilities.invokeLater(() -> {
            MainWindow window = new MainWindow(manager);
            window.setVisible(true);
        });
    }
}