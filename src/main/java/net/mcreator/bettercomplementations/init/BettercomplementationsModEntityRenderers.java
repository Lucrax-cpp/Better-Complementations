/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.bettercomplementations.init;

import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.api.distmarker.Dist;

import net.mcreator.bettercomplementations.client.renderer.DeathstalkerScorpionRenderer;

@EventBusSubscriber(Dist.CLIENT)
public class BettercomplementationsModEntityRenderers {
	@SubscribeEvent
	public static void registerEntityRenderers(EntityRenderersEvent.RegisterRenderers event) {
		event.registerEntityRenderer(BettercomplementationsModEntities.DEATHSTALKER_SCORPION.get(), DeathstalkerScorpionRenderer::new);
	}
}