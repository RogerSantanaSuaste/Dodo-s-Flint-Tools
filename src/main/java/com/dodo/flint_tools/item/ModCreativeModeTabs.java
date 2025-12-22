package com.dodo.flint_tools.item;

import com.dodo.flint_tools.DodoBoyosFlintTools;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModCreativeModeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TAB =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, DodoBoyosFlintTools.MODID);

    public static final Supplier<CreativeModeTab> FlintTools = CREATIVE_MODE_TAB.register("dodoboyos_flinttools_tab",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(ModItems.FlintPickaxe.get()))
                    .title(Component.translatable("creativetab.dodo_flint_tools.flint_tools"))
                    .displayItems((itemDisplayParameters, output) -> {
                        output.accept(ModItems.FlintPickaxe);
                        output.accept(ModItems.FlintAxe);
                        output.accept(ModItems.FlintHoe);
                        output.accept(ModItems.FlintShovel);
                        output.accept(ModItems.FlintSword);
                    }).build());

    public static final Supplier<CreativeModeTab> CopperTools = CREATIVE_MODE_TAB.register("dodoboyos_coppertools_tab",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(ModItems.CopperPickaxe.get()))
                    .withTabsBefore(ResourceLocation.fromNamespaceAndPath(DodoBoyosFlintTools.MODID, "dodoboyos_flinttools_tab"))
                    .title(Component.translatable("creativetab.dodo_flint_tools.copper_tools"))
                    .displayItems((itemDisplayParameters, output) -> {
                        output.accept(ModItems.CopperPickaxe);
                        output.accept(ModItems.CopperAxe);
                        output.accept(ModItems.CopperHoe);
                        output.accept(ModItems.CopperShovel);
                        output.accept(ModItems.CopperSword);
                    }).build());

    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TAB.register(eventBus);
    }
}
