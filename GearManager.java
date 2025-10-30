package com.dt180g.project.gear;

import com.dt180g.project.support.IOHelper;
import com.dt180g.project.support.Randomizer;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Eager singleton that loads gear from JSON resources and serves queries.
 * @author Muntaser Ibrahim
 */
public final class GearManager {
    /** Singleton instance. */
    public static final GearManager INSTANCE = new GearManager();

    private static final String WEAPONS_FILE = "gear_weapons.json";
    private static final String ARMOR_FILE = "gear_armor.json";

    private final Map<String, List<Weapon>> weaponsByType;
    private final Map<String, List<Armor>> armorByType;

    private GearManager() {
        // Load weapons
        List<Map<String, String>> weaponRows = IOHelper.readFromFile(WEAPONS_FILE);
        List<Weapon> allWeapons = weaponRows.stream().map(Weapon::new).toList();
        weaponsByType = allWeapons.stream().collect(Collectors.groupingBy(Weapon::getType));

        // Load armor
        List<Map<String, String>> armorRows = IOHelper.readFromFile(ARMOR_FILE);
        List<Armor> allArmor = armorRows.stream().map(Armor::new).toList();
        armorByType = allArmor.stream().collect(Collectors.groupingBy(Armor::getType));
    }

    /* Armor retrieval  */

    /** @return map of armor pieces grouped by armor type. */
    public Map<String, List<Armor>> getAllMappedArmorPieces() { return armorByType; }

    /**
     * @param classRestriction hero class
     * @return flat list across all armor types
     */
    public List<Armor> getAllArmorForRestriction(final Class<?> classRestriction) {
        return armorByType.values().stream()
                .flatMap(List::stream)
                .filter(a -> a.checkClassRestriction(classRestriction))
                .collect(Collectors.toList());
    }

    /**
     * Get a random armor piece of a given type that matches class restriction.
     * @param armorType armor slot type (e.g., "Chest")
     * @param classRestriction hero class
     * @return random matching armor
     */
    public Armor getRandomArmorOfType(final String armorType, final Class<?> classRestriction) {
        List<Armor> list = new ArrayList<>(armorByType.getOrDefault(armorType, List.of()));
        List<Armor> filtered = list.stream()
                .filter(a -> a.checkClassRestriction(classRestriction))
                .collect(Collectors.toList());
        List<Armor> source = filtered.isEmpty() ? list : filtered; // fallback just in case
        int idx = Randomizer.INSTANCE.getRandomValue(source.size() - 1);
        return source.get(idx);
    }

    /* Weapon retrieval */

    /** @return map of weapons grouped by weapon type. */
    public Map<String, List<Weapon>> getAllMappedWeapons() { return weaponsByType; }

    /**
     * Get all weapons of a specific type.
     * @param weaponType e.g., "Sword", "Bow"
     * @return list of weapons
     */
    public List<Weapon> getWeaponsOfType(final String weaponType) {
        return new ArrayList<>(weaponsByType.getOrDefault(weaponType, List.of()));
    }

    /**
     * @param classRestriction hero class
     * @return random matching weapon
     */
    public Weapon getRandomWeapon(final Class<?> classRestriction) {
        List<Weapon> candidates = weaponsByType.values().stream()
                .flatMap(List::stream)
                .filter(w -> w.checkClassRestriction(classRestriction))
                .toList();
        int idx = Randomizer.INSTANCE.getRandomValue(candidates.size() - 1);
        return candidates.get(idx);
    }

    /**
     * Get a random weapon of a specific type.
     * @param weaponType e.g., "Sword"
     * @return random weapon of that type
     */
    public Weapon getRandomWeapon(final String weaponType) {
        List<Weapon> list = getWeaponsOfType(weaponType);
        int idx = Randomizer.INSTANCE.getRandomValue(list.size() - 1);
        return list.get(idx);
    }

    /**
     * @param weaponTypes list of types ("Sword","Bow")
     * @return random weapon of one of the types
     */
    public Weapon getRandomWeapon(final List<String> weaponTypes) {
        List<Weapon> candidates = weaponTypes.stream()
                .flatMap(t -> weaponsByType.getOrDefault(t, List.of()).stream())
                .toList();
        int idx = Randomizer.INSTANCE.getRandomValue(candidates.size() - 1);
        return candidates.get(idx);
    }

    /**
     * Get a random one-handed weapon for a class.
     * @param classRestriction hero class
     * @return random one-handed weapon
     */
    public Weapon getRandomOneHandedWeapon(final Class<?> classRestriction) {
        List<Weapon> candidates = weaponsByType.values().stream()
                .flatMap(List::stream)
                .filter(w -> !w.isTwoHanded() && w.checkClassRestriction(classRestriction))
                .toList();
        int idx = Randomizer.INSTANCE.getRandomValue(candidates.size() - 1);
        return candidates.get(idx);
    }

    /**
     * Get a random one-handed weapon of a specific type
     * @param weaponType "Sword"
     * @return random one-handed weapon of that type
     */
    public Weapon getRandomOneHandedWeapon(final String weaponType) {
        List<Weapon> list = getWeaponsOfType(weaponType).stream()
                .filter(w -> !w.isTwoHanded())
                .toList();
        int idx = Randomizer.INSTANCE.getRandomValue(list.size() - 1);
        return list.get(idx);
    }

    /**
     * @param weaponTypes types to include
     * @return random one-handed weapon
     */
    public Weapon getRandomOneHandedWeapon(final List<String> weaponTypes) {
        List<Weapon> candidates = weaponTypes.stream()
                .flatMap(t -> weaponsByType.getOrDefault(t, List.of()).stream())
                .filter(w -> !w.isTwoHanded())
                .toList();
        int idx = Randomizer.INSTANCE.getRandomValue(candidates.size() - 1);
        return candidates.get(idx);
    }
}
