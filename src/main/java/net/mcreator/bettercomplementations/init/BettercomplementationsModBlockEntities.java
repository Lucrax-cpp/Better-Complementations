/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.bettercomplementations.init;

import net.neoforged.neoforge.transfer.item.WorldlyContainerWrapper;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;

import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.Block;
import net.minecraft.core.registries.BuiltInRegistries;

import net.mcreator.bettercomplementations.block.entity.IronBarrelBlockEntity;
import net.mcreator.bettercomplementations.block.entity.GoldBarrelBlockEntity;
import net.mcreator.bettercomplementations.block.entity.DiamondBarrelBlockEntity;
import net.mcreator.bettercomplementations.block.entity.CopperBarrelBlockEntity;
import net.mcreator.bettercomplementations.block.entity.AmethsytBarrelBlockEntity;
import net.mcreator.bettercomplementations.BettercomplementationsMod;

@EventBusSubscriber
public class BettercomplementationsModBlockEntities {
	public static final DeferredRegister<BlockEntityType<?>> REGISTRY = DeferredRegister.create(BuiltInRegistries.BLOCK_ENTITY_TYPE, BettercomplementationsMod.MODID);
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<CopperBarrelBlockEntity>> COPPER_BARREL = register("copper_barrel", BettercomplementationsModBlocks.COPPER_BARREL, CopperBarrelBlockEntity::new);
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<IronBarrelBlockEntity>> IRON_BARREL = register("iron_barrel", BettercomplementationsModBlocks.IRON_BARREL, IronBarrelBlockEntity::new);
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<GoldBarrelBlockEntity>> GOLD_BARREL = register("gold_barrel", BettercomplementationsModBlocks.GOLD_BARREL, GoldBarrelBlockEntity::new);
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<AmethsytBarrelBlockEntity>> AMETHYST_BARREL = register("amethyst_barrel", BettercomplementationsModBlocks.AMETHYST_BARREL, AmethsytBarrelBlockEntity::new);
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<DiamondBarrelBlockEntity>> DIAMOND_BARREL = register("diamond_barrel", BettercomplementationsModBlocks.DIAMOND_BARREL, DiamondBarrelBlockEntity::new);

	// Start of user code block custom block entities
	// End of user code block custom block entities
	private static <T extends BlockEntity> DeferredHolder<BlockEntityType<?>, BlockEntityType<T>> register(String registryname, DeferredHolder<Block, Block> block, BlockEntityType.BlockEntitySupplier<T> supplier) {
		return REGISTRY.register(registryname, () -> new BlockEntityType(supplier, block.get()));
	}

	@SubscribeEvent
	public static void registerCapabilities(RegisterCapabilitiesEvent event) {
		event.registerBlockEntity(Capabilities.Item.BLOCK, COPPER_BARREL.get(), WorldlyContainerWrapper::new);
		event.registerBlockEntity(Capabilities.Item.BLOCK, IRON_BARREL.get(), WorldlyContainerWrapper::new);
		event.registerBlockEntity(Capabilities.Item.BLOCK, GOLD_BARREL.get(), WorldlyContainerWrapper::new);
		event.registerBlockEntity(Capabilities.Item.BLOCK, AMETHYST_BARREL.get(), WorldlyContainerWrapper::new);
		event.registerBlockEntity(Capabilities.Item.BLOCK, DIAMOND_BARREL.get(), WorldlyContainerWrapper::new);
	}
}