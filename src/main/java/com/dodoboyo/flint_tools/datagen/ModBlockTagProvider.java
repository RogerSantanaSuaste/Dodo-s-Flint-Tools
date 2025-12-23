package com.dodoboyo.flint_tools.datagen;

import com.dodoboyo.flint_tools.FlintTools;
import com.dodoboyo.flint_tools.utils.ModTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.BlockTags;
import net.neoforged.neoforge.common.data.BlockTagsProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import org.jetbrains.annotations.NotNull;

import javax.annotation.Nullable;
import java.util.concurrent.CompletableFuture;

public class ModBlockTagProvider extends BlockTagsProvider {
    public ModBlockTagProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, @Nullable ExistingFileHelper existingFileHelper) {
        super(output, lookupProvider, FlintTools.MODID, existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.@NotNull Provider provider) {
        /* Tag for a mineable block with a tool
        tag(BlockTags.MINEABLE_WITH_PICKAXE)
                .add(ModBlocks.REPLACE_BLOCK.get())
                .add(ModBlocks.REPLACE_BLOCK.get())
                */
        tag(ModTags.Blocks.NEEDS_FLINT_TOOL)
                .addTag(BlockTags.NEEDS_STONE_TOOL);
        tag(ModTags.Blocks.INCORRECT_NEEDS_FLINT_TOOL)
                .addTag(BlockTags.IRON_ORES)
                .addTag(BlockTags.INCORRECT_FOR_STONE_TOOL);
    }
}
