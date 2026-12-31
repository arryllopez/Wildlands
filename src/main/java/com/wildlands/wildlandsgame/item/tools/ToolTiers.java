package com.wildlands.wildlandsgame.item.tools;

import com.wildlands.wildlandsgame.item.util.ModTags;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.crafting.Ingredient;
import net.neoforged.neoforge.common.SimpleTier;
import net.neoforged.neoforge.common.Tags;

public class ToolTiers {

    public static final Tier FLINT_TIER = new SimpleTier(
            ModTags.Blocks.INCORRECT_FOR_FLINT_TOOL,
            200,
            5f,
            1.5f,
            20,
            () -> Ingredient.of(Items.FLINT)
    );
}
