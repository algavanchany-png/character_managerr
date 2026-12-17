package com.unpri.charactermanager.view;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.GridLayout;
import java.util.ArrayList;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;

import com.unpri.charactermanager.model.Character;
import com.unpri.charactermanager.model.CharacterManager;
import com.unpri.charactermanager.model.CharacterType;

public class MainWindow extends JFrame {
    private final CharacterManager manager;

    public MainWindow(CharacterManager manager) {
        this.manager = manager;

        setTitle("Character Manager v0.5");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(8, 8));

        // 1. NORTH: Header + Panel Statistik Tambahan (GridLayout 2x2)
        JPanel northPanel = new JPanel(new BorderLayout(6, 6));
        northPanel.setBorder(BorderFactory.createEmptyBorder(8, 8, 4, 8));

        JLabel headerLabel = new JLabel("CHARACTER MANAGER");
        northPanel.add(headerLabel, BorderLayout.NORTH);

        JPanel statsPanel = new JPanel(new GridLayout(2, 2, 8, 4));
        statsPanel.setBorder(BorderFactory.createTitledBorder("Statistik"));
        statsPanel.add(new JLabel("Total Karakter: " + manager.getTotalCharacters()));
        statsPanel.add(new JLabel(String.format("Rata-rata Level: %.2f", manager.getAverageLevel())));
        statsPanel.add(new JLabel("Warrior: " + manager.countByType(CharacterType.WARRIOR)));
        statsPanel.add(new JLabel("Mage: " + manager.countByType(CharacterType.MAGE)));
        northPanel.add(statsPanel, BorderLayout.CENTER);

        add(northPanel, BorderLayout.NORTH);

        // 2. CENTER: Grid Kartu 2 Kolom dalam JScrollPane (taruh di NORTH panel pembungkus)
        JPanel cardsGrid = new JPanel(new GridLayout(0, 2, 8, 8));
        cardsGrid.setBorder(BorderFactory.createEmptyBorder(6, 6, 6, 6));

        ArrayList<Character> characters = manager.getAllCharacters();
        for (Character c : characters) {
            JPanel card = new JPanel();
            card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
            card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createEtchedBorder(),
                BorderFactory.createEmptyBorder(8, 10, 8, 10)
            ));

            card.add(new JLabel(c.getName()));
            card.add(Box.createVerticalStrut(2));
            card.add(new JLabel("Role: " + c.getType()));
            card.add(new JLabel("Level: " + c.getLevel()));
            card.add(new JLabel("HP: " + c.getHitPoints()));
            card.add(new JLabel("ATK: " + c.getAttackPower()));

            cardsGrid.add(card);
        }

        JPanel scrollWrapper = new JPanel(new BorderLayout());
        scrollWrapper.add(cardsGrid, BorderLayout.NORTH);

        JScrollPane scrollPane = new JScrollPane(scrollWrapper);
        scrollPane.setPreferredSize(new Dimension(480, 280));
        add(scrollPane, BorderLayout.CENTER);

        // 3. EAST: Legenda Role dengan BoxLayout Y_AXIS, strut, glue, dari CharacterType.values()
        JPanel legendPanel = new JPanel();
        legendPanel.setLayout(new BoxLayout(legendPanel, BoxLayout.Y_AXIS));
        legendPanel.setBorder(BorderFactory.createTitledBorder("ROLE LEGEND"));

        for (CharacterType type : CharacterType.values()) {
            JLabel roleLabel = new JLabel("- " + type.name() + " (" + manager.countByType(type) + ")");
            legendPanel.add(roleLabel);
            legendPanel.add(Box.createVerticalStrut(6));
        }
        legendPanel.add(Box.createVerticalGlue());

        add(legendPanel, BorderLayout.EAST);

        // 4. SOUTH: Status bar (teks kiri, "v0.5" kanan)
        JPanel statusBar = new JPanel(new BorderLayout());
        statusBar.setBorder(BorderFactory.createEmptyBorder(4, 8, 6, 8));
        statusBar.add(new JLabel("Character Manager is running"), BorderLayout.WEST);
        statusBar.add(new JLabel("v0.5"), BorderLayout.EAST);

        add(statusBar, BorderLayout.SOUTH);

        pack();
        setLocationRelativeTo(null);
    }
}