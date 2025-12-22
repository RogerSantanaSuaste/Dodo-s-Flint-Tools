package com.dodo.flint_tools.item;

import com.dodo.flint_tools.DodoBoyosFlintTools;
import net.minecraft.world.item.*;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(DodoBoyosFlintTools.MODID);

    //FLINT TOOLS REGISTER
    public static final DeferredItem<AxeItem> FlintAxe = ITEMS.register("flint_axe",
            () -> new AxeItem(ModToolTiers.FLINT , new Item.Properties()
                    .attributes(AxeItem.createAttributes(ModToolTiers.FLINT, 6.0f, -3.2f))));

    public static final DeferredItem<PickaxeItem> FlintPickaxe = ITEMS.register("flint_pickaxe",
            () -> new PickaxeItem(ModToolTiers.FLINT , new Item.Properties()
                    .attributes(PickaxeItem.createAttributes(ModToolTiers.FLINT, 1.0f, -2.8f))));

    public static final DeferredItem<ShovelItem> FlintShovel = ITEMS.register("flint_shovel",
            () -> new ShovelItem(ModToolTiers.FLINT , new Item.Properties()
                    .attributes(ShovelItem.createAttributes(ModToolTiers.FLINT, 1.5f, -3.0f))));

    public static final DeferredItem<SwordItem> FlintSword = ITEMS.register("flint_sword",
            () -> new SwordItem(ModToolTiers.FLINT , new Item.Properties()
                    .attributes(SwordItem.createAttributes(ModToolTiers.FLINT, 3.0f, -2.0f))));

    public static final DeferredItem<HoeItem> FlintHoe = ITEMS.register("flint_hoe",
            () -> new HoeItem(ModToolTiers.FLINT , new Item.Properties()
                    .attributes(HoeItem.createAttributes(ModToolTiers.FLINT, 0f, -3.0f))));

    //COPPER TOOLS REGISTER
    public static final DeferredItem<AxeItem> CopperAxe = ITEMS.register("copper_axe",
            () -> new AxeItem(ModToolTiers.COPPER , new Item.Properties()
                    .attributes(AxeItem.createAttributes(ModToolTiers.COPPER, 6.0f, -3.2f))));

    public static final DeferredItem<PickaxeItem> CopperPickaxe = ITEMS.register("copper_pickaxe",
            () -> new PickaxeItem(ModToolTiers.COPPER , new Item.Properties()
                    .attributes(PickaxeItem.createAttributes(ModToolTiers.COPPER, 1.0f, -2.8f))));

    public static final DeferredItem<ShovelItem> CopperShovel = ITEMS.register("copper_shovel",
            () -> new ShovelItem(ModToolTiers.COPPER , new Item.Properties()
                    .attributes(ShovelItem.createAttributes(ModToolTiers.COPPER, 1.5f, -3.0f))));

    public static final DeferredItem<SwordItem> CopperSword = ITEMS.register("copper_sword",
            () -> new SwordItem(ModToolTiers.COPPER , new Item.Properties()
                    .attributes(SwordItem.createAttributes(ModToolTiers.COPPER, 3.0f, -2.0f))));

    public static final DeferredItem<HoeItem> CopperHoe = ITEMS.register("copper_hoe",
            () -> new HoeItem(ModToolTiers.COPPER , new Item.Properties()
                    .attributes(HoeItem.createAttributes(ModToolTiers.COPPER, 0f, -3.0f))));


    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}

