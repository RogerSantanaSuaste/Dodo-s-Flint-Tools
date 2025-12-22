package com.dodo.flint_tools.datagen;

import com.dodo.flint_tools.DodoBoyosFlintTools;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.client.model.generators.BlockStateProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredItem;

public class ModBlockStateProvider extends BlockStateProvider {

    public ModBlockStateProvider(PackOutput output, ExistingFileHelper exFileHelper) {
        super(output, DodoBoyosFlintTools.MODID, exFileHelper);
    }

    @Override
    protected void registerStatesAndModels() {
        //Repeat this with every block you have with item drops
        //blockWithItem(ModBlocks.REPLACE_BLOCK);
    }

    private void blockWithItem(DeferredBlock<?> deferredBlock) {
        simpleBlockWithItem(deferredBlock.get(), cubeAll(deferredBlock.get()));
    }
}
