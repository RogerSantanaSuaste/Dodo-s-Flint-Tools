package com.dodo.flint_tools.datagen;

import com.dodo.flint_tools.DodoBoyosFlintTools;
import com.dodo.flint_tools.item.ModItems;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.client.model.generators.ItemModelProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

public class ModItemModelProvider extends ItemModelProvider {
    public ModItemModelProvider(PackOutput output, ExistingFileHelper existingFileHelper) {
        super(output, DodoBoyosFlintTools.MODID, existingFileHelper);

    }

    @Override
    protected void registerModels() {
        basicItem(ModItems.FlintPickaxe.get());
        basicItem(ModItems.FlintAxe.get());
        basicItem(ModItems.FlintHoe.get());
        basicItem(ModItems.FlintShovel.get());
        basicItem(ModItems.FlintSword.get());

        basicItem(ModItems.CopperPickaxe.get());
        basicItem(ModItems.CopperAxe.get());
        basicItem(ModItems.CopperHoe.get());
        basicItem(ModItems.CopperShovel.get());
        basicItem(ModItems.CopperSword.get());
    }
}
