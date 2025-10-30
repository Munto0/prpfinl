package com.dt180g.project.characters.enemies;

import com.dt180g.project.abilities.FocusedShot;
import com.dt180g.project.abilities.SprayOfArrows;
import com.dt180g.project.abilities.WeaponAttack;
import com.dt180g.project.characters.CharacterStats;
import com.dt180g.project.support.AppConfig;

import java.util.List;

/** Enemy: Skeleton Archer.
 * @author Muntaser Ibrahim
 * */
public final class SkeletonArcher extends BaseEnemy {
    private final int seq;

    public SkeletonArcher(final int sequenceNumber) {
        super(AppConfig.ENEMY_SKELETON_ARCHER + " " + sequenceNumber,
                new CharacterStats(AppConfig.ATTRIBUTE_VALUES_SKELETON_ARCHER));
        this.seq = sequenceNumber;
        addAbilities(new WeaponAttack(), new FocusedShot(), new SprayOfArrows());
    }

    @Override
    protected List<String> getAllowedWeaponTypes() {
        return List.of(AppConfig.WEAPON_BOW, AppConfig.WEAPON_CROSSBOW);
    }
}

