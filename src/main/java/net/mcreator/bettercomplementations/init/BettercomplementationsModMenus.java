/*
 *	MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.bettercomplementations.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.network.PacketDistributor;
import net.neoforged.neoforge.common.extensions.IMenuTypeExtension;
import net.neoforged.neoforge.client.network.ClientPacketDistributor;

import net.minecraft.world.inventory.Slot;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.core.registries.Registries;
import net.minecraft.client.Minecraft;

import net.mcreator.bettercomplementations.world.inventory.IronBarrelGUIMenu;
import net.mcreator.bettercomplementations.world.inventory.GoldBarrelGUIMenu;
import net.mcreator.bettercomplementations.world.inventory.DiamondBarrelGUIMenu;
import net.mcreator.bettercomplementations.world.inventory.CopperBarrelGUIMenu;
import net.mcreator.bettercomplementations.world.inventory.AmethystBarrelGUIMenu;
import net.mcreator.bettercomplementations.network.MenuStateUpdateMessage;
import net.mcreator.bettercomplementations.BettercomplementationsMod;

import java.util.Map;

public class BettercomplementationsModMenus {
	public static final DeferredRegister<MenuType<?>> REGISTRY = DeferredRegister.create(Registries.MENU, BettercomplementationsMod.MODID);
	public static final DeferredHolder<MenuType<?>, MenuType<CopperBarrelGUIMenu>> COPPER_BARREL_GUI = REGISTRY.register("copper_barrel_gui", () -> IMenuTypeExtension.create(CopperBarrelGUIMenu::new));
	public static final DeferredHolder<MenuType<?>, MenuType<IronBarrelGUIMenu>> IRON_BARREL_GUI_1 = REGISTRY.register("iron_barrel_gui_1", () -> IMenuTypeExtension.create(IronBarrelGUIMenu::new));
	public static final DeferredHolder<MenuType<?>, MenuType<GoldBarrelGUIMenu>> GOLD_BARREL_GUI = REGISTRY.register("gold_barrel_gui", () -> IMenuTypeExtension.create(GoldBarrelGUIMenu::new));
	public static final DeferredHolder<MenuType<?>, MenuType<AmethystBarrelGUIMenu>> AMETHYST_BARREL_GUI = REGISTRY.register("amethyst_barrel_gui", () -> IMenuTypeExtension.create(AmethystBarrelGUIMenu::new));
	public static final DeferredHolder<MenuType<?>, MenuType<DiamondBarrelGUIMenu>> DIAMOND_BARREL_GUI = REGISTRY.register("diamond_barrel_gui", () -> IMenuTypeExtension.create(DiamondBarrelGUIMenu::new));

	public interface MenuAccessor {
		Map<String, Object> getMenuState();

		Map<Integer, Slot> getSlots();

		default void sendMenuStateUpdate(Player player, int elementType, String name, Object elementState, boolean needClientUpdate) {
			getMenuState().put(elementType + ":" + name, elementState);
			if (player instanceof ServerPlayer serverPlayer) {
				PacketDistributor.sendToPlayer(serverPlayer, new MenuStateUpdateMessage(elementType, name, elementState));
			} else if (player.level().isClientSide()) {
				if (Minecraft.getInstance().screen instanceof BettercomplementationsModScreens.ScreenAccessor accessor && needClientUpdate)
					accessor.updateMenuState(elementType, name, elementState);
				ClientPacketDistributor.sendToServer(new MenuStateUpdateMessage(elementType, name, elementState));
			}
		}

		default <T> T getMenuState(int elementType, String name, T defaultValue) {
			try {
				return (T) getMenuState().getOrDefault(elementType + ":" + name, defaultValue);
			} catch (ClassCastException e) {
				return defaultValue;
			}
		}
	}
}