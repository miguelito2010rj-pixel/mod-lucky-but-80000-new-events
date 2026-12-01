package br.luckyoneblock;

import java.util.List;

import static br.luckyoneblock.LuckyEvents.e;

/** Eventos extras: kits encantados, pocoes, estruturas, arvores, caos, bosses e diversao. Tudo comando vanilla. */
final class LuckyEventsExtra {
    private LuckyEventsExtra() { }

    static void add(List<LuckyEvent> l) {
        toolKits(l);
        armorKits(l);
        potions(l);
        structures(l);
        features(l);
        chaos(l);
        fun(l);
    }

    // ---- SORTE: ferramentas e armaduras encantadas ----
    private static void toolKits(List<LuckyEvent> l) {
        String[] mats = {"wooden", "stone", "iron", "golden", "diamond", "netherite"};
        String[] tools = {"sword", "pickaxe", "axe", "shovel", "hoe"};
        for (String m : mats) for (String t : tools) {
            e(l, "Ferramenta encantada: " + m + " " + t,
                "give @s minecraft:" + m + "_" + t + "[enchantments={\"minecraft:unbreaking\":3,\"minecraft:mending\":1}]");
        }
    }

    private static void armorKits(List<LuckyEvent> l) {
        String[] mats = {"leather", "chainmail", "iron", "golden", "diamond", "netherite"};
        String[] parts = {"helmet", "chestplate", "leggings", "boots"};
        for (String m : mats) for (String p : parts) {
            e(l, "Armadura encantada: " + m + " " + p,
                "give @s minecraft:" + m + "_" + p + "[enchantments={\"minecraft:protection\":4,\"minecraft:unbreaking\":3}]");
        }
    }

    // ---- SORTE/AZAR: todas as pocoes em 3 formatos ----
    private static void potions(List<LuckyEvent> l) {
        String[] p = {"swiftness", "strong_swiftness", "long_swiftness", "strength", "strong_strength", "leaping", "strong_leaping",
            "fire_resistance", "water_breathing", "night_vision", "invisibility", "regeneration", "strong_regeneration",
            "turtle_master", "slow_falling", "luck", "healing", "strong_healing", "harming", "strong_harming", "poison",
            "strong_poison", "weakness", "slowness", "strong_slowness", "wind_charged", "weaving", "oozing", "infested"};
        for (String x : p) {
            for (String form : new String[]{"potion", "splash_potion", "lingering_potion"}) {
                e(l, "Pocao (" + form.replace('_', ' ') + "): " + x,
                    "give @s minecraft:" + form + "[potion_contents={potion:\"minecraft:" + x + "\"}] 1");
            }
        }
    }

    // ---- ESTRUTURAS (estilo Lucky Block original) via /place ----
    private static void structures(List<LuckyEvent> l) {
        String[] s = {"igloo", "desert_pyramid", "jungle_pyramid", "swamp_hut", "pillager_outpost", "ruined_portal", "shipwreck",
            "mineshaft", "village_plains", "village_desert", "village_savanna", "village_snowy", "village_taiga", "ocean_ruin_cold",
            "ocean_ruin_warm", "trail_ruins", "trial_chambers", "bastion_remnant", "fortress", "mansion", "ancient_city",
            "stronghold", "monument", "buried_treasure", "nether_fossil", "end_city"};
        for (String x : s) e(l, "Estrutura surpresa: " + x.replace('_', ' '), "place structure minecraft:" + x + " ~ ~ ~");
    }

    private static void features(List<LuckyEvent> l) {
        String[] f = {"oak", "fancy_oak", "birch", "spruce", "jungle_tree", "acacia", "dark_oak", "cherry", "mangrove",
            "huge_red_mushroom", "huge_brown_mushroom", "ice_spike"};
        for (String x : f) e(l, "Nasceu: " + x.replace('_', ' '), "place feature minecraft:" + x + " ~ ~1 ~");
    }

