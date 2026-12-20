package com.unpri.charactermanager;

import javax.swing.SwingUtilities;
import com.unpri.charactermanager.model.Character;
import com.unpri.charactermanager.model.CharacterManager;
import com.unpri.charactermanager.model.CharacterType;
import com.unpri.charactermanager.view.MainWindow;
import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            CharacterManager manager = new CharacterManager();

            manager.addCharacter(
                    new Character("Arjuna", CharacterType.WARRIOR, 5)
            );

            manager.addCharacter(
                    new Character("Merlin", CharacterType.MAGE, 3)
            );

            manager.addCharacter(
                    new Character("Athena", CharacterType.ARCHER, 4)
            );

            manager.addCharacter(
                    new Character("Gatotkaca", CharacterType.WARRIOR, 8)
            );

            manager.addCharacter(
                    new Character("Morgana", CharacterType.MAGE, 10)
            );

            MainWindow window = new MainWindow(manager);

            window.setVisible(true);
        });
    }
}