package com.qwe0412.insanepotatoes.datagen;

import com.qwe0412.insanepotatoes.InsanePotatoes;
import com.qwe0412.insanepotatoes.item.ModItems;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.client.model.generators.ItemModelProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

public class ModItemModelProvider extends ItemModelProvider {
    public ModItemModelProvider(PackOutput output, ExistingFileHelper existingFileHelper) {
        super(output, InsanePotatoes.MODID, existingFileHelper);
    }

    @Override
    protected void registerModels() {
        basicItem(ModItems.GRATED_POTATO.get());
    }
}
