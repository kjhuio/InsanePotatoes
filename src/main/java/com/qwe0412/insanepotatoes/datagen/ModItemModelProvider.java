package com.qwe0412.insanepotatoes.datagen;

import com.qwe0412.insanepotatoes.InsanePotatoes;
import com.qwe0412.insanepotatoes.item.ModGratedItems;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.client.model.generators.ItemModelProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

public class ModItemModelProvider extends ItemModelProvider {
    public ModItemModelProvider(PackOutput output, ExistingFileHelper existingFileHelper) {
        super(output, InsanePotatoes.MODID, existingFileHelper);
    }

    @Override
    protected void registerModels() {
        // textures/item/grated_<id>.png が品種の数だけ必要
        ModGratedItems.ITEMS.getEntries().forEach(item -> basicItem(item.get()));
    }
}
