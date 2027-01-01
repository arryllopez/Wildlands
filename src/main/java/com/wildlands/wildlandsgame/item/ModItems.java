package com.wildlands.wildlandsgame.item;

import com.wildlands.wildlandsgame.Wildlands;
import com.wildlands.wildlandsgame.item.tools.ToolTiers;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import com.wildlands.wildlandsgame.item.tools.hatchet.HatchetItem;

public class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(Wildlands.MOD_ID);

    public static final DeferredItem<HatchetItem> FLINT_HATCHET = ITEMS.register("flint_hatchet", () ->
            new HatchetItem(
                    ToolTiers.FLINT_TIER,
                    new Item.Properties()
                            .rarity(Rarity.COMMON)
                            .stacksTo(1)
                            .durability(45)
            )
    );

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }

}
