/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.bettercomplementations.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredHolder;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.item.SpawnEggItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.BlockItem;

import net.mcreator.bettercomplementations.item.*;
import net.mcreator.bettercomplementations.BettercomplementationsMod;

import java.util.function.Function;

public class BettercomplementationsModItems {
	public static final DeferredRegister.Items REGISTRY = DeferredRegister.createItems(BettercomplementationsMod.MODID);
	public static final DeferredItem<Item> AMETHYST_ARMOR_HELMET;
	public static final DeferredItem<Item> AMETHYST_ARMOR_CHESTPLATE;
	public static final DeferredItem<Item> AMETHYST_ARMOR_LEGGINGS;
	public static final DeferredItem<Item> AMETHYST_ARMOR_BOOTS;
	public static final DeferredItem<Item> AMETHYST_SWORD;
	public static final DeferredItem<Item> AMETHYST_PICKAXE;
	public static final DeferredItem<Item> AMETHYST_AXE;
	public static final DeferredItem<Item> AMETHYST_SHOVEL;
	public static final DeferredItem<Item> AMETHYST_HOE;
	public static final DeferredItem<Item> COPPER_BARREL;
	public static final DeferredItem<Item> IRON_BARREL;
	public static final DeferredItem<Item> GOLD_BARREL;
	public static final DeferredItem<Item> AMETHYST_BARREL;
	public static final DeferredItem<Item> DIAMOND_BARREL;
	public static final DeferredItem<Item> DEATHSTALKER_SCORPION_SPAWN_EGG;
	public static final DeferredItem<Item> SCORPION_STINGER;
	public static final DeferredItem<Item> SCORPION_EXOSKELETON;
	public static final DeferredItem<Item> POISON;
	public static final DeferredItem<Item> EXOSKELETON_BOOTS_BOOTS;
	static {
		AMETHYST_ARMOR_HELMET = register("amethyst_armor_helmet", AmethystArmorItem.Helmet::new);
		AMETHYST_ARMOR_CHESTPLATE = register("amethyst_armor_chestplate", AmethystArmorItem.Chestplate::new);
		AMETHYST_ARMOR_LEGGINGS = register("amethyst_armor_leggings", AmethystArmorItem.Leggings::new);
		AMETHYST_ARMOR_BOOTS = register("amethyst_armor_boots", AmethystArmorItem.Boots::new);
		AMETHYST_SWORD = register("amethyst_sword", AmethystSwordItem::new);
		AMETHYST_PICKAXE = register("amethyst_pickaxe", AmethystPickaxeItem::new);
		AMETHYST_AXE = register("amethyst_axe", AmethsytAxeItem::new);
		AMETHYST_SHOVEL = register("amethyst_shovel", AmethystShovelItem::new);
		AMETHYST_HOE = register("amethyst_hoe", AmethystHoeItem::new);
		COPPER_BARREL = block(BettercomplementationsModBlocks.COPPER_BARREL);
		IRON_BARREL = block(BettercomplementationsModBlocks.IRON_BARREL);
		GOLD_BARREL = block(BettercomplementationsModBlocks.GOLD_BARREL);
		AMETHYST_BARREL = block(BettercomplementationsModBlocks.AMETHYST_BARREL);
		DIAMOND_BARREL = block(BettercomplementationsModBlocks.DIAMOND_BARREL);
		DEATHSTALKER_SCORPION_SPAWN_EGG = register("deathstalker_scorpion_spawn_egg", properties -> new SpawnEggItem(properties.spawnEgg(BettercomplementationsModEntities.DEATHSTALKER_SCORPION.get())));
		SCORPION_STINGER = register("scorpion_stinger", ScorpionStingerItem::new);
		SCORPION_EXOSKELETON = register("scorpion_exoskeleton", ScorpionExoskeletonItem::new);
		POISON = register("poison", PoisonItem::new);
		EXOSKELETON_BOOTS_BOOTS = register("exoskeleton_boots_boots", ExoskeletonBootsItem.Boots::new);
	}

	// Start of user code block custom items
	// End of user code block custom items
	private static <I extends Item> DeferredItem<I> register(String name, Function<Item.Properties, ? extends I> supplier) {
		return REGISTRY.registerItem(name, supplier, Item.Properties::new);
	}

	private static DeferredItem<Item> block(DeferredHolder<Block, Block> block) {
		return block(block, new Item.Properties());
	}

	private static DeferredItem<Item> block(DeferredHolder<Block, Block> block, Item.Properties properties) {
		return REGISTRY.registerItem(block.getId().getPath(), prop -> new BlockItem(block.get(), prop), () -> properties);
	}
}