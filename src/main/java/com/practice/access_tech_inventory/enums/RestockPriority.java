package com.practice.access_tech_inventory.enums;

public enum RestockPriority {

    CRITICAL("Critical", 1),
    HIGH("High", 2),
    MEDIUM("Medium", 3),
    LOW("Low", 4),
    NONE("None", 5);

    private final String displayName;
    private final int level;

    RestockPriority(String displayName, int level) {
        this.displayName = displayName;
        this.level = level;
    }

    public String getDisplayName() {
        return displayName;
    }

    public int getLevel() {
        return level;
    }

}