package com.dt180g.project.characters.enemies;

import com.dt180g.project.characters.BaseCharacter;
import com.dt180g.project.characters.CharacterEquipment;
import com.dt180g.project.characters.CharacterStats;
import com.dt180g.project.gear.GearManager;
import com.dt180g.project.gear.Weapon;

import java.util.List;

/**
 * Base type for all enemy characters.
 * @author Muntaser Ibrahim
 */
public abstract class BaseEnemy extends BaseCharacter {

    protected BaseEnemy(final String name, final CharacterStats stats) {
        super(name, false, stats, new CharacterEquipment());
        equipWeapons();
    }

    /** Enemies act against heroes. */
    @Override
    public void doTurn() {
        logTurnStart();
        executeActions(false);
    }

    /* equipment helper */

    /**
     * Subclasses must provide allowed weapon types (e.g., "Sword","Shield").
     * Enemies ignore class restrictions from gear JSON.
     * @return list of weapon type names
     */
    protected abstract List<String> getAllowedWeaponTypes();

    private void applyGearBonus(final Weapon w) {
        getCharacterStats().adjustStatic(w.getStat().getStatName(), w.getStat().getBaseValue());
    }

    private void equipWeapons() {
        CharacterEquipment eq = getCharacterEquipment();
        List<String> types = getAllowedWeaponTypes();

        //  a single two-handed weapon if possible
        int tries = 24;
        while (tries-- > 0 && eq.amountOfEmptyWeaponSlots() == 2) {
            Weapon w = GearManager.INSTANCE.getRandomWeapon(types);
            if (w.isTwoHanded() && eq.addWeapon(w)) {
                applyGearBonus(w);
                return;
            } else if (!w.isTwoHanded() && eq.addWeapon(w)) {
                applyGearBonus(w);
                break; // first one-handed equipped
            }
        }

        // a second one-handed weapon
        tries = 24;
        while (tries-- > 0 && eq.amountOfEmptyWeaponSlots() > 0) {
            Weapon w = GearManager.INSTANCE.getRandomOneHandedWeapon(types);
            if (eq.addWeapon(w)) {
                applyGearBonus(w);
            }
        }
    }
}
