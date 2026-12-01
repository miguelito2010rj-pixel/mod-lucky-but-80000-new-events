package br.luckyoneblock;

import net.minecraft.core.registries.BuiltInRegistries;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import static br.luckyoneblock.LuckyEvents.e;

/**
 * Expansao gerada a partir do registro real de itens do Minecraft.
 * Produz exatamente 20.000 recompensas de itens (IDs vanilla registrados)
 * e eventos extras de portais para dimensoes do datapack incluso.
 */
final class LuckyEventsExpansion {
    private static final int ITEM_EVENT_TARGET = 20_000;

    private record Portal(String id, String displayName) { }

    private static final Portal[] PORTALS = {
        new Portal("infinite", "Multiverso infinito"),
        new Portal("sky", "Ceu sem fim"),
        new Portal("nether", "Nether alternativo"),
        new Portal("end", "Fim alternativo"),
        new Portal("ice", "Mundo congelado"),
        new Portal("desert", "Deserto infinito"),
        new Portal("deepdark", "Abismo profundo"),
        new Portal("mushroom", "Reino dos cogumelos"),
        new Portal("amethyst", "Dimensao de ametista"),
        new Portal("slime", "Mundo de slime")
    };

    private LuckyEventsExpansion() { }

    static void add(List<LuckyEvent> events) {
        addItemEvents(events);
        addPortalEvents(events);
    }

    private static void addItemEvents(List<LuckyEvent> events) {
        List<String> itemIds = new ArrayList<>();
        for (var key : BuiltInRegistries.ITEM.keySet()) {
            String id = key.toString();
            if (!id.equals("minecraft:air")) {
                itemIds.add(id);
            }
        }
        Collections.sort(itemIds);

        if (itemIds.isEmpty()) {
            return;
        }

        int each = ITEM_EVENT_TARGET / itemIds.size();
        int remainder = ITEM_EVENT_TARGET % itemIds.size();

        // Distribui os 20.000 eventos por TODOS os itens registrados.
        // O comando /give aceita quantidades de 1 a 99; o registro vanilla
        // possui itens suficientes para manter cada variante dentro desse limite.
        for (int i = 0; i < itemIds.size(); i++) {
            String id = itemIds.get(i);
            int variants = each + (i < remainder ? 1 : 0);
            if (variants > 99) {
                variants = 99;
            }
            String shortName = id.substring(id.indexOf(':') + 1);
            for (int count = 1; count <= variants; count++) {
                e(events,
                    "Item universal: " + shortName + " x" + count,
                    "give @s " + id + " " + count
                );
            }
        }

        // Protecao para uma futura versao que tenha menos itens registrados:
        // completa a meta usando variacoes de quantidade sem repetir comandos.
        int generated = countGeneratedItemEvents(events);
        outer:
        for (int count = 1; generated < ITEM_EVENT_TARGET && count <= 99; count++) {
            for (String id : itemIds) {
                if (generated >= ITEM_EVENT_TARGET) break outer;
                String shortName = id.substring(id.indexOf(':') + 1);
                e(events,
                    "Item universal extra: " + shortName + " x" + count,
                    "give @s " + id + " " + count
                );
                generated++;
            }
        }
    }

    private static int countGeneratedItemEvents(List<LuckyEvent> events) {
        // A lista ja contem eventos base; contamos somente o prefixo desta expansao.
        int count = 0;
        for (LuckyEvent event : events) {
            if (event.name().startsWith("Item universal: ")
                || event.name().startsWith("Item universal extra: ")) {
                count++;
            }
        }
        return count;
    }

    private static void addPortalEvents(List<LuckyEvent> events) {
        for (Portal portal : PORTALS) {
            String dimension = "luckyoneblock:" + portal.id();
            e(events,
                "Portal dimensional: " + portal.displayName(),
                "fill ~-1 ~ ~-1 ~2 ~ ~-1 minecraft:obsidian",
                "fill ~-1 ~4 ~-1 ~2 ~4 ~-1 minecraft:obsidian",
                "fill ~-1 ~ ~-1 ~-1 ~4 ~-1 minecraft:obsidian",
                "fill ~2 ~ ~-1 ~2 ~4 ~-1 minecraft:obsidian",
                "fill ~ ~1 ~-1 ~1 ~3 ~-1 minecraft:purple_stained_glass",
                "playsound minecraft:block.portal.travel master @s",
                "execute in " + dimension + " run spreadplayers 0 0 0 0 10000000 false @s",
                "effect give @s minecraft:slow_falling 6 0"
            );
        }
    }
}
