package com.qwe0412.insanepotatoes.item;

import com.qwe0412.insanepotatoes.InsanePotatoes;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(InsanePotatoes.MODID);

    public static void register(IEventBus eventBus){
        ITEMS.register(eventBus);
    }
}
