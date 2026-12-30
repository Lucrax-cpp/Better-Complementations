package net.mcreator.bettercomplementations.item;

import net.neoforged.neoforge.registries.DeferredHolder;

import net.minecraft.world.item.equipment.EquipmentAssets;
import net.minecraft.world.item.equipment.ArmorType;
import net.minecraft.world.item.equipment.ArmorMaterial;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.minecraft.world.item.Item;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.tags.TagKey;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.Identifier;
import net.minecraft.core.registries.Registries;

import net.mcreator.bettercomplementations.BettercomplementationsMod;

import java.util.Map;

public abstract class ExoskeletonBootsItem extends Item {
	public static ArmorMaterial ARMOR_MATERIAL = new ArmorMaterial(15, Map.of(ArmorType.BOOTS, 1, ArmorType.LEGGINGS, 0, ArmorType.CHESTPLATE, 0, ArmorType.HELMET, 0, ArmorType.BODY, 0), 9,
			DeferredHolder.create(Registries.SOUND_EVENT, Identifier.parse("block.bone_block.place")), 2.5f, 0.1f, TagKey.create(Registries.ITEM, Identifier.parse("bettercomplementations:exoskeleton_boots_repair_items")),
			ResourceKey.create(EquipmentAssets.ROOT_ID, Identifier.parse("bettercomplementations:exoskeleton_boots")));

	private ExoskeletonBootsItem(Item.Properties properties) {
		super(properties);
	}

	public static class Boots extends ExoskeletonBootsItem {
		public Boots(Item.Properties properties) {
			super(properties.humanoidArmor(ARMOR_MATERIAL, ArmorType.BOOTS)
					.attributes(ItemAttributeModifiers.builder().add(Attributes.ARMOR, new AttributeModifier(Identifier.withDefaultNamespace("armor.boots"), 1, AttributeModifier.Operation.ADD_VALUE), EquipmentSlotGroup.FEET)
							.add(Attributes.ARMOR_TOUGHNESS, new AttributeModifier(Identifier.withDefaultNamespace("armor.boots"), 2.5, AttributeModifier.Operation.ADD_VALUE), EquipmentSlotGroup.FEET)
							.add(Attributes.KNOCKBACK_RESISTANCE, new AttributeModifier(Identifier.withDefaultNamespace("armor.boots"), 0.1, AttributeModifier.Operation.ADD_VALUE), EquipmentSlotGroup.FEET).add(Attributes.FALL_DAMAGE_MULTIPLIER,
									new AttributeModifier(Identifier.fromNamespaceAndPath(BettercomplementationsMod.MODID, "exoskeleton_boots_0.boots"), 0.75, AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL), EquipmentSlotGroup.FEET)
							.build()));
		}
	}
}