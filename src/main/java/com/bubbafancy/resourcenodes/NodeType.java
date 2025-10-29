package com.bubbafancy.resourcenodes;

import org.bukkit.Material;
import java.util.HashMap;
import java.util.Map;

public enum NodeType {
    STONE("STONE", Material.COBBLESTONE, "STONE"),
    WOOD("WOOD", Material.OAK_LOG, "WOOD"),
    COAL("COAL", Material.COAL_ORE, "COAL"),
    IRON("IRON", Material.IRON_ORE, "IRON"),
    GOLD("GOLD", Material.GOLD_ORE, "GOLD"),
    DIAMOND("DIAMOND", Material.DIAMOND_ORE, "DIAMOND"),
    EMERALD("EMERALD", Material.EMERALD_ORE, "EMERALD");

    private final String key;
    private final Material generatedMaterial;
    private final String permissionSuffix;

    NodeType(String key, Material generatedMaterial, String permissionSuffix) {
        this.key = key;
        this.generatedMaterial = generatedMaterial;
        this.permissionSuffix = permissionSuffix.toLowerCase();
    }

    public Material getGeneratedMaterial() {
        return generatedMaterial;
    }

    public String getKey() {
        return key;
    }

    public String getPlacePermission() {
        return "resource.node.place." + permissionSuffix;
    }

    public String getBreakPermission() {
        return "resource.node.break." + permissionSuffix;
    }

    private static final Map<String, NodeType> BY_KEY = new HashMap<>();
    static {
        for (NodeType t : values()) BY_KEY.put(t.key.toUpperCase(), t);
    }

    public static NodeType from(String s) {
        if (s == null) return null;
        return BY_KEY.get(s.toUpperCase());
    }
}
