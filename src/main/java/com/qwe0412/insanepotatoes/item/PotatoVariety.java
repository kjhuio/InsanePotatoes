package com.qwe0412.insanepotatoes.item;

public enum PotatoVariety {
    POTATO        (0, "potato", "item.minecraft.potato", null, null),
    DEJIMA        (1, "dejima",         null, "デジマ",           "Dejima");
    //BARON         (2, "baron",          null, "男爵",             "Baron"),
    //MAY_QUEEN     (3, "may_queen",      null, "メークイン",       "May Queen"),
    //NORTHERN_LIGHT(4, "northern_light", null, "キタアカリ",       "Northern Light"),
    //ANDES_RED     (5, "andes_red",      null, "アンデスレッド",   "Andes Red"),
    //SHADOW_QUEEN  (6, "shadow_queen",   null, "シャドークイーン", "Shadow Queen"),
    //INCA_AWAKENING(7, "inca_awakening", null, "インカのめざめ",   "Inca's Awakening"),
    //SOLANUM       (8, "solanum",        null, "ソラナム",         "Solanum");

    public final int tier;
    public final String id;
    public final String vanillakey;
    public final String ja_jp;
    public final String en_us;


    PotatoVariety(int tier, String id, String vanillakey, String jaJp, String enUs) {
        this.tier = tier;
        this.id = id;
        this.vanillakey = vanillakey;
        ja_jp = jaJp;
        en_us = enUs;
    }
}
