package com.qwe0412.insanepotatoes.item;

import com.qwe0412.insanepotatoes.InsanePotatoes;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(InsanePotatoes.MODID);

    public static final DeferredItem<Item> GRATED_POTATO = ITEMS.register(
            "grated_potato",
            () -> new Item(
                    new Item.Properties()
                            .food(
                                    new FoodProperties.Builder()
                                        .nutrition(2)
                                        .saturationModifier(0.3f)
                                        .build()
                    )
            )
    );
}
