package com.example;

import com.example.item.HealingCrystalItem;
import com.example.item.AttackGemItem;
import com.example.item.SpeedGemItem;
import com.example.item.StrengthGemItem;
import com.example.item.FireGemItem;
import com.example.item.WitherGemItem;
import com.example.item.LevitationGemItem;
import com.example.item.ResistanceGemItem;
import com.example.item.WaterGemItem;
import com.example.item.EndCrystalItem;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.fabricmc.fabric.api.entity.event.v1.ServerPlayerEvents;
import com.example.loot.GemLootTableModifier;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.Identifier;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ExampleMod implements ModInitializer {
	public static final String MOD_ID = "modid";

	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	public static final Item HEALING_CRYSTAL;
	public static final Item ATTACK_GEM;
	public static final Item SPEED_GEM;
	public static final Item STRENGTH_GEM;
	public static final Item FIRE_GEM;
	public static final Item WITHER_GEM;
	public static final Item LEVITATION_GEM;
	public static final Item RESISTANCE_GEM;
	public static final Item WATER_GEM;
	public static final Item END_CRYSTAL;

	static {
		ResourceKey<Item> itemKey = ResourceKey.create(Registries.ITEM, id("healing_crystal"));
		HEALING_CRYSTAL = new HealingCrystalItem(new Item.Properties().stacksTo(64).setId(itemKey));

		ResourceKey<Item> gemKey = ResourceKey.create(Registries.ITEM, id("attack_gem"));
		ATTACK_GEM = new AttackGemItem(new Item.Properties().stacksTo(64).setId(gemKey));

		ResourceKey<Item> speedGemKey = ResourceKey.create(Registries.ITEM, id("speed_gem"));
		SPEED_GEM = new SpeedGemItem(new Item.Properties().stacksTo(64).setId(speedGemKey));
		
		ResourceKey<Item> strengthGemKey = ResourceKey.create(Registries.ITEM, id("strength_gem"));
		STRENGTH_GEM = new StrengthGemItem(new Item.Properties().stacksTo(64).setId(strengthGemKey));

		ResourceKey<Item> fireGemKey = ResourceKey.create(Registries.ITEM, id("fire_gem"));
		FIRE_GEM = new FireGemItem(new Item.Properties().stacksTo(64).setId(fireGemKey));

		ResourceKey<Item> witherGemKey = ResourceKey.create(Registries.ITEM, id("wither_gem"));
		WITHER_GEM = new WitherGemItem(new Item.Properties().stacksTo(64).setId(witherGemKey));

		ResourceKey<Item> levitationGemKey = ResourceKey.create(Registries.ITEM, id("levitation_gem"));
		LEVITATION_GEM = new LevitationGemItem(new Item.Properties().stacksTo(64).setId(levitationGemKey));

		ResourceKey<Item> resistanceGemKey = ResourceKey.create(Registries.ITEM, id("resistance_gem"));
		RESISTANCE_GEM = new ResistanceGemItem(new Item.Properties().stacksTo(64).setId(resistanceGemKey));

		ResourceKey<Item> waterGemKey = ResourceKey.create(Registries.ITEM, id("water_gem"));
		WATER_GEM = new WaterGemItem(new Item.Properties().stacksTo(64).setId(waterGemKey));

		ResourceKey<Item> endCrystalKey = ResourceKey.create(Registries.ITEM, id("end_crystal"));
		END_CRYSTAL = new EndCrystalItem(new Item.Properties().stacksTo(64).setId(endCrystalKey));
	}
		
	@Override
	public void onInitialize() {
		LOGGER.info("Hello Fabric world!");

		Registry.register(BuiltInRegistries.ITEM, ResourceKey.create(Registries.ITEM, id("healing_crystal")), HEALING_CRYSTAL);
		LOGGER.info("Registered Healing Crystal item!");

		Registry.register(BuiltInRegistries.ITEM, ResourceKey.create(Registries.ITEM, id("attack_gem")), ATTACK_GEM);
		LOGGER.info("Registered Attack Gem item!");

		Registry.register(BuiltInRegistries.ITEM, ResourceKey.create(Registries.ITEM, id("speed_gem")), SPEED_GEM);
		LOGGER.info("Registered Speed Gem item!");

		Registry.register(BuiltInRegistries.ITEM, ResourceKey.create(Registries.ITEM, id("strength_gem")), STRENGTH_GEM);
		LOGGER.info("Registered Strength Gem item!");

		Registry.register(BuiltInRegistries.ITEM, ResourceKey.create(Registries.ITEM, id("fire_gem")), FIRE_GEM);
		LOGGER.info("Registered Fire Gem item!");

		Registry.register(BuiltInRegistries.ITEM, ResourceKey.create(Registries.ITEM, id("wither_gem")), WITHER_GEM);
		LOGGER.info("Registered Wither Gem item!");

		Registry.register(BuiltInRegistries.ITEM, ResourceKey.create(Registries.ITEM, id("levitation_gem")), LEVITATION_GEM);
		LOGGER.info("Registered Levitation Gem item!");

		Registry.register(BuiltInRegistries.ITEM, ResourceKey.create(Registries.ITEM, id("resistance_gem")), RESISTANCE_GEM);
		LOGGER.info("Registered Resistance Gem item!");

		Registry.register(BuiltInRegistries.ITEM, ResourceKey.create(Registries.ITEM, id("water_gem")), WATER_GEM);
		LOGGER.info("Registered Water Gem item!");

		Registry.register(BuiltInRegistries.ITEM, ResourceKey.create(Registries.ITEM, id("end_crystal")), END_CRYSTAL);
		LOGGER.info("Registered End Crystal item!");

		CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.INGREDIENTS).register(output -> {
			output.accept(HEALING_CRYSTAL);
			output.accept(ATTACK_GEM);
			output.accept(SPEED_GEM);
			output.accept(STRENGTH_GEM);
			output.accept(FIRE_GEM);
			output.accept(WITHER_GEM);
			output.accept(LEVITATION_GEM);
			output.accept(RESISTANCE_GEM);
			output.accept(WATER_GEM);
			output.accept(END_CRYSTAL);
		});
		LOGGER.info("Added items to creative inventory!");

		GemLootTableModifier.init();
		LOGGER.info("Registered gem loot table modifier!");

		ServerPlayerEvents.JOIN.register(player -> {
			net.minecraft.stats.ServerRecipeBook recipeBook = (net.minecraft.stats.ServerRecipeBook) player.getRecipeBook();
			net.minecraft.core.Registry<net.minecraft.world.item.crafting.Recipe<?>> recipeRegistry = 
				(net.minecraft.core.Registry<net.minecraft.world.item.crafting.Recipe<?>>) player.level().registryAccess().lookup(net.minecraft.core.registries.Registries.RECIPE).orElse(null);
			if (recipeRegistry != null) {
				for (net.minecraft.world.item.crafting.RecipeHolder<?> holder : player.level().getServer().getRecipeManager().getRecipes()) {
					recipeRegistry.getResourceKey(holder.value()).ifPresent(recipeBook::add);
				}
			}
			LOGGER.info("Unlocked all recipes for player: " + player.getName().getString());
		});
	}

	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}
}