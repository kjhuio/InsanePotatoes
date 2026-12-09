package com.qwe0412.insanepotatoes.item;

import com.qwe0412.insanepotatoes.InsanePotatoes;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModCreativeModeTabs {
    public static final DeferredRegister<CreativeModeTab> TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, InsanePotatoes.MODID);

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> INSANE_POTATOES = TABS.register(
            "insane_potatoes",
            () -> CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup.insane_potatoes"))
                    .icon(() -> new ItemStack(ModGratedItems.GRATED.get(PotatoVariety.POTATO).get()))
                    .displayItems((parameters, output) ->
                            // ModGratedItems.ITEMS は登録順（＝ティア順）に並ぶ
                            ModGratedItems.ITEMS.getEntries().forEach(item -> output.accept(item.get()))
                    )
                    .build()
    );

    public static void register(IEventBus eventBus) {
        TABS.register(eventBus);
    }
}
