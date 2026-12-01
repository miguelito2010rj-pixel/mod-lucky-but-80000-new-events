package br.luckyoneblock;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.MobCategory;

import java.util.*;

/**
 * Gera os 1200 eventos. Tudo e feito com COMANDOS VANILLA (summon, give, fill, effect, loot...),
 * entao nenhum cliente precisa do mod e a maioria sobrevive a mudancas de API entre versoes.
 * No comando, '@s' = jogador que quebrou e '~' = posicao do Lucky Block.
 */
public final class LuckyEvents {
    public static final int TARGET = 1500;
    private static final Set<String> FORBIDDEN = Set.of("gamemode", "defaultgamemode", "op ", "deop", "ban", "kick", "whitelist", "stop");

    private LuckyEvents() { }

    public static List<LuckyEvent> build() {
        List<LuckyEvent> l = new ArrayList<>();
        handcrafted(l);
        lootTables(l);
        skyRain(l);
        mobs(l);
        effects(l);
        blocks(l);
        LuckyEventsExtra.add(l);
        items(l, TARGET - l.size());
        // Expansao: 20.000 eventos de itens + portais para dimensoes especiais.
        LuckyEventsExpansion.add(l);
        LuckyDimensionEvents.add(l);
        // seguranca: nunca alterar gamemode / admin
        l.removeIf(e -> e.commands().stream().anyMatch(c -> FORBIDDEN.stream().anyMatch(c.toLowerCase()::contains)));
        return List.copyOf(l);
    }

    static void e(List<LuckyEvent> l, String name, String... cmds) {
        l.add(new LuckyEvent(name, List.of(cmds)));
    }

