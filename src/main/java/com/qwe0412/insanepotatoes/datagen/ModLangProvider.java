package com.qwe0412.insanepotatoes.datagen;

import com.qwe0412.insanepotatoes.InsanePotatoes;
import com.qwe0412.insanepotatoes.item.PotatoVariety;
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
        boolean ja = locale.equals("ja_jp");

        // おろしの名前の形式（%s に品種名が入る）
        add("item.insane_potatoes.grated", ja ? "%sおろし" : "Grated %s");

        // クリエイティブタブの名前
        add("itemGroup.insane_potatoes", ja ? "イカれたジャガイモ" : "Insane Potatoes");

        // 品種名（T0 のジャガイモはバニラの翻訳を使うので出さない）
        for (PotatoVariety variety : PotatoVariety.values()) {
            if (variety.isVanilla()) {
                continue;
            }
            add(variety.nameKey(), ja ? variety.ja_jp : variety.en_us);
        }
    }
}
