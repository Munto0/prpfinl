package com.dt180g.project.characters.heroes;

import com.dt180g.project.abilities.BaseAbility;
import com.dt180g.project.abilities.WeaponAttack;
import com.dt180g.project.characters.BaseCharacter;
import com.dt180g.project.characters.CharacterEquipment;
import com.dt180g.project.characters.CharacterStats;
import com.dt180g.project.gear.Armor;
import com.dt180g.project.gear.GearManager;
import com.dt180g.project.gear.Weapon;
import com.dt180g.project.support.ActivityLogger;


import java.util.ArrayList;
import java.util.List;

/**
 * Common base for all hero archetypes.
 * @author Muntaser Ibrahim
 */
public abstract class BaseHero extends BaseCharacter {

    protected BaseHero(final String firstName, final String heroTypeName, final List<Integer> attributeValues) {
        super(firstName + " The " + heroTypeName, true,
                new CharacterStats(attributeValues),
                new CharacterEquipment());

        autoEquipWeapons();
        autoEquipArmor();

        // All the heroes can perform basic weapon attack
        addAbilities(new WeaponAttack());
    }

    /** Resets HP/AP/Energy between dungeon levels. */
    public void resetHeroStats() {
        resetPoolsToBase();
    }

    /** Default hero turn: log header and attack enemies. */
    @Override
    public void doTurn() {
        ActivityLogger.INSTANCE.logRoundInfo(getTurnInformation());
        executeActions(true);
    }

    /*  Auto-equip helpers */

    private void applyGearBonus(final Weapon w) {
        getCharacterStats().adjustStatic(w.getStat().getStatName(), w.getStat().getBaseValue());
    }
    private void applyGearBonus(final Armor a) {
        getCharacterStats().adjustStatic(a.getStat().getStatName(), a.getStat().getBaseValue());
    }

    private void autoEquipWeapons() {
        CharacterEquipment eq = getCharacterEquipment();
        Class<?> clazz = this.getClass();


        // If first pick is two-handed otherwise try to add another one-handed.
        while (eq.amountOfEmptyWeaponSlots() > 0) {
            Weapon w = (eq.amountOfEmptyWeaponSlots() == 2)
                    ? GearManager.INSTANCE.getRandomWeapon(clazz)
                    : GearManager.INSTANCE.getRandomOneHandedWeapon(clazz);

            if (eq.addWeapon(w)) {
                applyGearBonus(w);
                if (w.isTwoHanded()) {
                    break;
                }
            }
        }
    }

    private void autoEquipArmor() {
        CharacterEquipment eq = getCharacterEquipment();
        Class<?> clazz = this.getClass();

        // one piece in each armor slot
        List<String> slots = new ArrayList<>(GearManager.INSTANCE.getAllMappedArmorPieces().keySet());
        for (String slot : slots) {
            Armor piece = GearManager.INSTANCE.getRandomArmorOfType(slot, clazz);
            if (eq.addArmorPiece(piece)) {
                applyGearBonus(piece);
            }
        }
    }

    /** register their special abilities. */
    protected void addHeroAbilities(final BaseAbility... abilities) {
        addAbilities(abilities);
    }
}