    // ---------- eventos escritos a mao (inclui o espirito do Lucky Block original) ----------
    private static void handcrafted(List<LuckyEvent> l) {
        e(l, "Chuva de diamantes", "give @s minecraft:diamond 9");
        e(l, "Esmeraldas!", "give @s minecraft:emerald 16");
        e(l, "Netherite", "give @s minecraft:netherite_ingot 3");
        e(l, "Macas douradas encantadas", "give @s minecraft:enchanted_golden_apple 2");
        e(l, "Totem da imortalidade", "give @s minecraft:totem_of_undying 1");
        e(l, "Elytra + foguetes", "give @s minecraft:elytra 1", "give @s minecraft:firework_rocket 64");
        e(l, "Armadura de ferro completa", "give @s minecraft:iron_helmet", "give @s minecraft:iron_chestplate", "give @s minecraft:iron_leggings", "give @s minecraft:iron_boots");
        e(l, "Armadura de diamante completa", "give @s minecraft:diamond_helmet", "give @s minecraft:diamond_chestplate", "give @s minecraft:diamond_leggings", "give @s minecraft:diamond_boots");
        e(l, "Kit de ferramentas de diamante", "give @s minecraft:diamond_pickaxe", "give @s minecraft:diamond_axe", "give @s minecraft:diamond_shovel", "give @s minecraft:diamond_sword");
        e(l, "TNT acesa", "summon minecraft:tnt ~ ~1 ~");
        e(l, "Dez TNTs", "summon minecraft:tnt ~2 ~1 ~", "summon minecraft:tnt ~-2 ~1 ~", "summon minecraft:tnt ~ ~1 ~2", "summon minecraft:tnt ~ ~1 ~-2", "summon minecraft:tnt ~1 ~2 ~1", "summon minecraft:tnt ~-1 ~2 ~1", "summon minecraft:tnt ~1 ~2 ~-1", "summon minecraft:tnt ~-1 ~2 ~-1", "summon minecraft:tnt ~ ~3 ~", "summon minecraft:tnt ~ ~4 ~");
        e(l, "Raio!", "summon minecraft:lightning_bolt ~ ~ ~");
        e(l, "Tempestade de raios", "summon minecraft:lightning_bolt ~3 ~ ~", "summon minecraft:lightning_bolt ~-3 ~ ~", "summon minecraft:lightning_bolt ~ ~ ~3", "summon minecraft:lightning_bolt ~ ~ ~-3", "weather thunder");
        e(l, "Chuva de bigornas", "fill ~-2 ~12 ~-2 ~2 ~12 ~2 minecraft:anvil");
        e(l, "Lava em cima do bloco", "setblock ~ ~1 ~ minecraft:lava");
        e(l, "Agua em cima do bloco", "setblock ~ ~1 ~ minecraft:water");
        e(l, "Armadilha de teia", "fill ~-1 ~ ~-1 ~1 ~3 ~1 minecraft:cobweb keep");
        e(l, "Virou noite", "time set night");
        e(l, "Virou dia", "time set day");
        e(l, "Tempo limpo", "weather clear");
        e(l, "Creeper carregado", "summon minecraft:creeper ~ ~1 ~ {powered:1b}");
        e(l, "Creeper + raio", "summon minecraft:creeper ~ ~1 ~", "summon minecraft:lightning_bolt ~ ~1 ~");
        e(l, "Wither!", "summon minecraft:wither ~ ~2 ~");
        e(l, "Warden", "summon minecraft:warden ~ ~1 ~");
        e(l, "Enderdragon", "summon minecraft:ender_dragon ~ ~10 ~");
        e(l, "Festa de aldeoes", "summon minecraft:villager ~1 ~1 ~", "summon minecraft:villager ~-1 ~1 ~", "summon minecraft:villager ~ ~1 ~1", "summon minecraft:villager ~ ~1 ~-1", "summon minecraft:villager ~ ~2 ~");
        e(l, "Niveis de XP", "experience add @s 30 levels");
        e(l, "Cura total", "effect give @s minecraft:instant_health 1 10", "effect give @s minecraft:saturation 5 10");
        e(l, "Inventario vaporizado", "clear @s");
        e(l, "Foguete de fogos", "summon minecraft:firework_rocket ~ ~1 ~ {LifeTime:20}");
        e(l, "Show de particulas", "particle minecraft:totem_of_undying ~ ~1 ~ 1 1 1 0.5 100");
        e(l, "Susto: creeper sibilando", "playsound minecraft:entity.creeper.primed master @s");
        e(l, "Catapulta pro ceu", "teleport @s ~ ~100 ~", "effect give @s minecraft:slow_falling 60 0");
        e(l, "Obsidiana em volta", "fill ~-1 ~ ~-1 ~1 ~2 ~1 minecraft:obsidian hollow");
        e(l, "Mensagem misteriosa", "title @s title {text:\"A sorte te escolheu...\"}");
        e(l, "Inferno de blaze", "summon minecraft:blaze ~ ~2 ~", "summon minecraft:blaze ~2 ~2 ~", "summon minecraft:blaze ~-2 ~2 ~");
        e(l, "Ovo de dragao", "give @s minecraft:dragon_egg 1");
        e(l, "Pocao de sorte", "effect give @s minecraft:luck 600 3");
        e(l, "Azar total", "effect give @s minecraft:unluck 600 3");
        e(l, "Super velocidade", "effect give @s minecraft:speed 120 5");
        e(l, "Lentidao extrema", "effect give @s minecraft:slowness 60 4");
        e(l, "Escuridao", "effect give @s minecraft:darkness 60 0", "effect give @s minecraft:blindness 15 0");
        e(l, "Cegueira + nausea", "effect give @s minecraft:blindness 20 0", "effect give @s minecraft:nausea 20 0");
        e(l, "Pizza de ouro", "give @s minecraft:golden_carrot 64");
        e(l, "Bau do tesouro", "setblock ~ ~1 ~ minecraft:chest{LootTable:\"minecraft:chests/buried_treasure\"}");
        e(l, "Gelo em volta", "fill ~-2 ~ ~-2 ~2 ~ ~2 minecraft:packed_ice keep");
        e(l, "Fogo em volta", "fill ~-2 ~1 ~-2 ~2 ~1 ~2 minecraft:fire keep");
        e(l, "Anel de TNT (sem fogo)", "fill ~-2 ~ ~-2 ~2 ~ ~2 minecraft:tnt keep");
        e(l, "Ponte de ouro", "fill ~-1 ~-1 ~-1 ~1 ~-1 ~1 minecraft:gold_block keep");
        e(l, "Mar de slime", "fill ~-3 ~-1 ~-3 ~3 ~-1 ~3 minecraft:slime_block keep");
        e(l, "Cama (pra dormir?)", "give @s minecraft:red_bed 1");
    }

    private static final String[] LOOT = {
        "chests/simple_dungeon", "chests/abandoned_mineshaft", "chests/desert_pyramid", "chests/jungle_temple",
        "chests/end_city_treasure", "chests/bastion_treasure", "chests/ancient_city", "chests/stronghold_corridor",
        "chests/woodland_mansion", "chests/buried_treasure", "chests/shipwreck_treasure", "chests/ruined_portal",
        "chests/spawn_bonus_chest", "chests/pillager_outpost"
    };

