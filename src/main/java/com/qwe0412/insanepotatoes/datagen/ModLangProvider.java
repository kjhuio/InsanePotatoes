package com.qwe0412.insanepotatoes.datagen;

import com.qwe0412.insanepotatoes.InsanePotatoes;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.LanguageProvider;

public class ModLangProvider extends LanguageProvider {
    private final String locale;

    public ModLangProvider(PackOutput output, String locale) {
        super(output, InsanePotatoes.MODID, locale);
        this.locale = locale;
    }

    @Override
    protected void addTranslations() {
        if (locale.equals("en_us")) {
            add("item.insane_potatoes.grated", "Grated %s");
        } else if (locale.equals("ja_jp")) {
            add("item.insane_potatoes.grated", "%sおろし");
        }
    }
}
