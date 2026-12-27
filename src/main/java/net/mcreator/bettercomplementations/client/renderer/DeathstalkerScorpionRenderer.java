package net.mcreator.bettercomplementations.client.renderer;

import net.neoforged.neoforge.client.renderstate.RegisterRenderStateModifiersEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.api.distmarker.Dist;

import net.minecraft.util.context.ContextKey;
import net.minecraft.resources.Identifier;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.animation.KeyframeAnimation;
import net.minecraft.client.animation.AnimationDefinition;

import net.mcreator.bettercomplementations.entity.DeathstalkerScorpionEntity;
import net.mcreator.bettercomplementations.client.model.animations.deathstalker_scorpionAnimationWalking;
import net.mcreator.bettercomplementations.client.model.animations.deathstalker_scorpionAnimationMouth;
import net.mcreator.bettercomplementations.client.model.Modeldeathstalker_scorpion;

import java.util.Map;

public class DeathstalkerScorpionRenderer extends MobRenderer<DeathstalkerScorpionEntity, LivingEntityRenderState, Modeldeathstalker_scorpion> {
	private final Identifier entityTexture = Identifier.parse("bettercomplementations:textures/entities/deathstalker_scorpion.png");

	public DeathstalkerScorpionRenderer(EntityRendererProvider.Context context) {
		super(context, new AnimatedModel(context.bakeLayer(Modeldeathstalker_scorpion.LAYER_LOCATION)), 1f);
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

	private static final class AnimatedModel extends Modeldeathstalker_scorpion {
		private final KeyframeAnimation keyframeAnimation0;
		private final KeyframeAnimation keyframeAnimation1;

		public AnimatedModel(ModelPart root) {
			super(root);
			this.keyframeAnimation0 = safeBake(deathstalker_scorpionAnimationMouth.mouth);
			this.keyframeAnimation1 = safeBake(deathstalker_scorpionAnimationWalking.walking);
		}

		private KeyframeAnimation safeBake(AnimationDefinition source) {
			try {
				return source.bake(root);
			} catch (IllegalArgumentException e) {
				return new AnimationDefinition(0, false, Map.of()).bake(root);
			}
		}

		@Override
		public void setupAnim(LivingEntityRenderState state) {
			this.root().getAllParts().forEach(ModelPart::resetPose);
			DeathstalkerScorpionEntity entity = state.getRenderData(ENTITY_KEY);
			this.keyframeAnimation0.apply(entity.animationState0, state.ageInTicks, 1.2f);
			this.keyframeAnimation1.applyWalk(state.walkAnimationPos, state.walkAnimationSpeed, 1f, 1f);
			super.setupAnim(state);
		}
	}

	public static final ContextKey<DeathstalkerScorpionEntity> ENTITY_KEY = new ContextKey<>(Identifier.parse("bettercomplementations:deathstalker_scorpion_entity"));

	@EventBusSubscriber(Dist.CLIENT)
	public static class EntityStateAdder {
		@SubscribeEvent
		private static void registerRenderStateModifiersEvent(RegisterRenderStateModifiersEvent event) {
			event.registerEntityModifier(DeathstalkerScorpionRenderer.class, (entity, state) -> state.setRenderData(ENTITY_KEY, entity));
		}
	}
}