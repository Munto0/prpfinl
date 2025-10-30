package com.dt180g.project.characters.heroes;

import com.dt180g.project.abilities.FocusedShot;
import com.dt180g.project.abilities.SprayOfArrows;
import com.dt180g.project.support.AppConfig;



/** Ranger hero: excels at ranged single-target and group attacks.
 * @author Muntaser Ibrahim
 * */
public final class Ranger extends BaseHero {
    public Ranger(final String firstName) {
        super(firstName, AppConfig.HERO_RANGER, AppConfig.ATTRIBUTE_VALUES_RANGER_HERO);
        addHeroAbilities(new FocusedShot(), new SprayOfArrows());
    }
}
