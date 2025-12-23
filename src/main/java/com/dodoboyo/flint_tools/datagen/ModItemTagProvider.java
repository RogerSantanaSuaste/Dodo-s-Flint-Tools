package com.dodoboyo.flint_tools.datagen;

import com.dodoboyo.flint_tools.FlintTools;
import com.dodoboyo.flint_tools.item.ModItems;
import com.dodoboyo.flint_tools.utils.ModTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.ItemTagsProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.ItemTags;

import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

import javax.annotation.Nullable;
import java.util.concurrent.CompletableFuture;

public class ModItemTagProvider extends ItemTagsProvider {
    public ModItemTagProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, CompletableFuture<TagLookup<Block>> blockTags, @Nullable ExistingFileHelper existingFileHelper) {
        super(output, lookupProvider, blockTags, FlintTools.MODID, existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        tag(ItemTags.PICKAXES)
                .add(ModItems.FlintPickaxe.get());
        tag(ItemTags.AXES)
                .add(ModItems.FlintAxe.get());
        tag(ModTags.Items.TOOL_STRINGS)
                .add(Items.STRING)
                .addOptional(ResourceLocation.fromNamespaceAndPath("farmersdelight", "canvas"));
    }
}
