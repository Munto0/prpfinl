package com.dt180g.project.stats;

/**
 * Thin subclass representing a Trait ( Vitality, Energy).
 * Delegates all logic to {@link BaseStat}.
 * @author Muntaser Ibrahim
 */
public class Trait extends BaseStat {
    /**
     * Create a Trait with name and base value.
     * @param name      display name
     * @param baseValue immutable base value
     */
    public Trait(final String name, final int baseValue) {
        super(name, baseValue);
    }
}
