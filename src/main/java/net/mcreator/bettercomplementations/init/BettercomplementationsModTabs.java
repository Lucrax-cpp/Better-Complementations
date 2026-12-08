/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.bettercomplementations.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.network.chat.Component;
import net.minecraft.core.registries.Registries;

import net.mcreator.bettercomplementations.BettercomplementationsMod;

public class BettercomplementationsModTabs {
	public static final DeferredRegister<CreativeModeTab> REGISTRY = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, BettercomplementationsMod.MODID);
	public static final DeferredHolder<CreativeModeTab, CreativeModeTab> BETTER_COMPLEMENTATIONS = REGISTRY.register("better_complementations", () -> CreativeModeTab.builder()
			.title(Component.translatable("item_group.bettercomplementations.better_complementations")).icon(() -> new ItemStack(BettercomplementationsModItems.AMETHYST_ARMOR_BOOTS.get())).displayItems((parameters, tabData) -> {
				tabData.accept(BettercomplementationsModItems.AMETHYST_ARMOR_HELMET.get());
				tabData.accept(BettercomplementationsModItems.AMETHYST_ARMOR_CHESTPLATE.get());
				tabData.accept(BettercomplementationsModItems.AMETHYST_ARMOR_LEGGINGS.get());
				tabData.accept(BettercomplementationsModItems.AMETHYST_ARMOR_BOOTS.get());
				tabData.accept(BettercomplementationsModItems.AMETHYST_SWORD.get());
				tabData.accept(BettercomplementationsModItems.AMETHYST_PICKAXE.get());
				tabData.accept(BettercomplementationsModItems.AMETHYST_AXE.get());
				tabData.accept(BettercomplementationsModItems.AMETHYST_SHOVEL.get());
				tabData.accept(BettercomplementationsModItems.AMETHYST_HOE.get());
				tabData.accept(BettercomplementationsModBlocks.COPPER_BARREL.get().asItem());
				tabData.accept(BettercomplementationsModBlocks.IRON_BARREL.get().asItem());
				tabData.accept(BettercomplementationsModBlocks.GOLD_BARREL.get().asItem());
				tabData.accept(BettercomplementationsModBlocks.AMETHYST_BARREL.get().asItem());
				tabData.accept(BettercomplementationsModBlocks.DIAMOND_BARREL.get().asItem());
			}).build());
}