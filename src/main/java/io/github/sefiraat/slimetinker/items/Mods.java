package io.github.sefiraat.slimetinker.items;

import io.github.sefiraat.slimetinker.SlimeTinker;
import io.github.sefiraat.slimetinker.itemgroups.ItemGroups;
import io.github.sefiraat.slimetinker.items.workstations.modificationstation.DummyModificationStation;
import io.github.sefiraat.slimetinker.utils.ThemeUtils;
import io.github.sefiraat.slimetinker.utils.enums.ThemeItemType;
import io.github.thebusybiscuit.slimefun4.api.items.SlimefunItemStack;
import io.github.thebusybiscuit.slimefun4.implementation.items.blocks.UnplaceableBlock;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;

public final class Mods {

    private Mods() {
        throw new UnsupportedOperationException("Utility Class");
    }

    public static final SlimefunItemStack MOD_REDSTONE_DUMMY = ThemeUtils.themedItemStack(
        "MOD_REDSTONE_DUMMY",
        Material.REDSTONE,
        ThemeItemType.MOD,
        "Modifier: Redstone",
        ThemeUtils.PASSIVE + "Applicable to: Tools/Weapons",
        "",
        ThemeUtils.PASSIVE + "While holding the item,",
        ThemeUtils.PASSIVE + "you gain Haste matching the modifier level"
    );

    public static final SlimefunItemStack MOD_LAPIS_DUMMY = ThemeUtils.themedItemStack(
        "MOD_LAPIS_DUMMY",
        Material.LAPIS_LAZULI,
        ThemeItemType.MOD,
        "Modifier: Lapis Lazuli",
        ThemeUtils.PASSIVE + "Applicable to: Tools/Weapons",
        "",
        ThemeUtils.PASSIVE + "While holding the item,",
        ThemeUtils.PASSIVE + "grants an effect equal to Fortune or Looting",
        ThemeUtils.PASSIVE + "Each installed modifier adds 10% to the effect"
    );

    public static final SlimefunItemStack MOD_QUARTZ_DUMMY = ThemeUtils.themedItemStack(
        "MOD_QUARTZ_DUMMY",
        Material.QUARTZ,
        ThemeItemType.MOD,
        "Modifier: Quartz",
        ThemeUtils.PASSIVE + "Applicable to: Tools/Weapons",
        "",
        ThemeUtils.PASSIVE + "While holding the item,",
        ThemeUtils.PASSIVE + "Increases the damage of the tool/weapon",
        ThemeUtils.PASSIVE + "Each installed modifier adds 20% to the effect"
    );

    public static final SlimefunItemStack MOD_DIAMOND_DUMMY = ThemeUtils.themedItemStack(
        "MOD_DIAMOND_DUMMY",
        Material.DIAMOND,
        ThemeItemType.MOD,
        "Modifier: Diamond",
        ThemeUtils.PASSIVE + "Applicable to: Tools/Weapons",
        "",
        ThemeUtils.PASSIVE + "While holding the item,",
        ThemeUtils.PASSIVE + "Has a chance to reflect damage when attacked",
        ThemeUtils.PASSIVE + "Each installed modifier adds 10% to the effect"
    );

    public static final SlimefunItemStack MOD_EMERALD_DUMMY = ThemeUtils.themedItemStack(
        "MOD_EMERALD_DUMMY",
        Material.EMERALD,
        ThemeItemType.MOD,
        "Modifier: Emerald",
        ThemeUtils.PASSIVE + "Applicable to: Tools/Weapons",
        "",
        ThemeUtils.PASSIVE + "Grants bonus experience every time the item is used",
        ThemeUtils.PASSIVE + "Each installed modifier adds 1 bonus tool experience or 10% bonus weapon experience"
    );


    public static final SlimefunItemStack MOD_PLATE_DUMMY = ThemeUtils.themedItemStack(
        "MOD_PLATE_DUMMY",
        Material.OBSIDIAN,
        ThemeItemType.MOD,
        "Modifier: Reinforced Alloy Plate",
        ThemeUtils.PASSIVE + "Applicable to: Tools/Weapons/Armor",
        "",
        ThemeUtils.PASSIVE + "Each installed modifier adds a 10% chance of not using durability",
        ThemeUtils.PASSIVE + "Items with 10 modifiers installed cannot be broken"
    );


    public static void set(SlimeTinker p) {
        // Dummies for the recipe book
        new UnplaceableBlock(ItemGroups.MODIFICATIONS, MOD_REDSTONE_DUMMY, DummyModificationStation.TYPE, new ItemStack[9]).register(p);
        new UnplaceableBlock(ItemGroups.MODIFICATIONS, MOD_LAPIS_DUMMY, DummyModificationStation.TYPE, new ItemStack[9]).register(p);
        new UnplaceableBlock(ItemGroups.MODIFICATIONS, MOD_QUARTZ_DUMMY, DummyModificationStation.TYPE, new ItemStack[9]).register(p);
        new UnplaceableBlock(ItemGroups.MODIFICATIONS, MOD_DIAMOND_DUMMY, DummyModificationStation.TYPE, new ItemStack[9]).register(p);
        new UnplaceableBlock(ItemGroups.MODIFICATIONS, MOD_EMERALD_DUMMY, DummyModificationStation.TYPE, new ItemStack[9]).register(p);
        new UnplaceableBlock(ItemGroups.MODIFICATIONS, MOD_PLATE_DUMMY, DummyModificationStation.TYPE, new ItemStack[9]).register(p);
    }
}
