package com.dodoboyo.flint_tools.item;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModCreativeModeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MOD_TAB =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, com.dodoboyo.flint_tools.FlintTools.MODID);
    public static final Supplier<CreativeModeTab> FlintTools = CREATIVE_MOD_TAB.register("dodoboyo_flinttools_tab",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(ModItems.FlintPickaxe.get()))
                    .title(Component.translatable("creativetab.dodoboyo_flint_tools.flint_tools"))
                    .displayItems((itemDisplayParameters, output) -> {
                        output.accept(ModItems.FlintPickaxe);
                        output.accept(ModItems.FlintAxe);
                    }).build());
    public static void register(IEventBus eventBus) {
        CREATIVE_MOD_TAB.register(eventBus);
    }
}
