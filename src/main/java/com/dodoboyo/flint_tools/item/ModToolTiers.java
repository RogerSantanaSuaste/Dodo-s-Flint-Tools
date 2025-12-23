package com.dodoboyo.flint_tools.item;

import net.minecraft.world.item.Items;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.crafting.Ingredient;
import net.neoforged.neoforge.common.SimpleTier;
import com.dodoboyo.flint_tools.utils.ModTags;

public class ModToolTiers {
    public static final Tier FLINT = new SimpleTier(ModTags.Blocks.INCORRECT_NEEDS_FLINT_TOOL,
            69,3.0f,1.2f,10, () -> Ingredient.of(Items.FLINT));
}