    // ---- AZAR / CAOS ----
    private static void chaos(List<LuckyEvent> l) {
        e(l, "Chuva de lava", "fill ~-1 ~15 ~-1 ~1 ~15 ~1 minecraft:lava");
        e(l, "Chuva de areia", "fill ~-3 ~20 ~-3 ~3 ~20 ~3 minecraft:sand");
        e(l, "Chuva de cascalho", "fill ~-3 ~20 ~-3 ~3 ~20 ~3 minecraft:gravel");
        e(l, "Chuva de concreto em po", "fill ~-3 ~20 ~-3 ~3 ~20 ~3 minecraft:red_concrete_powder");
        e(l, "Chuva de TNT", "summon minecraft:tnt ~-2 ~15 ~-2 {fuse:80}", "summon minecraft:tnt ~ ~15 ~-2 {fuse:80}", "summon minecraft:tnt ~2 ~15 ~-2 {fuse:80}",
            "summon minecraft:tnt ~-2 ~15 ~ {fuse:80}", "summon minecraft:tnt ~ ~15 ~ {fuse:80}", "summon minecraft:tnt ~2 ~15 ~ {fuse:80}",
            "summon minecraft:tnt ~-2 ~15 ~2 {fuse:80}", "summon minecraft:tnt ~ ~15 ~2 {fuse:80}", "summon minecraft:tnt ~2 ~15 ~2 {fuse:80}");
        e(l, "Ceu de creepers", "summon minecraft:creeper ~ ~15 ~", "summon minecraft:creeper ~2 ~15 ~", "summon minecraft:creeper ~-2 ~15 ~", "summon minecraft:creeper ~ ~15 ~2", "summon minecraft:creeper ~ ~15 ~-2");
        e(l, "Fome extrema", "effect give @s minecraft:hunger 60 5");
        e(l, "Veneno forte", "effect give @s minecraft:poison 30 2");
        e(l, "Murchar", "effect give @s minecraft:wither 15 1");
        e(l, "Todos brilhando", "effect give @e[distance=..40] minecraft:glowing 90 0");
        e(l, "Fadiga de mineracao", "effect give @s minecraft:mining_fatigue 120 3");
        e(l, "Meia-noite eterna", "time set midnight", "weather thunder");
        e(l, "Saque pillager", "summon minecraft:pillager ~2 ~1 ~", "summon minecraft:pillager ~-2 ~1 ~", "summon minecraft:vindicator ~ ~1 ~2", "summon minecraft:ravager ~ ~1 ~-2");
        e(l, "Ghast no vazio", "summon minecraft:ghast ~ ~8 ~");
        e(l, "Fantasmas", "summon minecraft:phantom ~ ~10 ~", "summon minecraft:phantom ~2 ~10 ~", "summon minecraft:phantom ~-2 ~10 ~", "summon minecraft:phantom ~ ~10 ~2", "summon minecraft:phantom ~ ~10 ~-2");
        e(l, "Slime gigante", "summon minecraft:slime ~ ~1 ~ {Size:6}");
        e(l, "Cubo de magma gigante", "summon minecraft:magma_cube ~ ~1 ~ {Size:4}");
        e(l, "Enxame de vex", "summon minecraft:vex ~1 ~2 ~", "summon minecraft:vex ~-1 ~2 ~", "summon minecraft:vex ~ ~2 ~1", "summon minecraft:vex ~ ~2 ~-1", "summon minecraft:vex ~ ~3 ~", "summon minecraft:vex ~ ~4 ~");
        e(l, "Boss rush", "summon minecraft:wither ~3 ~2 ~", "summon minecraft:warden ~-3 ~1 ~", "summon minecraft:elder_guardian ~ ~5 ~");
        e(l, "Piglin brutos", "summon minecraft:piglin_brute ~2 ~1 ~", "summon minecraft:piglin_brute ~-2 ~1 ~", "summon minecraft:piglin_brute ~ ~1 ~2");
        e(l, "Zoglin", "summon minecraft:zoglin ~ ~1 ~");
        e(l, "Zumbi nomeado Jeff", "summon minecraft:zombie ~ ~1 ~ {CustomName:\"Jeff\",CustomNameVisible:1b}");
        e(l, "Zumbi de capacete de diamante", "summon minecraft:zombie ~ ~1 ~ {equipment:{head:{id:\"minecraft:diamond_helmet\",count:1}}}");
        e(l, "Esqueleto com arco poderoso", "summon minecraft:skeleton ~ ~1 ~ {equipment:{mainhand:{id:\"minecraft:bow\",count:1,components:{\"minecraft:enchantments\":{\"minecraft:power\":5}}}}}");
        e(l, "Torre de obsidiana", "fill ~ ~ ~ ~ ~10 ~ minecraft:obsidian keep");
        e(l, "Cova de vidro", "fill ~-3 ~-1 ~-3 ~3 ~5 ~3 minecraft:glass hollow");
        e(l, "Piscina de lava", "fill ~-2 ~-1 ~-2 ~2 ~-1 ~2 minecraft:lava keep");
        e(l, "Pilar de agua", "fill ~ ~1 ~ ~ ~6 ~ minecraft:water");
        e(l, "Relampagos em area", "summon minecraft:lightning_bolt ~5 ~ ~5", "summon minecraft:lightning_bolt ~-5 ~ ~5", "summon minecraft:lightning_bolt ~5 ~ ~-5", "summon minecraft:lightning_bolt ~-5 ~ ~-5");
        e(l, "Queimar", "effect give @s minecraft:fire_resistance 1 0", "summon minecraft:lightning_bolt ~ ~ ~", "setblock ~ ~1 ~ minecraft:fire");
        e(l, "Dano surpresa", "damage @s 6 minecraft:magic");
        e(l, "Vento forte (carga de vento)", "summon minecraft:wind_charge ~ ~1 ~");
    }

