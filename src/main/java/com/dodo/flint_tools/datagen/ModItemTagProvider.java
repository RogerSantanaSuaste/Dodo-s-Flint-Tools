package com.dodo.flint_tools.datagen;

import com.dodo.flint_tools.DodoBoyosFlintTools;
import com.dodo.flint_tools.item.ModItems;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.ItemTagsProvider;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.level.block.Block;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import org.jetbrains.annotations.Nullable;

import java.util.concurrent.CompletableFuture;

public class ModItemTagProvider extends ItemTagsProvider {


    public ModItemTagProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, CompletableFuture<TagLookup<Block>> blockTags, @Nullable ExistingFileHelper existingFileHelper) {
        super(output, lookupProvider, blockTags, DodoBoyosFlintTools.MODID, existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        tag(ItemTags.SWORDS)
                .add(ModItems.CopperSword.get())
                .add(ModItems.FlintSword.get());
        tag(ItemTags.PICKAXES)
                .add(ModItems.CopperPickaxe.get())
                .add(ModItems.FlintPickaxe.get());
        tag(ItemTags.AXES)
                .add(ModItems.CopperAxe.get())
                .add(ModItems.FlintAxe.get());
        tag(ItemTags.SHOVELS)
                .add(ModItems.CopperShovel.get())
                .add(ModItems.FlintShovel.get());

        tag(ItemTags.HOES)
                .add(ModItems.CopperHoe.get())
                .add(ModItems.FlintHoe.get());
    }
}
