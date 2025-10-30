package com.dt180g.project.characters.heroes;

import com.dt180g.project.abilities.FocusedHeal;
import com.dt180g.project.abilities.GroupHeal;
import com.dt180g.project.support.AppConfig;

/** Cleric hero specializes in healing allies.
 * @author Muntaser Ibrahim
 * */
public final class Cleric extends BaseHero {
    public Cleric(final String firstName) {
        super(firstName, AppConfig.HERO_CLERIC, AppConfig.ATTRIBUTE_VALUES_CLERIC_HERO);
        addHeroAbilities(new FocusedHeal(), new GroupHeal());
    }
}

