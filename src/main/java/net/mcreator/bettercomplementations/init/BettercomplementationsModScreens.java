/*
 *	MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.bettercomplementations.init;

import net.neoforged.neoforge.client.event.RegisterMenuScreensEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.api.distmarker.Dist;

import net.mcreator.bettercomplementations.client.gui.IronBarrelGUIScreen;
import net.mcreator.bettercomplementations.client.gui.GoldBarrelGUIScreen;
import net.mcreator.bettercomplementations.client.gui.DiamondBarrelGUIScreen;
import net.mcreator.bettercomplementations.client.gui.CopperBarrelGUIScreen;
import net.mcreator.bettercomplementations.client.gui.AmethystBarrelGUIScreen;

@EventBusSubscriber(Dist.CLIENT)
public class BettercomplementationsModScreens {
	@SubscribeEvent
	public static void clientLoad(RegisterMenuScreensEvent event) {
		event.register(BettercomplementationsModMenus.COPPER_BARREL_GUI.get(), CopperBarrelGUIScreen::new);
		event.register(BettercomplementationsModMenus.IRON_BARREL_GUI_1.get(), IronBarrelGUIScreen::new);
		event.register(BettercomplementationsModMenus.GOLD_BARREL_GUI.get(), GoldBarrelGUIScreen::new);
		event.register(BettercomplementationsModMenus.AMETHYST_BARREL_GUI.get(), AmethystBarrelGUIScreen::new);
		event.register(BettercomplementationsModMenus.DIAMOND_BARREL_GUI.get(), DiamondBarrelGUIScreen::new);
	}

	public interface ScreenAccessor {
		void updateMenuState(int elementType, String name, Object elementState);
	}
}