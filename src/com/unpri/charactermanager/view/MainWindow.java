package com.unpri.charactermanager.view;

import java.awt.BorderLayout;
import java.awt.Font;
import java.util.ArrayList;
import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;

import com.unpri.charactermanager.model.Character;
import com.unpri.charactermanager.model.CharacterManager;

public class MainWindow extends JFrame {
    private final CharacterManager manager;
    private final JPanel listPanel;
    private final JLabel avgLevelLabel;

    public MainWindow(CharacterManager manager) {
        this.manager = manager;

        setTitle("Character Manager - Sprint #3");
        setSize(450, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // Judul atas
        JLabel headerLabel = new JLabel("Daftar Karakter");
        headerLabel.setFont(new Font("SansSerif", Font.BOLD, 16));
        headerLabel.setBorder(BorderFactory.createEmptyBorder(10, 10, 0, 10));
        add(headerLabel, BorderLayout.NORTH);

        // Panel daftar karakter (dinamis pakai loop)
        listPanel = new JPanel();
        listPanel.setLayout(new BoxLayout(listPanel, BoxLayout.Y_AXIS));
        listPanel.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));
        add(new JScrollPane(listPanel), BorderLayout.CENTER);

        // Panel bawah untuk statistik Rata-rata Level (Mini-Challenge)
        JPanel footerPanel = new JPanel();
        footerPanel.setBorder(BorderFactory.createEmptyBorder(5, 10, 10, 10));
        avgLevelLabel = new JLabel();
        avgLevelLabel.setFont(new Font("SansSerif", Font.BOLD, 14));
        footerPanel.add(avgLevelLabel);
        add(footerPanel, BorderLayout.SOUTH);

        renderData();
    }

    private void renderData() {
        listPanel.removeAll();
        ArrayList<Character> characters = manager.getAllCharacters();

        for (Character c : characters) {
            JLabel item = new JLabel(
                c.getName() + " | " + c.getType() + " | Level " + c.getLevel()
            );
            item.setBorder(BorderFactory.createEmptyBorder(4, 0, 4, 0));
            listPanel.add(item);
        }

        // Langsung panggil getAverageLevel() dari CharacterManager
        double average = manager.getAverageLevel();
        avgLevelLabel.setText(String.format("Rata-rata Level: %.2f", average));

        listPanel.revalidate();
        listPanel.repaint();
    }
}