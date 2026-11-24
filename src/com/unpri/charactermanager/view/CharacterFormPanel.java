package com.unpri.charactermanager.view;

import com.unpri.charactermanager.model.CharacterManager;
import com.unpri.charactermanager.model.CharacterType;

import javax.swing.*;
import javax.swing.border.Border;
import java.awt.*;
import java.text.ParseException;

public class CharacterFormPanel extends JPanel {

    private final CharacterManager manager;

    private JTextField nameField;
    private JComboBox<CharacterType> roleComboBox;
    private JSpinner levelSpinner;

    private JLabel errorLabel;

    private Border originalNameBorder;

    private SubmitListener submitListener;

    // =====================================
    // CONSTRUCTOR
    // =====================================

    public CharacterFormPanel(CharacterManager manager) {

        this.manager = manager;

        initializeComponents();
    }

    // =====================================
    // INITIALIZE COMPONENTS
    // =====================================

    private void initializeComponents() {

        setLayout(new BorderLayout(10, 10));

        setBackground(AppTheme.BG_CARD);
        setBorder(AppTheme.CARD_BORDER);

        JLabel titleLabel = new JLabel("ADD NEW CHARACTER");

        titleLabel.setFont(AppTheme.FONT_TITLE);
        titleLabel.setForeground(AppTheme.GOLD);

        JPanel inputPanel = new JPanel(
                new GridLayout(3, 2, 10, 10)
        );

        inputPanel.setBackground(AppTheme.BG_CARD);

        // Name input
        nameField = new JTextField(15);
        nameField.setFont(AppTheme.FONT_NORMAL);

        originalNameBorder = nameField.getBorder();

        // Role selection
        roleComboBox = new JComboBox<>(CharacterType.values());

        roleComboBox.setFont(AppTheme.FONT_NORMAL);

        // Level spinner
        levelSpinner = new JSpinner(
                new SpinnerNumberModel(1, 1, 99, 1)
        );

        levelSpinner.setFont(AppTheme.FONT_NORMAL);

        // Labels
        inputPanel.add(createLabel("Character Name"));
        inputPanel.add(nameField);

        inputPanel.add(createLabel("Character Role"));
        inputPanel.add(roleComboBox);

        inputPanel.add(createLabel("Character Level"));
        inputPanel.add(levelSpinner);

        // Submit button
        JButton addButton = new JButton("ADD CHARACTER");

        addButton.setFont(AppTheme.FONT_NORMAL);

        addButton.addActionListener(e -> submitForm());

        // Error message
        errorLabel = new JLabel(" ");

        errorLabel.setFont(AppTheme.FONT_NORMAL);
        errorLabel.setForeground(Color.RED);

        JPanel bottomPanel = new JPanel(
                new BorderLayout(5, 5)
        );

        bottomPanel.setBackground(AppTheme.BG_CARD);

        bottomPanel.add(errorLabel, BorderLayout.CENTER);
        bottomPanel.add(addButton, BorderLayout.EAST);

        add(titleLabel, BorderLayout.NORTH);
        add(inputPanel, BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);
    }

    // =====================================
    // CREATE LABEL
    // =====================================

    private JLabel createLabel(String text) {

        JLabel label = new JLabel(text);

        label.setFont(AppTheme.FONT_NORMAL);
        label.setForeground(AppTheme.TEXT_MAIN);

        return label;
    }

    // =====================================
    // VALIDATE NAME
    // =====================================

    private String validateName(String name) {

        // 1. Completeness
        if (name == null || name.trim().isEmpty()) {

            return "Nama karakter wajib diisi.";
        }

        // 2. Length
        if (name.trim().length() > 20) {

            return "Nama maksimal 20 karakter.";
        }

        // 3. Format
        if (name.matches(".*\\s{2,}.*")) {

            return "Nama tidak boleh memiliki spasi ganda.";
        }

        if (!name.matches("[\\p{L}]+(?:[ '-][\\p{L}]+)*")) {

            return "Nama hanya boleh berisi huruf, spasi, apostrof, atau tanda hubung.";
        }

        // 4. Uniqueness
        if (manager.isNameTaken(name)) {

            return "Nama karakter sudah terdaftar.";
        }

        return null;
    }

    // =====================================
    // SUBMIT FORM
    // =====================================

    private void submitForm() {

        clearError();

        String name = nameField.getText().trim();

        // Validate name
        String validationMessage = validateName(name);

        if (validationMessage != null) {

            showError(validationMessage);
            nameField.requestFocusInWindow();

            return;
        }

        // Commit spinner editor
        try {

            levelSpinner.commitEdit();

        } catch (ParseException ex) {

            showError("Level harus berupa angka yang valid.");
            levelSpinner.requestFocusInWindow();

            return;
        }

        // Get selected role
        CharacterType selectedType =
                (CharacterType) roleComboBox.getSelectedItem();

        // Get spinner value
        int selectedLevel =
                ((Number) levelSpinner.getValue()).intValue();

        // Send valid input to MainWindow
        if (submitListener != null) {

            submitListener.onSubmit(
                    name,
                    selectedType,
                    selectedLevel
            );
        }
    }

    // =====================================
    // ERROR MESSAGE
    // =====================================

    public void showError(String message) {

        errorLabel.setText(message);

        errorLabel.setForeground(Color.RED);

        nameField.setBorder(
                BorderFactory.createLineBorder(Color.RED, 2)
        );

        nameField.requestFocusInWindow();
    }

    // =====================================
    // SUCCESS MESSAGE
    // =====================================

    public void showSuccess(String message) {

        clearError();

        errorLabel.setForeground(
                new Color(0, 184, 148)
        );

        errorLabel.setText(message);
    }

    // =====================================
    // CLEAR ERROR
    // =====================================

    private void clearError() {

        errorLabel.setText(" ");

        nameField.setBorder(originalNameBorder);
    }

    // =====================================
    // RESET FORM
    // =====================================

    public void resetForm() {

        nameField.setText("");

        roleComboBox.setSelectedIndex(0);

        levelSpinner.setValue(1);

        clearError();
    }

    // =====================================
    // SUBMIT LISTENER
    // =====================================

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