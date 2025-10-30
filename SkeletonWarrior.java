package com.dt180g.project.characters.enemies;

import com.dt180g.project.abilities.HeavyAttack;
import com.dt180g.project.abilities.WeaponAttack;
import com.dt180g.project.abilities.Whirlwind;
import com.dt180g.project.characters.CharacterStats;
import com.dt180g.project.support.AppConfig;

import java.util.List;

/** Enemy: Skeleton Warrior.
 * @author Muntaser Ibrahim
 * */
public final class SkeletonWarrior extends BaseEnemy {
    private final int seq;

    public SkeletonWarrior(final int sequenceNumber) {
        super(AppConfig.ENEMY_SKELETON_WARRIOR + " " + sequenceNumber,
                new CharacterStats(AppConfig.ATTRIBUTE_VALUES_SKELETON_WARRIOR));
        this.seq = sequenceNumber;
        addAbilities(new WeaponAttack(), new HeavyAttack(), new Whirlwind());
    }

    @Override
    protected List<String> getAllowedWeaponTypes() {
        return List.of(AppConfig.WEAPON_AXE, AppConfig.WEAPON_SWORD, AppConfig.WEAPON_SHIELD);
    }
}

