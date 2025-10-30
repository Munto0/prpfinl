package com.dt180g.project.gear;

import com.dt180g.project.stats.BaseStat;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * Base class for all gear types (weapons and armor).
 * @author Muntaser Ibrahim
 */
public abstract class BaseGear {
    private final String type;
    private final String name;
    private final List<String> restrictions = new ArrayList<>();

    /**
     * Construct gear from details map.
     * @param details map containing gear properties
     */
    protected BaseGear(final Map<String, String> details) {
        this.type = details.get("type");
        this.name = details.get("name");

        // Parse restrictions
        String restrictionStr = details.get("restriction");
        if (restrictionStr != null && !restrictionStr.isEmpty()) {
            // Split by comma and add each class restriction
            String[] parts = restrictionStr.split(",");
            for (String part : parts) {
                restrictions.add(part.trim());
            }
        }
    }

    /**
     * @return gear type
     */
    public String getType() {
        return type;
    }

    /**
     * @return gear name
     */
    public String getName() {
        return name;
    }

    /**
     * Check if a class can use this gear.
     * @param characterClass the character class to check
     * @return true if the class can use this gear
     */
    public boolean checkClassRestriction(final Class<?> characterClass) {
        if (restrictions.isEmpty()) {
            return true; // No restrictions means anyone can use it
        }

        String className = characterClass.getSimpleName();
        return restrictions.contains(className);
    }

    /**
     * Abstract method to get the stat bonus of this gear.
     * @return the stat bonus
     */
    public abstract BaseStat getStat();

    @Override
    public String toString() {
        return name;
    }
}