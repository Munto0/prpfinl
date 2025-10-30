package com.dt180g.project.characters;

import com.dt180g.project.gear.Armor;
import com.dt180g.project.gear.Weapon;

import java.util.*;

/**
 * (one two-handed or two one-handed) and five armor slots
 * (Chest, Feet, Hands, Head, Legs).
 * @author Muntaser Ibrahim
 */
public class CharacterEquipment {
    private static final List<String> ARMOR_SLOTS = List.of("Chest", "Feet", "Hands", "Head", "Legs");

    private final List<Weapon> weapons = new ArrayList<>(2);
    private final Map<String, Armor> armor = new LinkedHashMap<>();

    /** @return all equipped weapons. */
    public List<Weapon> getWeapons() {
        return Collections.unmodifiableList(weapons);
    }

    /** @return all equipped armor pieces. */
    public List<Armor> getArmorPieces() {
        return new ArrayList<>(armor.values());
    }

    /** @return total damage from all equipped weapons */
    public int getTotalWeaponDamage() {
        return weapons.stream().mapToInt(Weapon::getDamage).sum();
    }

    /** @return total protection from all equipped armor. */
    public int getTotalArmorProtection() {
        return armor.values().stream().mapToInt(Armor::getProtection).sum();
    }

    /** @return remaining empty weapon slots (0–2). */
    public int amountOfEmptyWeaponSlots() {
        if (weapons.isEmpty()) return 2;
        if (weapons.size() == 1) return weapons.get(0).isTwoHanded() ? 0 : 1;
        return 0;
    }

    /** @return remaining empty armor slots (0–5). */
    public int amountOfEmptyArmorSlots() {
        return (int) ARMOR_SLOTS.stream().filter(slot -> !armor.containsKey(slot)).count();
    }

    /**
     * @param weapon weapon to equip
     * @return true if equipped, false otherwise
     */
    public boolean addWeapon(final Weapon weapon) {
        if (weapon.isTwoHanded()) {
            if (!weapons.isEmpty()) return false;      // requires both slots empty
            weapons.add(weapon);
            return true;
        }

        if (weapons.size() == 2) return false;          // already full
        if (weapons.size() == 1 && weapons.get(0).isTwoHanded()) return false; // blocked by 2H
        weapons.add(weapon);
        return true;
    }

    /**
     * @param piece armor to equip
     * @return true if equipped, false if slot already taken
     */
    public boolean addArmorPiece(final Armor piece) {
        return addArmorPiece(piece.getType(), piece);
    }

    /**
     * Overload expected by tests: add armor into an explicit slot.
     * Only valid armor slots are accepted. Adding beyond the 5-slot limit is disallowed.
     *
     * @param slot  one of Chest/Feet/Hands/Head/Legs
     * @param piece armor to equip
     * @return true if equipped, false otherwise
     */
    public boolean addArmorPiece(final String slot, final Armor piece) {
        //  invalid slots
        if (!ARMOR_SLOTS.contains(slot)) return false;
        // Reject if slot already filled
        if (armor.containsKey(slot)) return false;

        armor.put(slot, piece);
        return true;
    }


    @Override
    public String toString() {
        List<String> rows = new ArrayList<>();

        for (Weapon w : weapons) {
            String row = String.format(
                    "%s | %s | %d + %d | %s + %s + %d",
                    w.getType(), w.getWield(), w.getDamage(),
                    w.getStat().getBaseValue(), w.getName(),
                    w.getStat().getStatName(), w.getStat().getBaseValue());
            rows.add(row);
        }

        for (Armor a : armor.values()) {
            String row = String.format(
                    "%s | %s | %d + %d | %s + %s + %d",
                    a.getType(), a.getMaterial(), a.getProtection(),
                    a.getStat().getBaseValue(), a.getName(),
                    a.getStat().getStatName(), a.getStat().getBaseValue());
            rows.add(row);
        }

        return String.join(System.lineSeparator(), rows);
    }
}
