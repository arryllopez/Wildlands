package com.wildlands.wildlandsgame.item.util;

import com.wildlands.wildlandsgame.Wildlands;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;

public class ModTags {

    public static class Blocks {
        public static final TagKey<Block> INCORRECT_FOR_FLINT_TOOL  = createTag("incorrect_for_flint_tool");
//        public static final TagKey<Block> INCORRECT_FOR_BRONZE_TOOL = createTag("incorrect_for_bronze_tool");

        private static TagKey<Block> createTag(String name) {
            return BlockTags.create(ResourceLocation.fromNamespaceAndPath(Wildlands.MOD_ID, name));
        }
    }

    public static class Items {
//        public static final TagKey<Item>
    }


}
