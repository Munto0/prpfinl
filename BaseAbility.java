package com.dt180g.project.abilities;

/**
 * Holds immutable metadata: name, costs, targets, magic/heal flags and an optional phrase.
 * @author Muntaser Ibrahim
 */
public abstract class BaseAbility {
    private final String name;
    private final int actionPointCost;
    private final int energyCost;
    private final int amountOfTargets;
    private final boolean isMagic;
    private final boolean isHeal;
    private final String phrase; // optional flavor text

    protected BaseAbility(final String name,
                          final int actionPointCost,
                          final int energyCost,
                          final int amountOfTargets,
                          final boolean isMagic,
                          final boolean isHeal,
                          final String phrase) {
        this.name = name;
        this.actionPointCost = actionPointCost;
        this.energyCost = energyCost;
        this.amountOfTargets = amountOfTargets;
        this.isMagic = isMagic;
        this.isHeal = isHeal;
        this.phrase = phrase;
    }

    // --- Getters ---
    public String getName() { return name; }
    public int getActionPointCost() { return actionPointCost; }
    public int getEnergyCost() { return energyCost; }
    public int getAmountOfTargets() { return amountOfTargets; }
    public boolean isMagic() { return isMagic; }
    public boolean isHeal() { return isHeal; }
    public String getPhrase() { return phrase; }

    @Override
    public String toString() {
        // name fallback
        String nm = (this.name != null && !this.name.isBlank())
                ? this.name
                : getClass().getSimpleName();

        // Magic abilities
        if (isMagic && phrase != null && !phrase.isBlank()) {
            return phrase + ": " + nm;
        }
        // Non-magic
        return nm;
    }
}
