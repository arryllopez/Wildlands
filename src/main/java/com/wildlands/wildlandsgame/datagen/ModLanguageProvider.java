package com.wildlands.wildlandsgame.datagen;

import com.wildlands.wildlandsgame.Wildlands;
import com.wildlands.wildlandsgame.item.ModItems;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.LanguageProvider;

public class ModLanguageProvider extends LanguageProvider {
    public ModLanguageProvider(PackOutput output) {
        super(output, Wildlands.MOD_ID, "en_us");
    }

    @Override
    protected void addTranslations() {
        add("itemGroup.wildlands", "Example Mod Tab");
        add("block.wildlands.example_block", "Example Block");
        add("item.wildlands.example_item", "Example Item");

        add("wildlands.configuration.title", "Wildlands Configs");
        add("wildlands.configuration.section.wildlands.common.toml", "Wildlands Configs");
        add("wildlands.configuration.section.wildlands.common.toml.title", "Wildlands Configs");
        add("wildlands.configuration.items", "Item List");
        add("wildlands.configuration.logDirtBlock", "Log Dirt Block");
        add("wildlands.configuration.magicNumberIntroduction", "Magic Number Text");
        add("wildlands.configuration.magicNumber", "Magic Number");

        addItem(ModItems.FLINT_HATCHET, "Flint Hatchet");
    }
}