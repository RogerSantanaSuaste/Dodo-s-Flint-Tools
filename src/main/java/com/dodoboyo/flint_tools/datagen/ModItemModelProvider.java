package com.dodoboyo.flint_tools.datagen;

import com.dodoboyo.flint_tools.FlintTools;
import com.dodoboyo.flint_tools.item.ModItems;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.client.model.generators.ItemModelProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

public class ModItemModelProvider extends ItemModelProvider {
    public ModItemModelProvider(PackOutput output, ExistingFileHelper existingFileHelper) {
        super(output, FlintTools.MODID, existingFileHelper);
    }

    @Override
    protected void registerModels() {
        withExistingParent(ModItems.FlintPickaxe.getId().getPath(), mcLoc("item/handheld"))
                .texture("layer0", modLoc("item/flint_pickaxe"));
        withExistingParent(ModItems.FlintAxe.getId().getPath(), mcLoc("item/handheld"))
                .texture("layer0", modLoc("item/flint_axe"));
    }
}
