/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.bettercomplementations.init;

import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.api.distmarker.Dist;

import net.mcreator.bettercomplementations.client.model.Modeldeathstalker_scorpion;

@EventBusSubscriber(Dist.CLIENT)
public class BettercomplementationsModModels {
	@SubscribeEvent
	public static void registerLayerDefinitions(EntityRenderersEvent.RegisterLayerDefinitions event) {
		event.registerLayerDefinition(Modeldeathstalker_scorpion.LAYER_LOCATION, Modeldeathstalker_scorpion::createBodyLayer);
	}
}