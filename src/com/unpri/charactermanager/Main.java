package com.unpri.charactermanager;

import com.unpri.charactermanager.model.Character;
import com.unpri.charactermanager.model.CharacterManager;
import com.unpri.charactermanager.model.CharacterType;
import com.unpri.charactermanager.view.MainWindow;
import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        CharacterManager manager = new CharacterManager();

        // Data awal (5 karakter)
          manager.addCharacter(new Character("Nora", CharacterType.MAGE, 25));
        manager.addCharacter(new Character("Kael", CharacterType.WARRIOR, 15));
        manager.addCharacter(new Character("Lyra", CharacterType.ARCHER, 10));
        manager.addCharacter(new Character("Zane", CharacterType.ASSASSIN, 18));
       manager.addCharacter(new Character("Bram", CharacterType.WARRIOR, 14));
      
        

        SwingUtilities.invokeLater(() -> {
            MainWindow window = new MainWindow(manager);
            window.setVisible(true);
        });
    }
}