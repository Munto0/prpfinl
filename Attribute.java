package com.dt180g.project.stats;

/**
 * Thin subclass representing an Attribute.
 * Delegates all logic to {@link BaseStat}.
 * @author Muntaser Ibrahim
 */
public class Attribute extends BaseStat {
    /**
     * Create an Attribute with name and base value.
     * @param name      display name
     * @param baseValue immutable base value
     */
    public Attribute(final String name, final int baseValue) {
        super(name, baseValue);
    }
}