    private static void lootTables(List<LuckyEvent> l) {
        for (String t : LOOT) {
            String n = t.substring(t.indexOf('/') + 1).replace('_', ' ');
            e(l, "Bau de loot: " + n, "setblock ~ ~1 ~ minecraft:chest{LootTable:\"minecraft:" + t + "\"}");
            e(l, "Loot direto: " + n, "loot give @s loot minecraft:" + t);
        }
    }

    private static void skyRain(List<LuckyEvent> l) {
        for (String m : new String[]{"cow", "sheep", "pig", "chicken", "cat"}) {
            String[] c = new String[8];
            for (int i = 0; i < 8; i++) c[i] = "summon minecraft:" + m + " ~" + ((i % 3) - 1) + " ~20 ~" + ((i / 3) - 1);
            e(l, "Chuva de " + m, c);
        }
    }

    // ---------- familias geradas a partir dos registros do jogo ----------
    private static void mobs(List<LuckyEvent> l) {
        for (var t : BuiltInRegistries.ENTITY_TYPE) {
            if (t.getCategory() == MobCategory.MISC || !t.canSummon()) continue;
            String id = BuiltInRegistries.ENTITY_TYPE.getKey(t).toString();
            String nm = id.substring(id.indexOf(':') + 1);
            e(l, "Mob: " + nm, "summon " + id + " ~ ~1 ~");
            e(l, "Enxame de " + nm, "summon " + id + " ~1 ~1 ~", "summon " + id + " ~-1 ~1 ~", "summon " + id + " ~ ~1 ~1", "summon " + id + " ~ ~1 ~-1", "summon " + id + " ~ ~2 ~");
            e(l, nm + " com raio", "summon " + id + " ~ ~1 ~", "summon minecraft:lightning_bolt ~ ~1 ~");
        }
    }

    private static void effects(List<LuckyEvent> l) {
        for (var ef : BuiltInRegistries.MOB_EFFECT) {
            String id = BuiltInRegistries.MOB_EFFECT.getKey(ef).toString();
            String nm = id.substring(id.indexOf(':') + 1);
            e(l, "Efeito: " + nm, "effect give @s " + id + " 30 1");
            e(l, "Efeito longo: " + nm, "effect give @s " + id + " 300 0");
            e(l, "Efeito em area: " + nm, "effect give @e[distance=..16] " + id + " 20 1");
            e(l, "Efeito extremo: " + nm, "effect give @s " + id + " 10 4");
        }
    }

    private static final String[] BLOCKS = {
        "stone", "cobblestone", "obsidian", "glass", "ice", "packed_ice", "blue_ice", "slime_block", "honey_block", "tnt",
        "gold_block", "diamond_block", "emerald_block", "netherite_block", "iron_block", "copper_block", "bedrock", "oak_planks",
        "bookshelf", "sand", "gravel", "soul_sand", "magma_block", "cobweb", "sea_lantern", "glowstone", "redstone_block",
        "lapis_block", "coal_block", "hay_block", "cactus", "sponge", "wet_sponge", "bone_block", "pumpkin", "melon",
        "terracotta", "white_wool", "black_wool", "red_wool", "netherrack", "end_stone", "purpur_block", "prismarine",
        "nether_bricks", "deepslate", "tuff", "mud", "amethyst_block", "crying_obsidian", "target", "tinted_glass", "barrel",
        "note_block", "jukebox", "sculk", "sculk_shrieker", "snow_block", "powder_snow", "water", "lava"
    };

    private static void blocks(List<LuckyEvent> l) {
        for (String b : BLOCKS) {
            e(l, "Gaiola de " + b, "fill ~-2 ~-1 ~-2 ~2 ~3 ~2 minecraft:" + b + " hollow");
            e(l, "Plataforma de " + b, "fill ~-4 ~-1 ~-4 ~4 ~-1 ~4 minecraft:" + b + " keep");
        }
    }

    private static void items(List<LuckyEvent> l, int needed) {
        List<String> ids = new ArrayList<>();
        for (var k : BuiltInRegistries.ITEM.keySet()) {
            String s = k.toString();
            if (s.equals("minecraft:air") || s.contains("command_block") || s.contains("debug_stick")
                || s.contains("structure") || s.contains("jigsaw") || s.contains("barrier") || s.endsWith(":light")
                || s.contains("test_")) continue;
            ids.add(s);
        }
        Collections.sort(ids);
        Collections.shuffle(ids, new Random(1200L)); // ordem estavel entre reinicios
        for (int i = 0; i < ids.size() && i < Math.max(0, needed); i++) {
            String id = ids.get(i);
            e(l, "Presente: " + id.substring(id.indexOf(':') + 1), "give @s " + id + " 1");
        }
    }
}
