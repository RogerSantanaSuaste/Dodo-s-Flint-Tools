package com.dodoboyo.flint_tools.utils;

import com.dodoboyo.flint_tools.FlintTools;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

public class ModTags {
    public static class Blocks {
        public static final TagKey<Block> NEEDS_FLINT_TOOL = createTag("needs_flint_tool");
        public static final TagKey<Block> INCORRECT_NEEDS_FLINT_TOOL = createTag("incorrect_needs_flint_tool");

        private static TagKey<net.minecraft.world.level.block.Block> createTag(String name) {
            return BlockTags.create(ResourceLocation.fromNamespaceAndPath(FlintTools.MODID, name));
        }
    }
    public static class Items {
        public static final TagKey<Item> TOOL_STRINGS = createTag("tool_strings");

        private static TagKey<Item> createTag(String name) {
            return ItemTags.create(ResourceLocation.fromNamespaceAndPath(FlintTools.MODID, name));
        }
    }

}
