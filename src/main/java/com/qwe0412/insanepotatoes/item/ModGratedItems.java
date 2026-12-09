package com.qwe0412.insanepotatoes.item;

import com.qwe0412.insanepotatoes.InsanePotatoes;
import net.minecraft.ChatFormatting;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.EnumMap;
import java.util.Map;

public class ModGratedItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(InsanePotatoes.MODID);

    /** 品種 → おろしアイテム。EnumMap なので enum の宣言順（＝ティア順）で並ぶ。 */
    public static final Map<PotatoVariety, DeferredItem<Item>> GRATED = new EnumMap<>(PotatoVariety.class);

    private static final ChatFormatting[] RAINBOW = {
            ChatFormatting.RED, ChatFormatting.GOLD, ChatFormatting.YELLOW,
            ChatFormatting.GREEN, ChatFormatting.AQUA, ChatFormatting.BLUE,
            ChatFormatting.LIGHT_PURPLE
    };

    static {
        for (PotatoVariety variety : PotatoVariety.values()) {
            GRATED.put(variety, grated(variety));
        }
    }

    private static DeferredItem<Item> grated(PotatoVariety variety) {
        return ITEMS.register(
                "grated_" + variety.id,
                () -> new Item(
                        new Item.Properties()
                                .food(
                                        new FoodProperties.Builder()
                                                .nutrition(2)
                                                .saturationModifier(0.3f)
                                                .build()
                                )
                                .component(DataComponents.ITEM_NAME, gratedName(variety))
                )
        );
    }

    private static Component gratedName(PotatoVariety variety) {
        Component name = Component.translatable(
                "item.insane_potatoes.grated",
                Component.translatable(variety.nameKey())
        );
        if (!variety.isInsane()) {
            return name;
        }
        // 全言語共通で、前後に虹色の INSANE! を付ける（literal なので翻訳キーは不要）
        return Component.empty()
                .append(rainbow("INSANE!"))
                .append(" ")
                .append(name)
                .append(" ")
                .append(rainbow("INSANE!"));
    }

    private static MutableComponent rainbow(String text) {
        MutableComponent out = Component.empty();
        for (int i = 0; i < text.length(); i++) {
            out.append(
                    Component.literal(String.valueOf(text.charAt(i)))
                            .withStyle(RAINBOW[i % RAINBOW.length])
            );
        }
        return out;
    }

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
