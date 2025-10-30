package com.dt180g.project.characters.enemies;

import com.dt180g.project.abilities.ElementalBlast;
import com.dt180g.project.abilities.ElementalBolt;
import com.dt180g.project.abilities.WeaponAttack;
import com.dt180g.project.characters.CharacterStats;
import com.dt180g.project.support.AppConfig;

import java.util.List;

/** Enemy: Skeleton Mage.
 * @author Muntaser Ibrahim
 * */
public final class SkeletonMage extends BaseEnemy {
    private final int seq;

    public SkeletonMage(final int sequenceNumber) {
        super(AppConfig.ENEMY_SKELETON_MAGE + " " + sequenceNumber,
                new CharacterStats(AppConfig.ATTRIBUTE_VALUES_SKELETON_MAGE));
        this.seq = sequenceNumber;
        addAbilities(
                new WeaponAttack(),
                new ElementalBolt(AppConfig.ELEMENT_FIRE),
                new ElementalBolt(AppConfig.ELEMENT_ICE),
                new ElementalBolt(AppConfig.ELEMENT_AIR),
                new ElementalBlast(AppConfig.ELEMENT_FIRE),
                new ElementalBlast(AppConfig.ELEMENT_ICE),
                new ElementalBlast(AppConfig.ELEMENT_AIR)
        );
    }

    @Override
    protected List<String> getAllowedWeaponTypes() {
        return List.of(AppConfig.WEAPON_STAFF, AppConfig.WEAPON_WAND);
    }
}

