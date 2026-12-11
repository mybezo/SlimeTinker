package net.guizhanss.minecraft.slimetinker.utils;

import io.github.sefiraat.slimetinker.utils.Ids;

import java.util.HashMap;
import java.util.Map;

/**
 * Contains the English display names for most {@link Ids}
 */
public class IdMap {

    private IdMap() {
        throw new IllegalStateException("Utility class");
    }

    private static final Map<String, String> idMap = new HashMap<>();

    static {
        // Vanilla + Core Sf
        idMap.put(Ids.IRON, "Iron");
        idMap.put(Ids.GOLD, "Gold");
        idMap.put(Ids.COPPER, "Copper");
        idMap.put(Ids.SILVER, "Silver");
        idMap.put(Ids.TIN, "Tin");
        idMap.put(Ids.MAGNESIUM, "Magnesium");
        idMap.put(Ids.ALUMINUM, "Aluminum");
        idMap.put(Ids.LEAD, "Lead");
        idMap.put(Ids.ZINC, "Zinc");
        idMap.put(Ids.COAL, "Coal");
        idMap.put(Ids.STEEL, "Steel");
        idMap.put(Ids.DAMASCUS_STEEL, "Damascus Steel");
        idMap.put(Ids.DURALUMIN, "Duralumin");
        idMap.put(Ids.BRONZE, "Bronze");
        idMap.put(Ids.ALUMINUM_BRONZE, "Aluminum Bronze");
        idMap.put(Ids.HARDENED_METAL, "Hardened Metal");
        idMap.put(Ids.CORINTHIAN_BRONZE, "Corinthian Bronze");
        idMap.put(Ids.SOLDER, "Solder");
        idMap.put(Ids.BILLON, "Billon");
        idMap.put(Ids.BRASS, "Brass");
        idMap.put(Ids.ALUMINUM_BRASS, "Aluminum Brass");
        idMap.put(Ids.NICKEL, "Nickel");
        idMap.put(Ids.COBALT, "Cobalt");
        idMap.put(Ids.REINFORCED_ALLOY, "Reinforced Alloy");
        idMap.put(Ids.STRING, "String");
        idMap.put(Ids.VINE, "Vine");
        idMap.put(Ids.CRIMSON_ROOTS, "Crimson Roots");
        idMap.put(Ids.WARPED_ROOTS, "Warped Roots");
        idMap.put(Ids.WEEPING_VINES, "Weeping Vines");
        idMap.put(Ids.TWISTING_VINES, "Twisting Vines");
        idMap.put(Ids.SLIME, "Slime");
        idMap.put(Ids.LEATHER, "Leather");
        idMap.put(Ids.DIAMOND, "Diamond");
        idMap.put(Ids.REDSTONE, "Redstone");
        idMap.put(Ids.REDSTONE_ALLOY, "Redstone Alloy");
        idMap.put(Ids.SILICON, "Silicon");
        idMap.put(Ids.FERROSILICON, "Ferrosilicon");
        idMap.put(Ids.BOOMERITE, "Boomer Alloy");
        idMap.put(Ids.SEFIRITE, "Sefi Alloy");
        idMap.put(Ids.LIQUID_CHRISTMAS, "Christmas Present");
        idMap.put(Ids.CRINGLEIUM, "Christmas Alloy");
        idMap.put(Ids.FLOWING_FONDNESS, "Fondness");
        idMap.put(Ids.DETAILED_DEVOTION, "Adoration");
        idMap.put(Ids.PURIFIED_PASSION, "Passion");
        idMap.put(Ids.LIQUID_LOVE, "Love");
        idMap.put(Ids.NICEINIUM, "Nice");
        idMap.put(Ids.DRACONIC, "Dragon Breath");
        idMap.put(Ids.REINFORCED_DRACONIUM, "Reinforced Dragon");

        // Mods
        idMap.put("QUARTZ", "Quartz");
        idMap.put("LAPIS_LAZULI", "Lapis Lazuli");
        idMap.put("MOD_PLATE", "Reinforced Alloy Plate");
        idMap.put("EMERALD", "Emerald");

        // Infinity Expansion (SlimefunGuguProject)
        idMap.put(Ids.VOID, "Void");
        idMap.put(Ids.INFINITY, "Infinity");
        idMap.put(Ids.FORTUNE_SINGULARITY, "Fortune Singularity");
        idMap.put(Ids.MAGIC_SINGULARITY, "Magic Singularity");
        idMap.put(Ids.EARTH_SINGULARITY, "Earth Singularity");
        idMap.put(Ids.METAL_SINGULARITY, "Metal Singularity");
        idMap.put(Ids.MAGSTEEL, "Magnet Steel");
        idMap.put(Ids.TITANIUM, "Titanium");
        idMap.put(Ids.MYTHRIL, "Mithril");
        idMap.put(Ids.ADAMANTITE, "Adamantite");
        idMap.put(Ids.MAGNONIUM, "Magnet Gold");
        idMap.put(Ids.COPPER_SINGULARITY, "Copper Singularity");
        idMap.put(Ids.ZINC_SINGULARITY, "Zinc Singularity");
        idMap.put(Ids.TIN_SINGULARITY, "Tin Singularity");
        idMap.put(Ids.ALUMINUM_SINGULARITY, "Aluminum Singularity");
        idMap.put(Ids.SILVER_SINGULARITY, "Silver Singularity");
        idMap.put(Ids.MAGNESIUM_SINGULARITY, "Magnesium Singularity");
        idMap.put(Ids.LEAD_SINGULARITY, "Lead Singularity");
        idMap.put(Ids.GOLD_SINGULARITY, "Gold Singularity");
        idMap.put(Ids.IRON_SINGULARITY, "Iron Singularity");
        idMap.put(Ids.DIAMOND_SINGULARITY, "Diamond Singularity");
        idMap.put(Ids.INFINITY_SINGULARITY, "Infinity Singularity");

        // Slimefun Warfare
        idMap.put(Ids.SLIMESTEEL, "Mild Steel");
        idMap.put(Ids.REINFORCED_SLIMESTEEL, "Reinforced Mild Steel");
        idMap.put(Ids.OSMIUM_SUPERALLOY, "Osmium Superalloy");
        idMap.put(Ids.OSMIUM, "Osmium");
        idMap.put(Ids.SEGGANESSON, "Seigenson");
        idMap.put(Ids.UNPATENTABLIUM, "Generic");

        // DynaTech
        idMap.put(Ids.STAINLESS_STEEL, "Stainless Steel");
        idMap.put(Ids.VEX_GEM, "Poltergeist Gem");
        idMap.put(Ids.STARDUST, "Stardust");
        idMap.put(Ids.GHOSTLY_ESSENCE, "Spectral Essence");
        idMap.put(Ids.TESSERACT, "Optical Material");

        // LiteXpansion
        idMap.put(Ids.RUBBER, "Rubber");
        idMap.put(Ids.REFINED_IRON, "Refined Iron");
        idMap.put(Ids.MIXED_METAL, "Alloy");
        idMap.put(Ids.ADVANCED_ALLOY, "Advanced Alloy");
        idMap.put(Ids.THORIUM, "Thorium");
        idMap.put(Ids.MAG_THOR, "Magnesium-Thorium Alloy");
        idMap.put(Ids.CARBON_MESH, "Crude Carbon Plate");
        idMap.put(Ids.SCRAP, "Scrap");
        idMap.put(Ids.IRIDIUM, "Iridium");

        // TranscEndence
        idMap.put(Ids.DAXI_STRENGTH, "Superpower Core (S)");
        idMap.put(Ids.DAXI_ABSORPTION, "Superpower Core (A)");
        idMap.put(Ids.DAXI_FORTITUDE, "Superpower Core (F)");
        idMap.put(Ids.DAXI_SATURATION, "Superpower Core (H)");
        idMap.put(Ids.DAXI_REGENERATION, "Superpower Core (R)");

        // Networks
        idMap.put(Ids.MOLTEN_PRESENCE, "Interdimensional Being");
        idMap.put(Ids.REMOTININIUM, "Ancient Remote Access");
        idMap.put(Ids.ULTIMANINIUM, "Ultimate Remote Access");
    }

    public static Map<String, String> getMap() {
        return idMap;
    }
}
