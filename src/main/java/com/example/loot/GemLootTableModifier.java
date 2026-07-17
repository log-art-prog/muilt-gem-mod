package com.example.loot;

import com.example.ExampleMod;

import net.fabricmc.fabric.api.loot.v3.LootTableEvents;

import net.minecraft.world.item.Item;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.providers.number.ConstantValue;
import net.minecraft.world.level.storage.loot.providers.number.UniformGenerator;
import net.minecraft.resources.Identifier;

import java.util.List;

public class GemLootTableModifier {
    private static final List<Identifier> CHEST_LOOT_TABLES = List.of(
        Identifier.fromNamespaceAndPath("minecraft", "chests/simple_dungeon"),
        Identifier.fromNamespaceAndPath("minecraft", "chests/abandoned_mineshaft"),
        Identifier.fromNamespaceAndPath("minecraft", "chests/desert_pyramid"),
        Identifier.fromNamespaceAndPath("minecraft", "chests/jungle_temple"),
        Identifier.fromNamespaceAndPath("minecraft", "chests/stronghold_corridor"),
        Identifier.fromNamespaceAndPath("minecraft", "chests/stronghold_crossing"),
        Identifier.fromNamespaceAndPath("minecraft", "chests/stronghold_library"),
        Identifier.fromNamespaceAndPath("minecraft", "chests/buried_treasure"),
        Identifier.fromNamespaceAndPath("minecraft", "chests/shipwreck_supply"),
        Identifier.fromNamespaceAndPath("minecraft", "chests/shipwreck_treasure"),
        Identifier.fromNamespaceAndPath("minecraft", "chests/end_city_treasure"),
        Identifier.fromNamespaceAndPath("minecraft", "chests/nether_bridge"),
        Identifier.fromNamespaceAndPath("minecraft", "chests/bastion_treasure"),
        Identifier.fromNamespaceAndPath("minecraft", "chests/bastion_bridge"),
        Identifier.fromNamespaceAndPath("minecraft", "chests/bastion_hoglin_stable"),
        Identifier.fromNamespaceAndPath("minecraft", "chests/ancient_city")
    );

    public static void init() {
        LootTableEvents.MODIFY.register((key, tableBuilder, source, registries) -> {
            if (!source.isBuiltin()) {
                return;
            }

            if (CHEST_LOOT_TABLES.contains(key)) {
                addGemPool(tableBuilder);
                ExampleMod.LOGGER.info("Added gem loot pool to chest: " + key);
            }
        });
    }

    private static void addGemPool(LootTable.Builder tableBuilder) {
        List<Item> gems = List.of(
            ExampleMod.HEALING_CRYSTAL,
            ExampleMod.ATTACK_GEM,
            ExampleMod.SPEED_GEM,
            ExampleMod.STRENGTH_GEM,
            ExampleMod.FIRE_GEM,
            ExampleMod.WITHER_GEM,
            ExampleMod.LEVITATION_GEM,
            ExampleMod.RESISTANCE_GEM,
            ExampleMod.WATER_GEM
        );

        LootPool.Builder poolBuilder = LootPool.lootPool()
            .setRolls(new UniformGenerator(new ConstantValue(2), new ConstantValue(3)))
            .setBonusRolls(new UniformGenerator(new ConstantValue(0), new ConstantValue(1)));

        for (Item gem : gems) {
            poolBuilder.add(LootItem.lootTableItem(gem)
                .setWeight(5)
                .apply(net.minecraft.world.level.storage.loot.functions.SetItemCountFunction.setCount(
                    new UniformGenerator(new ConstantValue(1), new ConstantValue(2))
                )));
        }

        tableBuilder.withPool(poolBuilder);
    }
}