    // ---- DIVERSAO / BONS ----
    private static void fun(List<LuckyEvent> l) {
        e(l, "Bebes pela festa", "summon minecraft:pig ~1 ~1 ~ {Age:-24000}", "summon minecraft:cow ~-1 ~1 ~ {Age:-24000}", "summon minecraft:sheep ~ ~1 ~1 {Age:-24000}", "summon minecraft:chicken ~ ~1 ~-1 {Age:-24000}");
        e(l, "Cavalo com sela", "summon minecraft:horse ~ ~1 ~ {Tame:1b,equipment:{saddle:{id:\"minecraft:saddle\",count:1}}}");
        e(l, "Ilha de grama", "fill ~-3 ~-1 ~-3 ~3 ~-1 ~3 minecraft:grass_block keep", "setblock ~2 ~ ~2 minecraft:oak_sapling");
        e(l, "Kit de fazenda", "give @s minecraft:water_bucket", "give @s minecraft:wheat_seeds 16", "give @s minecraft:bone_meal 32", "give @s minecraft:diamond_hoe");
        e(l, "Kit de sobrevivencia", "give @s minecraft:cooked_beef 32", "give @s minecraft:torch 64", "give @s minecraft:oak_log 64", "give @s minecraft:crafting_table 1");
        e(l, "Kit nether", "give @s minecraft:obsidian 14", "give @s minecraft:flint_and_steel 1");
        e(l, "Kit de End", "give @s minecraft:ender_pearl 16", "give @s minecraft:eye_of_ender 12");
        e(l, "Lava + balde", "give @s minecraft:lava_bucket 1", "give @s minecraft:bucket 2");
        e(l, "Super pulo", "effect give @s minecraft:jump_boost 60 6");
        e(l, "Invisibilidade", "effect give @s minecraft:invisibility 120 0");
        e(l, "Visao noturna", "effect give @s minecraft:night_vision 600 0");
        e(l, "Heroi da vila", "effect give @s minecraft:hero_of_the_village 300 0");
        e(l, "Golem de ferro amigo", "summon minecraft:iron_golem ~2 ~1 ~ {PlayerCreated:1b}");
        e(l, "Gatinhos", "summon minecraft:cat ~1 ~1 ~", "summon minecraft:cat ~-1 ~1 ~", "summon minecraft:cat ~ ~1 ~1");
        e(l, "Papagaios", "summon minecraft:parrot ~1 ~2 ~", "summon minecraft:parrot ~-1 ~2 ~");
        e(l, "Disco de musica", "give @s minecraft:music_disc_pigstep 1", "give @s minecraft:jukebox 1");
        e(l, "Livro de sorte (XP)", "experience add @s 100 levels");
        e(l, "Salva de fogos", "summon minecraft:firework_rocket ~1 ~1 ~ {LifeTime:15}", "summon minecraft:firework_rocket ~-1 ~1 ~ {LifeTime:20}", "summon minecraft:firework_rocket ~ ~1 ~1 {LifeTime:25}");
        e(l, "Som de sino", "playsound minecraft:block.bell.use master @s", "title @s actionbar {text:\"Ding dong!\"}");
        e(l, "Cabeca de dragao", "give @s minecraft:dragon_head 1");
        e(l, "Coracao do mar", "give @s minecraft:heart_of_the_sea 1", "give @s minecraft:trident 1");
        e(l, "Mace!", "give @s minecraft:mace 1");
        e(l, "Bundle de tesouros", "give @s minecraft:diamond 5", "give @s minecraft:emerald 10", "give @s minecraft:gold_ingot 20", "give @s minecraft:iron_ingot 30");
    }
}
