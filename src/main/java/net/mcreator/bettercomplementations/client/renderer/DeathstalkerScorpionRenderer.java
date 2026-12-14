package net.mcreator.bettercomplementations.client.renderer;

import net.minecraft.resources.Identifier;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;

import net.mcreator.bettercomplementations.entity.DeathstalkerScorpionEntity;
import net.mcreator.bettercomplementations.client.model.Modeldeathstalker_scorpion;

public class DeathstalkerScorpionRenderer extends MobRenderer<DeathstalkerScorpionEntity, LivingEntityRenderState, Modeldeathstalker_scorpion> {
	private final Identifier entityTexture = Identifier.parse("bettercomplementations:textures/entities/deathstalker_scorpion.png");

	public DeathstalkerScorpionRenderer(EntityRendererProvider.Context context) {
		super(context, new Modeldeathstalker_scorpion(context.bakeLayer(Modeldeathstalker_scorpion.LAYER_LOCATION)), 1f);
	}

	@Override
	public LivingEntityRenderState createRenderState() {
		return new LivingEntityRenderState();
	}

	@Override
	public void extractRenderState(DeathstalkerScorpionEntity entity, LivingEntityRenderState state, float partialTicks) {
		super.extractRenderState(entity, state, partialTicks);
	}

	@Override
	public Identifier getTextureLocation(LivingEntityRenderState state) {
		return entityTexture;
	}
}