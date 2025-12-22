package com.dodo.flint_tools.item;

import com.dodo.flint_tools.util.ModTags;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.crafting.Ingredient;
import net.neoforged.neoforge.common.SimpleTier;

public class ModToolTiers {
    public static  final Tier FLINT = new SimpleTier(ModTags.Blocks.INCORRECT_NEEDS_FLINT_TOOL,
            69, 3.0f, 1.2f, 10, () -> Ingredient.of(Items.FLINT));
    public static final Tier COPPER = new SimpleTier(ModTags.Blocks.INCORRECT_NEEDS_COPPER_TOOL,
            172, 5.0f, 1.8f, 15, () -> Ingredient.of(Items.COPPER_INGOT));
}
