/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.bettercomplementations.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredBlock;

import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.Block;

import net.mcreator.bettercomplementations.block.IronBarrelBlock;
import net.mcreator.bettercomplementations.block.GoldBarrelBlock;
import net.mcreator.bettercomplementations.block.DiamondBarrelBlock;
import net.mcreator.bettercomplementations.block.CopperBarrelBlock;
import net.mcreator.bettercomplementations.block.AmethsytBarrelBlock;
import net.mcreator.bettercomplementations.BettercomplementationsMod;

import java.util.function.Function;

public class BettercomplementationsModBlocks {
	public static final DeferredRegister.Blocks REGISTRY = DeferredRegister.createBlocks(BettercomplementationsMod.MODID);
	public static final DeferredBlock<Block> COPPER_BARREL;
	public static final DeferredBlock<Block> IRON_BARREL;
	public static final DeferredBlock<Block> GOLD_BARREL;
	public static final DeferredBlock<Block> AMETHYST_BARREL;
	public static final DeferredBlock<Block> DIAMOND_BARREL;
	static {
		COPPER_BARREL = register("copper_barrel", CopperBarrelBlock::new);
		IRON_BARREL = register("iron_barrel", IronBarrelBlock::new);
		GOLD_BARREL = register("gold_barrel", GoldBarrelBlock::new);
		AMETHYST_BARREL = register("amethyst_barrel", AmethsytBarrelBlock::new);
		DIAMOND_BARREL = register("diamond_barrel", DiamondBarrelBlock::new);
	}

	// Start of user code block custom blocks
	// End of user code block custom blocks
	private static <B extends Block> DeferredBlock<B> register(String name, Function<BlockBehaviour.Properties, ? extends B> supplier) {
		return REGISTRY.registerBlock(name, supplier);
	}
}