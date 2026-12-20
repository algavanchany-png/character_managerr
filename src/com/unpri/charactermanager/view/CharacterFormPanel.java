package com.unpri.charactermanager.view;

import com.unpri.charactermanager.model.CharacterManager;
import com.unpri.charactermanager.model.CharacterType;
import java.awt.*;
import java.text.ParseException;
import javax.swing.*;
import javax.swing.border.Border;

public class CharacterFormPanel extends JPanel {

    private final CharacterManager manager;

    private JTextField nameField;
    private JComboBox<CharacterType> roleComboBox;
    private JSpinner levelSpinner;
    private JLabel errorLabel;

    private Border originalNameBorder;
    private SubmitListener submitListener;

    public CharacterFormPanel(CharacterManager manager) {
        this.manager = manager;
        initializeComponents();
    }

    private void initializeComponents() {

        setLayout(new BorderLayout(10, 10));
        setBackground(AppTheme.BG_CARD);
        setBorder(AppTheme.CARD_BORDER);

        JLabel titleLabel = new JLabel("ADD NEW CHARACTER");
        titleLabel.setFont(AppTheme.FONT_TITLE);
        titleLabel.setForeground(AppTheme.GOLD);

        JPanel inputPanel = new JPanel(new GridLayout(3, 2, 10, 10));
        inputPanel.setBackground(AppTheme.BG_CARD);

        // Input nama
        nameField = new JTextField(15);
        nameField.setFont(AppTheme.FONT_NORMAL);
        originalNameBorder = nameField.getBorder();

        // Pilihan role
        roleComboBox = new JComboBox<>(CharacterType.values());
        roleComboBox.setFont(AppTheme.FONT_NORMAL);

        // Level 1 sampai 99
        levelSpinner = new JSpinner(
                new SpinnerNumberModel(1, 1, 99, 1)
        );
        levelSpinner.setFont(AppTheme.FONT_NORMAL);

        inputPanel.add(createLabel("Character Name"));
        inputPanel.add(nameField);

        inputPanel.add(createLabel("Character Role"));
        inputPanel.add(roleComboBox);

        inputPanel.add(createLabel("Character Level"));
        inputPanel.add(levelSpinner);

        JButton addButton = new JButton("ADD CHARACTER");
        addButton.setFont(AppTheme.FONT_NORMAL);
        addButton.addActionListener(e -> submitForm());

        errorLabel = new JLabel(" ");
        errorLabel.setFont(AppTheme.FONT_NORMAL);
        errorLabel.setForeground(AppTheme.ERROR_COLOR);

        JPanel bottomPanel = new JPanel(new BorderLayout(5, 5));
        bottomPanel.setBackground(AppTheme.BG_CARD);
        bottomPanel.add(errorLabel, BorderLayout.CENTER);
        bottomPanel.add(addButton, BorderLayout.EAST);

        add(titleLabel, BorderLayout.NORTH);
        add(inputPanel, BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);
    }

    private JLabel createLabel(String text) {

        JLabel label = new JLabel(text);
        label.setFont(AppTheme.FONT_NORMAL);
        label.setForeground(AppTheme.TEXT_MAIN);

        return label;
    }

    // Mengembalikan pesan kesalahan atau null jika valid
    private String validateName(String name) {

        // 1. Kelengkapan
        if (name == null || name.isEmpty()) {
            return "Nama karakter wajib diisi.";
        }

        // 2. Panjang
        if (name.length() > 20) {
            return "Nama maksimal 20 karakter.";
        }

        // 3. Format: larangan spasi ganda
        if (name.matches(".*\\s{2,}.*")) {
            return "Nama tidak boleh memiliki spasi ganda.";
        }

        // Format nama: huruf, spasi, apostrof, dan tanda hubung
        if (!name.matches("[\\p{L}]+(?:[ '-][\\p{L}]+)*")) {
            return "Nama hanya boleh berisi huruf, spasi, apostrof, atau tanda hubung.";
        }

        // 4. Keunikan
        if (manager.isNameTaken(name)) {
            return "Nama karakter sudah terdaftar.";
        }

        return null;
    }

    private void submitForm() {

        clearError();

        // Bersihkan spasi di awal dan akhir
        String name = nameField.getText().trim();

        String validationMessage = validateName(name);

        if (validationMessage != null) {
            showError(validationMessage);
            nameField.requestFocusInWindow();
            return;
        }

        // Pastikan teks spinner sudah diproses
        try {
            levelSpinner.commitEdit();
        } catch (ParseException ex) {
            showError("Level harus berupa angka yang valid.");
            levelSpinner.requestFocusInWindow();
            return;
        }

        CharacterType selectedType =
                (CharacterType) roleComboBox.getSelectedItem();

        int selectedLevel =
                ((Number) levelSpinner.getValue()).intValue();

        if (submitListener != null) {
            submitListener.onSubmit(
                    name,
                    selectedType,
                    selectedLevel
            );
        }
    }

    public void showError(String message) {

        errorLabel.setText(message);
        errorLabel.setForeground(AppTheme.ERROR_COLOR);

        nameField.setBorder(
                BorderFactory.createLineBorder(AppTheme.ERROR_COLOR, 2)
        );

        nameField.requestFocusInWindow();
    }

    public void showSuccess(String message) {

        clearError();

        errorLabel.setForeground(AppTheme.SUCCESS_COLOR);
        errorLabel.setText(message);
    }

    private void clearError() {

        errorLabel.setText(" ");
        nameField.setBorder(originalNameBorder);
    }

    public void resetForm() {

        nameField.setText("");
        roleComboBox.setSelectedIndex(0);
        levelSpinner.setValue(1);

        clearError();
    }

    public void setSubmitListener(SubmitListener listener) {
        this.submitListener = listener;
    }

    @FunctionalInterface
    public interface SubmitListener {

        void onSubmit(
                String name,
                CharacterType type,
                int level
        );
    }
}