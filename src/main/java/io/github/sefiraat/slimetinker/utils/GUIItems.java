package io.github.sefiraat.slimetinker.utils;

import io.github.sefiraat.slimetinker.items.tinkermaterials.TinkerMaterialManager;
import io.github.thebusybiscuit.slimefun4.libraries.dough.items.CustomItemStack;
import io.github.thebusybiscuit.slimefun4.libraries.dough.skins.PlayerHead;
import io.github.thebusybiscuit.slimefun4.libraries.dough.skins.PlayerSkin;
import net.guizhanss.minecraft.slimetinker.utils.LangUtils;
import net.md_5.bungee.api.ChatColor;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;

import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public final class GUIItems {

    private GUIItems() {
        throw new IllegalStateException("Utility class");
    }

    public static final CustomItemStack MENU_BACKGROUND_INPUT = new CustomItemStack(
        Material.LIGHT_BLUE_STAINED_GLASS_PANE,
        ChatColor.BLUE + "Input",
        " "
    );

    public static final CustomItemStack MENU_BACKGROUND_OUTPUT = new CustomItemStack(
        Material.ORANGE_STAINED_GLASS_PANE,
        ChatColor.RED + "Output",
        " "
    );

    public static final CustomItemStack MENU_BACKGROUND_CAST = new CustomItemStack(
        Material.LIME_STAINED_GLASS_PANE,
        ChatColor.GREEN + "Cast/Cast Prototype",
        " "
    );

    public static final CustomItemStack MENU_PREVIEW = new CustomItemStack(
        Material.LIME_STAINED_GLASS_PANE,
        ChatColor.GREEN + "Preview",
        " "
    );

    public static final CustomItemStack MENU_BACKGROUND_PREVIEW = new CustomItemStack(
        Material.LIME_STAINED_GLASS_PANE,
        ChatColor.GREEN + "Preview",
        " "
    );

    public static final CustomItemStack MENU_MARKER_ROD = new CustomItemStack(
        Material.RED_STAINED_GLASS_PANE,
        ChatColor.RED + "Insert Rod",
        ThemeUtils.PASSIVE + "Put the rod part in the slot below"
    );


    public static final CustomItemStack MENU_MARKER_BINDER = new CustomItemStack(
        Material.RED_STAINED_GLASS_PANE,
        ChatColor.RED + "Insert Binding",
        ThemeUtils.PASSIVE + "Put the binding part in the slot below"
    );

    public static final CustomItemStack MENU_MARKER_HEAD = new CustomItemStack(
        Material.RED_STAINED_GLASS_PANE,
        ChatColor.RED + "Insert Tool/Weapon Head",
        ThemeUtils.PASSIVE + "Put the tool/weapon head part in the slot below"
    );

    public static final CustomItemStack MENU_MARKER_LINKS = new CustomItemStack(
        Material.RED_STAINED_GLASS_PANE,
        ChatColor.RED + "Insert Armor Links",
        ThemeUtils.PASSIVE + "Put the armor links part in the slot below"
    );

    public static final CustomItemStack MENU_MARKER_GAMBESON = new CustomItemStack(
        Material.RED_STAINED_GLASS_PANE,
        ChatColor.RED + "Insert Gambeson",
        ThemeUtils.PASSIVE + "Put the gambeson in the slot below"
    );


    public static final CustomItemStack MENU_MARKER_PLATES = new CustomItemStack(
        Material.RED_STAINED_GLASS_PANE,
        ChatColor.RED + "Insert Armor Plate",
        ThemeUtils.PASSIVE + "Put the armor plate in the slot below"
    );

    public static final CustomItemStack MENU_PURGE = new CustomItemStack(
        PlayerHead.getItemStack(PlayerSkin.fromBase64(SkullTextures.BUTTON_PURGE)),
        ThemeUtils.GUI_HEAD + "Clear Metal",
        "",
        ThemeUtils.PASSIVE + "Directly removes unwanted metal from the metal tank",
        "",
        ThemeUtils.CLICK_INFO + "Left Click" + ChatColor.WHITE + "Remove the top metal",
        ThemeUtils.CLICK_INFO + "Right Click" + ChatColor.WHITE + "Remove all metal"
    );

    public static final CustomItemStack MENU_ALLOY = new CustomItemStack(
        PlayerHead.getItemStack(PlayerSkin.fromBase64(SkullTextures.BUTTON_ALLOY)),
        ThemeUtils.GUI_HEAD + "Smelt Alloy",
        "",
        ThemeUtils.PASSIVE + "Mixes the liquids in the metal tank",
        ThemeUtils.PASSIVE + "to try to smelt an alloy"
    );

    public static final CustomItemStack MENU_POUR = new CustomItemStack(
        PlayerHead.getItemStack(PlayerSkin.fromBase64(SkullTextures.BUCKET_ORANGE)),
        ThemeUtils.GUI_HEAD + "Cast",
        "",
        ThemeUtils.PASSIVE + "Casts the top metal",
        ThemeUtils.PASSIVE + "The cast decides the shape of the molten metal",
        ThemeUtils.PASSIVE + "The result appears in the output slot"
    );

    public static final CustomItemStack MENU_CRAFT_WORKBENCH = new CustomItemStack(
        Material.FLETCHING_TABLE,
        ThemeUtils.GUI_HEAD + "Craft",
        "",
        ThemeUtils.CLICK_INFO + "Click here" + ChatColor.WHITE + "to craft the item"
    );

    public static final CustomItemStack MENU_CRAFT_TOOL_TABLE = new CustomItemStack(
        Material.SMITHING_TABLE,
        ThemeUtils.GUI_HEAD + "Assemble Tool/Weapon",
        "",
        ThemeUtils.PASSIVE + "Assembles three parts into a tool/weapon:",
        ThemeUtils.PASSIVE + "rod, binding, tool/weapon head",
        ThemeUtils.CLICK_INFO + "Click here" + ChatColor.WHITE + "Assemble"
    );

    public static final CustomItemStack MENU_CRAFT_ARMOUR_TABLE = new CustomItemStack(
        Material.SMITHING_TABLE,
        ThemeUtils.GUI_HEAD + "Assemble Armor",
        "",
        ThemeUtils.PASSIVE + "Assembles three parts into armor:",
        ThemeUtils.PASSIVE + "armor plate, gambeson, armor links",
        ThemeUtils.CLICK_INFO + "Click here" + ChatColor.WHITE + "Assemble"
    );

    public static final CustomItemStack MENU_CRAFT_REPAIR = new CustomItemStack(
        Material.CARTOGRAPHY_TABLE,
        ThemeUtils.GUI_HEAD + "Repair",
        "",
        ThemeUtils.PASSIVE + "Place the Tinker's gear to repair in the first slot",
        ThemeUtils.PASSIVE + "Place a repair kit matching the tool head/armor plate material in the second slot",
        ThemeUtils.CLICK_INFO + "Click here" + ChatColor.WHITE + "Repair"
    );

    public static final CustomItemStack MENU_CRAFT_MOD = new CustomItemStack(
        Material.GRINDSTONE,
        ThemeUtils.GUI_HEAD + "Install Modifier",
        "",
        ThemeUtils.PASSIVE + "Place the Tinker's gear in the first slot",
        ThemeUtils.PASSIVE + "Place the modifier to install in the second slot",
        ThemeUtils.CLICK_INFO + "Click here" + ChatColor.WHITE + "Install Modifier"
    );

    public static final CustomItemStack MENU_CRAFT_SWAP = new CustomItemStack(
        Material.LOOM,
        ThemeUtils.GUI_HEAD + "Swap Part",
        "",
        ThemeUtils.PASSIVE + "Place the Tinker's gear in the first slot",
        ThemeUtils.PASSIVE + "Place the part to swap in the second slot",
        ThemeUtils.CLICK_INFO + "Click here" + ChatColor.WHITE + "Swap Part"
    );

    @Nonnull
    public static CustomItemStack menuLavaInfo(int fillPercent, int fillAmt, int fillMax) {
        ItemStack skull;
        if (fillPercent >= 95) {
            skull = PlayerHead.getItemStack(PlayerSkin.fromBase64(SkullTextures.TANK_LAVA_5));
        } else if (fillPercent >= 75) {
            skull = PlayerHead.getItemStack(PlayerSkin.fromBase64(SkullTextures.TANK_LAVA_4));
        } else if (fillPercent >= 50) {
            skull = PlayerHead.getItemStack(PlayerSkin.fromBase64(SkullTextures.TANK_LAVA_3));
        } else if (fillPercent >= 25) {
            skull = PlayerHead.getItemStack(PlayerSkin.fromBase64(SkullTextures.TANK_LAVA_2));
        } else if (fillPercent > 0) {
            skull = PlayerHead.getItemStack(PlayerSkin.fromBase64(SkullTextures.TANK_LAVA_1));
        } else {
            skull = PlayerHead.getItemStack(PlayerSkin.fromBase64(SkullTextures.TANK_EMPTY));
        }
        List<String> meta = new ArrayList<>();
        meta.add(ThemeUtils.GUI_HEAD + "Lava Tank");
        meta.add("");
        meta.add(ThemeUtils.CLICK_INFO + "Lava: " + ChatColor.WHITE + fillAmt + " / " + fillMax);
        return new CustomItemStack(
            skull,
            meta
        );
    }

    @Nonnull
    public static CustomItemStack menuMetalInfo(int fillPercent, int fillAmt, int fillMax, @Nullable Map<String, Integer> map) {
        ItemStack skull;
        if (fillPercent >= 95) {
            skull = PlayerHead.getItemStack(PlayerSkin.fromBase64(SkullTextures.TANK_METAL_5));
        } else if (fillPercent >= 75) {
            skull = PlayerHead.getItemStack(PlayerSkin.fromBase64(SkullTextures.TANK_METAL_4));
        } else if (fillPercent >= 50) {
            skull = PlayerHead.getItemStack(PlayerSkin.fromBase64(SkullTextures.TANK_METAL_3));
        } else if (fillPercent >= 25) {
            skull = PlayerHead.getItemStack(PlayerSkin.fromBase64(SkullTextures.TANK_METAL_2));
        } else if (fillPercent > 0) {
            skull = PlayerHead.getItemStack(PlayerSkin.fromBase64(SkullTextures.TANK_METAL_1));
        } else {
            skull = PlayerHead.getItemStack(PlayerSkin.fromBase64(SkullTextures.TANK_EMPTY));
        }
        List<String> meta = new ArrayList<>();
        meta.add(ThemeUtils.GUI_HEAD + "Metal Tank");
        meta.add("");
        meta.add(ThemeUtils.CLICK_INFO + "Metal capacity: " + ChatColor.WHITE + fillAmt + " / " + fillMax);
        meta.add("");
        if (map != null) {
            for (Map.Entry<String, Integer> e : map.entrySet()) {
                String name =
                    TinkerMaterialManager.getById(e.getKey()).getColor() +
                        LangUtils.getMaterialName(e.getKey());
                String amount = e.getValue().toString();
                meta.add(ThemeUtils.CLICK_INFO + name + ": " + ChatColor.WHITE + amount + " units");
            }
        }
        meta.add("");
        meta.add(ThemeUtils.PASSIVE + "Casting starts from the" + ChatColor.BOLD + "top" + ThemeUtils.PASSIVE + "metal");
        meta.add("");
        meta.add(ThemeUtils.CLICK_INFO + "Click" + ChatColor.WHITE + "to move the top metal to the bottom");
        return new CustomItemStack(
            skull,
            meta
        );
    }
}
