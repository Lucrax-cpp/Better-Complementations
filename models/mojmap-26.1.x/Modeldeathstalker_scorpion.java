// Made with Blockbench 5.2.4
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports

public class Modeldeathstalker_scorpion<T extends Entity> extends EntityModel<T> {
	// This layer location should be baked with EntityRendererProvider.Context in
	// the entity renderer and passed into this model's constructor
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(
			new ResourceLocation("modid", "deathstalker_scorpion"), "main");
	private final ModelPart tail;
	private final ModelPart head;
	private final ModelPart body;
	private final ModelPart legs;
	private final ModelPart right;
	private final ModelPart leg1;
	private final ModelPart leg2;
	private final ModelPart leg3;
	private final ModelPart leg4;
	private final ModelPart left;
	private final ModelPart leg5;
	private final ModelPart leg6;
	private final ModelPart leg7;
	private final ModelPart leg8;
	private final ModelPart arms;
	private final ModelPart arm1;
	private final ModelPart arm2;
	private final ModelPart mouth;
	private final ModelPart rightmouth;
	private final ModelPart leftmouth;

	public Modeldeathstalker_scorpion(ModelPart root) {
		this.tail = root.getChild("tail");
		this.head = this.tail.getChild("head");
		this.body = root.getChild("body");
		this.legs = this.body.getChild("legs");
		this.right = this.legs.getChild("right");
		this.leg1 = this.right.getChild("leg1");
		this.leg2 = this.right.getChild("leg2");
		this.leg3 = this.right.getChild("leg3");
		this.leg4 = this.right.getChild("leg4");
		this.left = this.legs.getChild("left");
		this.leg5 = this.left.getChild("leg5");
		this.leg6 = this.left.getChild("leg6");
		this.leg7 = this.left.getChild("leg7");
		this.leg8 = this.left.getChild("leg8");
		this.arms = this.body.getChild("arms");
		this.arm1 = this.arms.getChild("arm1");
		this.arm2 = this.arms.getChild("arm2");
		this.mouth = root.getChild("mouth");
		this.rightmouth = this.mouth.getChild("rightmouth");
		this.leftmouth = this.mouth.getChild("leftmouth");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition tail = partdefinition.addOrReplaceChild("tail", CubeListBuilder.create().texOffs(0, 36)
				.addBox(-3.0F, -19.0F, -21.0F, 6.0F, 4.0F, 8.0F, new CubeDeformation(0.0F)),
				PartPose.offset(0.0F, 12.0F, 18.0F));

		PartDefinition cube_r1 = tail.addOrReplaceChild("cube_r1",
				CubeListBuilder.create().texOffs(34, 35).addBox(-5.0F, -4.0F, -1.0F, 6.0F, 4.0F, 8.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(2.0F, -15.0F, -13.0F, -0.2618F, 0.0F, 0.0F));

		PartDefinition cube_r2 = tail.addOrReplaceChild("cube_r2",
				CubeListBuilder.create().texOffs(0, 48).addBox(-5.0F, -4.0F, -1.0F, 6.0F, 4.0F, 7.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(2.0F, -13.0F, -6.0F, -0.4363F, 0.0F, 0.0F));

		PartDefinition cube_r3 = tail
				.addOrReplaceChild("cube_r3",
						CubeListBuilder.create().texOffs(34, 21).addBox(-5.0F, -4.0F, -1.0F, 6.0F, 4.0F, 10.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(2.0F, -6.0F, 5.0F, 2.0508F, 0.0F, 0.0F));

		PartDefinition cube_r4 = tail
				.addOrReplaceChild("cube_r4",
						CubeListBuilder.create().texOffs(28, 47).addBox(-5.0F, -4.0F, -1.0F, 6.0F, 4.0F, 7.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(2.0F, 0.0F, 2.0F, 0.9599F, 0.0F, 0.0F));

		PartDefinition head = tail.addOrReplaceChild("head",
				CubeListBuilder.create().texOffs(18, 59)
						.addBox(-1.0F, -1.0F, -2.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)).texOffs(44, 58)
						.addBox(-2.0F, -1.0F, -3.0F, 3.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)).texOffs(28, 36)
						.addBox(-2.0F, 2.0F, -3.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(28, 39)
						.addBox(-1.0F, 4.0F, -3.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, -17.0F, -21.0F, -1.0472F, 0.0F, 0.0F));

		PartDefinition body = partdefinition.addOrReplaceChild("body",
				CubeListBuilder.create().texOffs(0, 0)
						.addBox(-12.0F, -15.0F, -7.0F, 25.0F, 7.0F, 14.0F, new CubeDeformation(0.0F)).texOffs(0, 21)
						.addBox(-19.0F, -14.0F, -5.0F, 7.0F, 5.0F, 10.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 24.0F, 0.0F, 0.0F, 1.5708F, 0.0F));

		PartDefinition legs = body.addOrReplaceChild("legs", CubeListBuilder.create(),
				PartPose.offset(19.0F, 0.0F, -1.0F));

		PartDefinition right = legs.addOrReplaceChild("right", CubeListBuilder.create(),
				PartPose.offset(-5.0F, 0.0F, 0.0F));

		PartDefinition leg1 = right.addOrReplaceChild("leg1", CubeListBuilder.create(),
				PartPose.offset(-10.0F, -12.0F, -6.0F));

		PartDefinition cube_r5 = leg1.addOrReplaceChild("cube_r5",
				CubeListBuilder.create().texOffs(36, 72).addBox(-2.0F, -11.0F, -1.0F, 3.0F, 11.0F, 3.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(2.0F, 13.0F, -4.0F, 0.0873F, -0.3054F, 0.0F));

		PartDefinition cube_r6 = leg1.addOrReplaceChild("cube_r6",
				CubeListBuilder.create().texOffs(26, 58).addBox(-2.0F, -3.0F, -1.0F, 3.0F, 3.0F, 6.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(2.0F, 2.0F, -4.0F, 0.0873F, -0.3054F, 0.0F));

		PartDefinition leg2 = right.addOrReplaceChild("leg2", CubeListBuilder.create(),
				PartPose.offset(-14.0F, -12.0F, -5.0F));

		PartDefinition cube_r7 = leg2.addOrReplaceChild("cube_r7",
				CubeListBuilder.create().texOffs(48, 72).addBox(-2.0F, -11.0F, -1.0F, 3.0F, 11.0F, 3.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(1.0F, 13.0F, -5.0F, 0.0873F, -0.1309F, 0.0F));

		PartDefinition cube_r8 = leg2.addOrReplaceChild("cube_r8",
				CubeListBuilder.create().texOffs(0, 59).addBox(-2.0F, -3.0F, -1.0F, 3.0F, 3.0F, 6.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(1.0F, 2.0F, -5.0F, 0.0873F, -0.1309F, 0.0F));

		PartDefinition leg3 = right.addOrReplaceChild("leg3", CubeListBuilder.create(),
				PartPose.offset(-18.0F, -12.0F, -5.0F));

		PartDefinition cube_r9 = leg3.addOrReplaceChild("cube_r9",
				CubeListBuilder.create().texOffs(60, 72).addBox(-2.0F, -11.0F, -1.0F, 3.0F, 11.0F, 3.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 13.0F, -5.0F, 0.0873F, 0.1309F, 0.0F));

		PartDefinition cube_r10 = leg3.addOrReplaceChild("cube_r10",
				CubeListBuilder.create().texOffs(62, 35).addBox(-2.0F, -3.0F, -1.0F, 3.0F, 3.0F, 6.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 2.0F, -5.0F, 0.0873F, 0.1309F, 0.0F));

		PartDefinition leg4 = right.addOrReplaceChild("leg4", CubeListBuilder.create(),
				PartPose.offset(-22.0F, -12.0F, -5.0F));

		PartDefinition cube_r11 = leg4.addOrReplaceChild("cube_r11",
				CubeListBuilder.create().texOffs(72, 72).addBox(-2.0F, -11.0F, -1.0F, 3.0F, 11.0F, 3.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-1.0F, 13.0F, -5.0F, 0.0873F, 0.3054F, 0.0F));

		PartDefinition cube_r12 = leg4.addOrReplaceChild("cube_r12",
				CubeListBuilder.create().texOffs(44, 63).addBox(-2.0F, -3.0F, -1.0F, 3.0F, 3.0F, 6.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-1.0F, 2.0F, -5.0F, 0.0873F, 0.3054F, 0.0F));

		PartDefinition left = legs.addOrReplaceChild("left", CubeListBuilder.create(),
				PartPose.offsetAndRotation(-37.0F, 0.0F, 2.0F, 0.0F, 3.1416F, 0.0F));

		PartDefinition leg5 = left.addOrReplaceChild("leg5", CubeListBuilder.create(),
				PartPose.offset(-10.0F, -12.0F, -6.0F));

		PartDefinition cube_r13 = leg5.addOrReplaceChild("cube_r13",
				CubeListBuilder.create().texOffs(18, 76).addBox(-1.6993F, 0.0413F, -1.0086F, 3.0F, 11.0F, 3.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(2.0F, 2.0F, -5.0F, 0.0873F, -0.3054F, 0.0F));

		PartDefinition cube_r14 = leg5.addOrReplaceChild("cube_r14",
				CubeListBuilder.create().texOffs(62, 63).addBox(-1.2954F, -1.3925F, -5.5738F, 3.0F, 3.0F, 6.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0873F, -0.3054F, 0.0F));

		PartDefinition leg6 = left.addOrReplaceChild("leg6", CubeListBuilder.create(),
				PartPose.offset(-14.0F, -12.0F, -5.0F));

		PartDefinition cube_r15 = leg6.addOrReplaceChild("cube_r15",
				CubeListBuilder.create().texOffs(0, 77).addBox(-2.0F, -11.0F, -1.0F, 3.0F, 11.0F, 3.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(1.0F, 13.0F, -5.0F, 0.0873F, -0.1309F, 0.0F));

		PartDefinition cube_r16 = leg6.addOrReplaceChild("cube_r16",
				CubeListBuilder.create().texOffs(66, 21).addBox(-2.0F, -3.0F, -1.0F, 3.0F, 3.0F, 6.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(1.0F, 2.0F, -5.0F, 0.0873F, -0.1309F, 0.0F));

		PartDefinition leg7 = left.addOrReplaceChild("leg7", CubeListBuilder.create(),
				PartPose.offset(-18.0F, -12.0F, -5.0F));

		PartDefinition cube_r17 = leg7.addOrReplaceChild("cube_r17",
				CubeListBuilder.create().texOffs(78, 0).addBox(-2.0F, -11.0F, -1.0F, 3.0F, 11.0F, 3.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 13.0F, -5.0F, 0.0873F, 0.1309F, 0.0F));

		PartDefinition cube_r18 = leg7.addOrReplaceChild("cube_r18",
				CubeListBuilder.create().texOffs(18, 67).addBox(-2.0F, -3.0F, -1.0F, 3.0F, 3.0F, 6.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 2.0F, -5.0F, 0.0873F, 0.1309F, 0.0F));

		PartDefinition leg8 = left.addOrReplaceChild("leg8", CubeListBuilder.create(),
				PartPose.offset(-22.0F, -12.0F, -5.0F));

		PartDefinition cube_r19 = leg8.addOrReplaceChild("cube_r19",
				CubeListBuilder.create().texOffs(78, 44).addBox(-2.0F, -11.0F, -1.0F, 3.0F, 11.0F, 3.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-1.0F, 13.0F, -5.0F, 0.0873F, 0.3054F, 0.0F));

		PartDefinition cube_r20 = leg8.addOrReplaceChild("cube_r20",
				CubeListBuilder.create().texOffs(0, 68).addBox(-2.0F, -3.0F, -1.0F, 3.0F, 3.0F, 6.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-1.0F, 2.0F, -5.0F, 0.0873F, 0.3054F, 0.0F));

		PartDefinition arms = body.addOrReplaceChild("arms", CubeListBuilder.create(),
				PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition arm1 = arms.addOrReplaceChild("arm1", CubeListBuilder.create(),
				PartPose.offset(9.0F, -11.0F, -6.0F));

		PartDefinition cube_r21 = arm1.addOrReplaceChild("cube_r21",
				CubeListBuilder.create().texOffs(62, 44).addBox(-4.0F, -2.0F, -1.0F, 5.0F, 2.0F, 1.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(15.0F, 0.0F, -3.0F, 0.0F, -0.1309F, 0.0F));

		PartDefinition cube_r22 = arm1.addOrReplaceChild("cube_r22",
				CubeListBuilder.create().texOffs(54, 47).addBox(-7.0F, -4.0F, -1.0F, 8.0F, 4.0F, 4.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(11.0F, 1.0F, -5.0F, 0.0F, -0.1309F, -0.1309F));

		PartDefinition cube_r23 = arm1.addOrReplaceChild("cube_r23",
				CubeListBuilder.create().texOffs(78, 14).addBox(-6.0F, -3.0F, -1.0F, 7.0F, 3.0F, 3.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(4.0F, 1.0F, -4.0F, 0.0F, 0.6109F, -0.1309F));

		PartDefinition arm2 = arms.addOrReplaceChild("arm2", CubeListBuilder.create(),
				PartPose.offset(9.0F, -11.0F, 6.0F));

		PartDefinition cube_r24 = arm2.addOrReplaceChild("cube_r24",
				CubeListBuilder.create().texOffs(80, 36).addBox(-4.0F, -2.0F, -1.0F, 5.0F, 2.0F, 1.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(16.0F, 0.0F, 6.0F, 0.0F, -0.1309F, 0.0F));

		PartDefinition cube_r25 = arm2.addOrReplaceChild("cube_r25",
				CubeListBuilder.create().texOffs(54, 55).addBox(-7.0F, -4.0F, -1.0F, 8.0F, 4.0F, 4.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(12.0F, 1.0F, 4.0F, 0.0F, -0.1309F, -0.1309F));

		PartDefinition cube_r26 = arm2.addOrReplaceChild("cube_r26",
				CubeListBuilder.create().texOffs(80, 30).addBox(-6.0F, -3.0F, -1.0F, 7.0F, 3.0F, 3.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(5.0F, 1.0F, 3.0F, 0.0F, -0.6109F, -0.1309F));

		PartDefinition mouth = partdefinition.addOrReplaceChild("mouth", CubeListBuilder.create(),
				PartPose.offset(0.0F, 24.0F, 0.0F));

		PartDefinition rightmouth = mouth.addOrReplaceChild("rightmouth", CubeListBuilder.create(),
				PartPose.offset(-5.0F, -12.0F, -13.0F));

		PartDefinition mouth_1_r1 = rightmouth.addOrReplaceChild("mouth_1_r1",
				CubeListBuilder.create().texOffs(66, 30).addBox(0.1749F, -1.1617F, -1.4374F, 5.0F, 3.0F, 2.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.0314F, 0.1222F, 0.0436F));

		PartDefinition leftmouth = mouth.addOrReplaceChild("leftmouth", CubeListBuilder.create(),
				PartPose.offset(5.0F, -12.0F, -13.0F));

		PartDefinition mouth_2_r1 = leftmouth.addOrReplaceChild("mouth_2_r1",
				CubeListBuilder.create().texOffs(78, 58).addBox(-5.0735F, -1.2686F, -0.8137F, 5.0F, 3.0F, 2.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.0846F, 0.012F, -0.383F, -0.0314F, -0.1222F, -0.0436F));

		return LayerDefinition.create(meshdefinition, 128, 128);
	}

	@Override
	public void setupAnim(Entity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw,
			float headPitch) {

	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay,
			float red, float green, float blue, float alpha) {
		tail.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		body.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		mouth.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}
}