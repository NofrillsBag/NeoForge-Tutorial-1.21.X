package net.bag.tutorialmod.item;

import net.bag.tutorialmod.util.ModTags;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.crafting.Ingredient;
import net.neoforged.neoforge.common.SimpleTier;

public class ModToolTiers {
    public static final Tier BISMUTH = new SimpleTier(ModTags.Blocks.INCORRECT_FOR_BISMUTH_TOOL, 1400, 4f,
            3f, 38, () -> Ingredient.of(ModItems.BISMUTH));

    public static final Tier TOPAZ = new SimpleTier(ModTags.Blocks.INCORRECT_FOR_TOPAZ_TOOL, 800, 5f,
            4f, 38, () -> Ingredient.of(ModItems.TOPAZ));

}
