package com.unpri.charactermanager.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class CharacterManager {

    private final List<Character> characters;

    // =====================================
    // CONSTRUCTOR
    // =====================================

    public CharacterManager() {

        characters = new ArrayList<>();
    }

    // =====================================
    // CHECK DUPLICATE NAME
    // =====================================

    public boolean isNameTaken(String name) {

        if (name == null) {
            return false;
        }

        String searchName = name.trim();

        for (Character character : characters) {

            if (character.getName().equalsIgnoreCase(searchName)) {
                return true;
            }
        }

        return false;
    }

    // =====================================
    // ADD CHARACTER
    // =====================================

    public void addCharacter(Character character) {

        if (character == null) {
            throw new IllegalArgumentException(
                    "Karakter tidak boleh kosong."
            );
        }

        if (isNameTaken(character.getName())) {
            throw new IllegalArgumentException(
                    "Nama karakter sudah terdaftar."
            );
        }

        characters.add(character);

        System.out.println(
                "[SUCCESS] Character "
                + character.getName()
                + " added successfully."
        );
    }

    // =====================================
    // GET CHARACTERS
    // =====================================

    public List<Character> getCharacters() {

        return Collections.unmodifiableList(characters);
    }

    // =====================================
    // FIND CHARACTER
    // =====================================

    public Character findByName(String name) {

        if (name == null) {
            return null;
        }

        for (Character character : characters) {

            if (character.getName().equalsIgnoreCase(name.trim())) {
                return character;
            }
        }

        return null;
    }

    // =====================================
    // REMOVE CHARACTER
    // =====================================

    public boolean removeCharacter(String name) {

        Character character = findByName(name);

        if (character == null) {
            return false;
        }

        return characters.remove(character);
    }

    // =====================================
    // TOTAL CHARACTERS
    // =====================================

    public int getTotalCharacters() {

        return characters.size();
    }
}