/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.bettercomplementations.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredBlock;

import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.Block;

import net.mcreator.bettercomplementations.block.CopperBarrelBlock;
import net.mcreator.bettercomplementations.BettercomplementationsMod;

import java.util.function.Function;

public class BettercomplementationsModBlocks {
	public static final DeferredRegister.Blocks REGISTRY = DeferredRegister.createBlocks(BettercomplementationsMod.MODID);
	public static final DeferredBlock<Block> COPPER_BARREL;
	static {
		COPPER_BARREL = register("copper_barrel", CopperBarrelBlock::new);
	}

	// Start of user code block custom blocks
	// End of user code block custom blocks
	private static <B extends Block> DeferredBlock<B> register(String name, Function<BlockBehaviour.Properties, ? extends B> supplier) {
		return REGISTRY.registerBlock(name, supplier);
	}
}