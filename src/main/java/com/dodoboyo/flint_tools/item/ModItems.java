package com.dodoboyo.flint_tools.item;

import com.dodoboyo.flint_tools.FlintTools;
import net.minecraft.world.item.AxeItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.PickaxeItem;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(FlintTools.MODID);

    // Registering FlINT_TOOLS
    public static final DeferredItem<AxeItem> FlintAxe = ITEMS.register("flint_axe",
            () -> new AxeItem(ModToolTiers.FLINT, new Item.Properties()
                    .attributes(AxeItem.createAttributes(ModToolTiers.FLINT, 6.0f,-3.2f))));
    public static final DeferredItem<PickaxeItem> FlintPickaxe = ITEMS.register("flint_pickaxe",
            () -> new PickaxeItem(ModToolTiers.FLINT, new Item.Properties()
                    .attributes(PickaxeItem.createAttributes(ModToolTiers.FLINT,1.0f,-2.8f))));
    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
