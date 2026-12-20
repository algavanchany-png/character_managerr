package com.unpri.charactermanager.model;

public class Character {

    private String name;
    private CharacterType type;
    private int level;
    private int hitPoints;
    private int attackPower;

    // =====================================
    // CONSTRUCTOR
    // =====================================

    public Character(
            String name,
            CharacterType type,
            int level
    ) {

        validateCharacter(name, type, level);

        this.name = name.trim();
        this.type = type;
        this.level = level;

        calculateStatistics();
    }

    // =====================================
    // VALIDATION
    // =====================================

    private void validateCharacter(
            String name,
            CharacterType type,
            int level
    ) {

        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Nama karakter wajib diisi."
            );
        }

        if (type == null) {
            throw new IllegalArgumentException(
                    "Role karakter wajib dipilih."
            );
        }

        if (level < 1 || level > 99) {
            throw new IllegalArgumentException(
                    "Level harus berada antara 1 sampai 99."
            );
        }

        // Mini Challenge:
        // MAGE tidak boleh memiliki level di atas 60
        if (type == CharacterType.MAGE && level > 60) {
            throw new IllegalArgumentException(
                    "Karakter MAGE tidak boleh memiliki level di atas 60."
            );
        }
    }

    // =====================================
    // CALCULATE STATISTICS
    // =====================================

    private void calculateStatistics() {

        switch (type) {

            case WARRIOR:
                hitPoints = 100 + (level * 20);
                attackPower = 15 + (level * 5);
                break;

            case MAGE:
                hitPoints = 70 + (level * 12);
                attackPower = 25 + (level * 7);
                break;

            case ARCHER:
                hitPoints = 85 + (level * 15);
                attackPower = 20 + (level * 6);
                break;

            default:
                throw new IllegalStateException(
                        "Role karakter tidak dikenal."
                );
        }
    }

    // =====================================
    // GETTERS
    // =====================================

    public String getName() {
        return name;
    }

    public CharacterType getType() {
        return type;
    }

    public int getLevel() {
        return level;
    }

    public int getHitPoints() {
        return hitPoints;
    }

    public int getAttackPower() {
        return attackPower;
    }

    // =====================================
    // TOSTRING
    // =====================================

    @Override
    public String toString() {

        return "Character{" +
                "name='" + name + '\'' +
                ", type=" + type +
                ", level=" + level +
                ", hitPoints=" + hitPoints +
                ", attackPower=" + attackPower +
                '}';
    }
}