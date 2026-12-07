package net.mcreator.bettercomplementations.world.inventory;

import net.neoforged.neoforge.transfer.transaction.Transaction;
import net.neoforged.neoforge.transfer.item.VanillaContainerWrapper;
import net.neoforged.neoforge.transfer.item.ResourceHandlerSlot;
import net.neoforged.neoforge.transfer.item.ItemUtil;
import net.neoforged.neoforge.transfer.item.ItemStacksResourceHandler;
import net.neoforged.neoforge.transfer.item.ItemResource;
import net.neoforged.neoforge.transfer.access.ItemAccess;
import net.neoforged.neoforge.transfer.ResourceHandler;
import net.neoforged.neoforge.capabilities.Capabilities;

import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BaseContainerBlockEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.inventory.ContainerLevelAccess;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.Container;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.core.BlockPos;

import net.mcreator.bettercomplementations.procedures.CloseBarrelProcedure;
import net.mcreator.bettercomplementations.init.BettercomplementationsModMenus;

import java.util.function.Supplier;
import java.util.Map;
import java.util.HashMap;
import java.util.Collections;

public class DiamondBarrelGUIMenu extends AbstractContainerMenu implements BettercomplementationsModMenus.MenuAccessor {
	public final Map<String, Object> menuState = new HashMap<>() {
		@Override
		public Object put(String key, Object value) {
			if (!this.containsKey(key) && this.size() >= 73)
				return null;
			return super.put(key, value);
		}
	};
	public final Level world;
	public final Player entity;
	public int x, y, z;
	private ContainerLevelAccess access = ContainerLevelAccess.NULL;
	private ResourceHandler<ItemResource> internal;
	private final Map<Integer, Slot> customSlots = new HashMap<>();
	private boolean bound = false;
	private Supplier<Boolean> boundItemMatcher = null;
	private Entity boundEntity = null;
	private BlockEntity boundBlockEntity = null;

	public DiamondBarrelGUIMenu(int id, Inventory inv, FriendlyByteBuf extraData) {
		super(BettercomplementationsModMenus.DIAMOND_BARREL_GUI.get(), id);
		this.entity = inv.player;
		this.world = inv.player.level();
		this.internal = new ItemStacksResourceHandler(72);
		BlockPos pos = null;
		if (extraData != null) {
			pos = extraData.readBlockPos();
			this.x = pos.getX();
			this.y = pos.getY();
			this.z = pos.getZ();
			access = ContainerLevelAccess.create(world, pos);
		}
		if (pos != null) {
			if (extraData.readableBytes() == 1) {
				byte hand = extraData.readByte();
				ItemStack itemstack = hand == 0 ? this.entity.getMainHandItem() : this.entity.getOffhandItem();
				this.boundItemMatcher = () -> itemstack == (hand == 0 ? this.entity.getMainHandItem() : this.entity.getOffhandItem());
				ResourceHandler<ItemResource> cap = itemstack.getCapability(Capabilities.Item.ITEM, ItemAccess.forPlayerSlot(this.entity, hand == 0 ? this.entity.getInventory().getSelectedSlot() : Inventory.SLOT_OFFHAND));
				if (cap != null) {
					this.internal = cap;
					this.bound = true;
				}
			} else if (extraData.readableBytes() > 1) {
				extraData.readByte();
				boundEntity = world.getEntity(extraData.readVarInt());
				if (boundEntity != null) {
					ResourceHandler<ItemResource> cap = boundEntity.getCapability(Capabilities.Item.ENTITY);
					if (cap != null) {
						this.internal = cap;
						this.bound = true;
					}
				}
			} else {
				boundBlockEntity = this.world.getBlockEntity(pos);
				if (boundBlockEntity instanceof BaseContainerBlockEntity baseContainerBlockEntity) {
					this.internal = VanillaContainerWrapper.of(baseContainerBlockEntity);
					this.bound = true;
				}
			}
		}
		this.customSlots.put(0, this.addSlot(new ResourceHandlerSlot(internal, this::setItemInSlot, 0, 7, 18) {
			private final int slot = 0;
			private int x = DiamondBarrelGUIMenu.this.x;
			private int y = DiamondBarrelGUIMenu.this.y;
		}));
		this.customSlots.put(1, this.addSlot(new ResourceHandlerSlot(internal, this::setItemInSlot, 1, 25, 18) {
			private final int slot = 1;
			private int x = DiamondBarrelGUIMenu.this.x;
			private int y = DiamondBarrelGUIMenu.this.y;
		}));
		this.customSlots.put(2, this.addSlot(new ResourceHandlerSlot(internal, this::setItemInSlot, 2, 43, 18) {
			private final int slot = 2;
			private int x = DiamondBarrelGUIMenu.this.x;
			private int y = DiamondBarrelGUIMenu.this.y;
		}));
		this.customSlots.put(3, this.addSlot(new ResourceHandlerSlot(internal, this::setItemInSlot, 3, 61, 18) {
			private final int slot = 3;
			private int x = DiamondBarrelGUIMenu.this.x;
			private int y = DiamondBarrelGUIMenu.this.y;
		}));
		this.customSlots.put(4, this.addSlot(new ResourceHandlerSlot(internal, this::setItemInSlot, 4, 79, 18) {
			private final int slot = 4;
			private int x = DiamondBarrelGUIMenu.this.x;
			private int y = DiamondBarrelGUIMenu.this.y;
		}));
		this.customSlots.put(5, this.addSlot(new ResourceHandlerSlot(internal, this::setItemInSlot, 5, 97, 18) {
			private final int slot = 5;
			private int x = DiamondBarrelGUIMenu.this.x;
			private int y = DiamondBarrelGUIMenu.this.y;
		}));
		this.customSlots.put(6, this.addSlot(new ResourceHandlerSlot(internal, this::setItemInSlot, 6, 115, 18) {
			private final int slot = 6;
			private int x = DiamondBarrelGUIMenu.this.x;
			private int y = DiamondBarrelGUIMenu.this.y;
		}));
		this.customSlots.put(7, this.addSlot(new ResourceHandlerSlot(internal, this::setItemInSlot, 7, 133, 18) {
			private final int slot = 7;
			private int x = DiamondBarrelGUIMenu.this.x;
			private int y = DiamondBarrelGUIMenu.this.y;
		}));
		this.customSlots.put(8, this.addSlot(new ResourceHandlerSlot(internal, this::setItemInSlot, 8, 151, 18) {
			private final int slot = 8;
			private int x = DiamondBarrelGUIMenu.this.x;
			private int y = DiamondBarrelGUIMenu.this.y;
		}));
		this.customSlots.put(9, this.addSlot(new ResourceHandlerSlot(internal, this::setItemInSlot, 9, 169, 18) {
			private final int slot = 9;
			private int x = DiamondBarrelGUIMenu.this.x;
			private int y = DiamondBarrelGUIMenu.this.y;
		}));
		this.customSlots.put(10, this.addSlot(new ResourceHandlerSlot(internal, this::setItemInSlot, 10, 187, 18) {
			private final int slot = 10;
			private int x = DiamondBarrelGUIMenu.this.x;
			private int y = DiamondBarrelGUIMenu.this.y;
		}));
		this.customSlots.put(11, this.addSlot(new ResourceHandlerSlot(internal, this::setItemInSlot, 11, 205, 18) {
			private final int slot = 11;
			private int x = DiamondBarrelGUIMenu.this.x;
			private int y = DiamondBarrelGUIMenu.this.y;
		}));
		this.customSlots.put(12, this.addSlot(new ResourceHandlerSlot(internal, this::setItemInSlot, 12, 7, 36) {
			private final int slot = 12;
			private int x = DiamondBarrelGUIMenu.this.x;
			private int y = DiamondBarrelGUIMenu.this.y;
		}));
		this.customSlots.put(13, this.addSlot(new ResourceHandlerSlot(internal, this::setItemInSlot, 13, 25, 36) {
			private final int slot = 13;
			private int x = DiamondBarrelGUIMenu.this.x;
			private int y = DiamondBarrelGUIMenu.this.y;
		}));
		this.customSlots.put(14, this.addSlot(new ResourceHandlerSlot(internal, this::setItemInSlot, 14, 43, 36) {
			private final int slot = 14;
			private int x = DiamondBarrelGUIMenu.this.x;
			private int y = DiamondBarrelGUIMenu.this.y;
		}));
		this.customSlots.put(15, this.addSlot(new ResourceHandlerSlot(internal, this::setItemInSlot, 15, 61, 36) {
			private final int slot = 15;
			private int x = DiamondBarrelGUIMenu.this.x;
			private int y = DiamondBarrelGUIMenu.this.y;
		}));
		this.customSlots.put(16, this.addSlot(new ResourceHandlerSlot(internal, this::setItemInSlot, 16, 79, 36) {
			private final int slot = 16;
			private int x = DiamondBarrelGUIMenu.this.x;
			private int y = DiamondBarrelGUIMenu.this.y;
		}));
		this.customSlots.put(17, this.addSlot(new ResourceHandlerSlot(internal, this::setItemInSlot, 17, 97, 36) {
			private final int slot = 17;
			private int x = DiamondBarrelGUIMenu.this.x;
			private int y = DiamondBarrelGUIMenu.this.y;
		}));
		this.customSlots.put(18, this.addSlot(new ResourceHandlerSlot(internal, this::setItemInSlot, 18, 115, 36) {
			private final int slot = 18;
			private int x = DiamondBarrelGUIMenu.this.x;
			private int y = DiamondBarrelGUIMenu.this.y;
		}));
		this.customSlots.put(19, this.addSlot(new ResourceHandlerSlot(internal, this::setItemInSlot, 19, 133, 36) {
			private final int slot = 19;
			private int x = DiamondBarrelGUIMenu.this.x;
			private int y = DiamondBarrelGUIMenu.this.y;
		}));
		this.customSlots.put(20, this.addSlot(new ResourceHandlerSlot(internal, this::setItemInSlot, 20, 151, 36) {
			private final int slot = 20;
			private int x = DiamondBarrelGUIMenu.this.x;
			private int y = DiamondBarrelGUIMenu.this.y;
		}));
		this.customSlots.put(21, this.addSlot(new ResourceHandlerSlot(internal, this::setItemInSlot, 21, 169, 36) {
			private final int slot = 21;
			private int x = DiamondBarrelGUIMenu.this.x;
			private int y = DiamondBarrelGUIMenu.this.y;
		}));
		this.customSlots.put(22, this.addSlot(new ResourceHandlerSlot(internal, this::setItemInSlot, 22, 187, 36) {
			private final int slot = 22;
			private int x = DiamondBarrelGUIMenu.this.x;
			private int y = DiamondBarrelGUIMenu.this.y;
		}));
		this.customSlots.put(23, this.addSlot(new ResourceHandlerSlot(internal, this::setItemInSlot, 23, 205, 36) {
			private final int slot = 23;
			private int x = DiamondBarrelGUIMenu.this.x;
			private int y = DiamondBarrelGUIMenu.this.y;
		}));
		this.customSlots.put(24, this.addSlot(new ResourceHandlerSlot(internal, this::setItemInSlot, 24, 7, 54) {
			private final int slot = 24;
			private int x = DiamondBarrelGUIMenu.this.x;
			private int y = DiamondBarrelGUIMenu.this.y;
		}));
		this.customSlots.put(25, this.addSlot(new ResourceHandlerSlot(internal, this::setItemInSlot, 25, 25, 54) {
			private final int slot = 25;
			private int x = DiamondBarrelGUIMenu.this.x;
			private int y = DiamondBarrelGUIMenu.this.y;
		}));
		this.customSlots.put(26, this.addSlot(new ResourceHandlerSlot(internal, this::setItemInSlot, 26, 43, 54) {
			private final int slot = 26;
			private int x = DiamondBarrelGUIMenu.this.x;
			private int y = DiamondBarrelGUIMenu.this.y;
		}));
		this.customSlots.put(27, this.addSlot(new ResourceHandlerSlot(internal, this::setItemInSlot, 27, 61, 54) {
			private final int slot = 27;
			private int x = DiamondBarrelGUIMenu.this.x;
			private int y = DiamondBarrelGUIMenu.this.y;
		}));
		this.customSlots.put(28, this.addSlot(new ResourceHandlerSlot(internal, this::setItemInSlot, 28, 79, 54) {
			private final int slot = 28;
			private int x = DiamondBarrelGUIMenu.this.x;
			private int y = DiamondBarrelGUIMenu.this.y;
		}));
		this.customSlots.put(29, this.addSlot(new ResourceHandlerSlot(internal, this::setItemInSlot, 29, 97, 54) {
			private final int slot = 29;
			private int x = DiamondBarrelGUIMenu.this.x;
			private int y = DiamondBarrelGUIMenu.this.y;
		}));
		this.customSlots.put(30, this.addSlot(new ResourceHandlerSlot(internal, this::setItemInSlot, 30, 115, 54) {
			private final int slot = 30;
			private int x = DiamondBarrelGUIMenu.this.x;
			private int y = DiamondBarrelGUIMenu.this.y;
		}));
		this.customSlots.put(31, this.addSlot(new ResourceHandlerSlot(internal, this::setItemInSlot, 31, 133, 54) {
			private final int slot = 31;
			private int x = DiamondBarrelGUIMenu.this.x;
			private int y = DiamondBarrelGUIMenu.this.y;
		}));
		this.customSlots.put(32, this.addSlot(new ResourceHandlerSlot(internal, this::setItemInSlot, 32, 151, 54) {
			private final int slot = 32;
			private int x = DiamondBarrelGUIMenu.this.x;
			private int y = DiamondBarrelGUIMenu.this.y;
		}));
		this.customSlots.put(33, this.addSlot(new ResourceHandlerSlot(internal, this::setItemInSlot, 33, 169, 54) {
			private final int slot = 33;
			private int x = DiamondBarrelGUIMenu.this.x;
			private int y = DiamondBarrelGUIMenu.this.y;
		}));
		this.customSlots.put(34, this.addSlot(new ResourceHandlerSlot(internal, this::setItemInSlot, 34, 187, 54) {
			private final int slot = 34;
			private int x = DiamondBarrelGUIMenu.this.x;
			private int y = DiamondBarrelGUIMenu.this.y;
		}));
		this.customSlots.put(35, this.addSlot(new ResourceHandlerSlot(internal, this::setItemInSlot, 35, 205, 54) {
			private final int slot = 35;
			private int x = DiamondBarrelGUIMenu.this.x;
			private int y = DiamondBarrelGUIMenu.this.y;
		}));
		this.customSlots.put(36, this.addSlot(new ResourceHandlerSlot(internal, this::setItemInSlot, 36, 7, 72) {
			private final int slot = 36;
			private int x = DiamondBarrelGUIMenu.this.x;
			private int y = DiamondBarrelGUIMenu.this.y;
		}));
		this.customSlots.put(37, this.addSlot(new ResourceHandlerSlot(internal, this::setItemInSlot, 37, 25, 72) {
			private final int slot = 37;
			private int x = DiamondBarrelGUIMenu.this.x;
			private int y = DiamondBarrelGUIMenu.this.y;
		}));
		this.customSlots.put(38, this.addSlot(new ResourceHandlerSlot(internal, this::setItemInSlot, 38, 43, 72) {
			private final int slot = 38;
			private int x = DiamondBarrelGUIMenu.this.x;
			private int y = DiamondBarrelGUIMenu.this.y;
		}));
		this.customSlots.put(39, this.addSlot(new ResourceHandlerSlot(internal, this::setItemInSlot, 39, 61, 72) {
			private final int slot = 39;
			private int x = DiamondBarrelGUIMenu.this.x;
			private int y = DiamondBarrelGUIMenu.this.y;
		}));
		this.customSlots.put(40, this.addSlot(new ResourceHandlerSlot(internal, this::setItemInSlot, 40, 79, 72) {
			private final int slot = 40;
			private int x = DiamondBarrelGUIMenu.this.x;
			private int y = DiamondBarrelGUIMenu.this.y;
		}));
		this.customSlots.put(41, this.addSlot(new ResourceHandlerSlot(internal, this::setItemInSlot, 41, 97, 72) {
			private final int slot = 41;
			private int x = DiamondBarrelGUIMenu.this.x;
			private int y = DiamondBarrelGUIMenu.this.y;
		}));
		this.customSlots.put(42, this.addSlot(new ResourceHandlerSlot(internal, this::setItemInSlot, 42, 115, 72) {
			private final int slot = 42;
			private int x = DiamondBarrelGUIMenu.this.x;
			private int y = DiamondBarrelGUIMenu.this.y;
		}));
		this.customSlots.put(43, this.addSlot(new ResourceHandlerSlot(internal, this::setItemInSlot, 43, 133, 72) {
			private final int slot = 43;
			private int x = DiamondBarrelGUIMenu.this.x;
			private int y = DiamondBarrelGUIMenu.this.y;
		}));
		this.customSlots.put(44, this.addSlot(new ResourceHandlerSlot(internal, this::setItemInSlot, 44, 151, 72) {
			private final int slot = 44;
			private int x = DiamondBarrelGUIMenu.this.x;
			private int y = DiamondBarrelGUIMenu.this.y;
		}));
		this.customSlots.put(45, this.addSlot(new ResourceHandlerSlot(internal, this::setItemInSlot, 45, 169, 72) {
			private final int slot = 45;
			private int x = DiamondBarrelGUIMenu.this.x;
			private int y = DiamondBarrelGUIMenu.this.y;
		}));
		this.customSlots.put(46, this.addSlot(new ResourceHandlerSlot(internal, this::setItemInSlot, 46, 187, 72) {
			private final int slot = 46;
			private int x = DiamondBarrelGUIMenu.this.x;
			private int y = DiamondBarrelGUIMenu.this.y;
		}));
		this.customSlots.put(47, this.addSlot(new ResourceHandlerSlot(internal, this::setItemInSlot, 47, 205, 72) {
			private final int slot = 47;
			private int x = DiamondBarrelGUIMenu.this.x;
			private int y = DiamondBarrelGUIMenu.this.y;
		}));
		this.customSlots.put(48, this.addSlot(new ResourceHandlerSlot(internal, this::setItemInSlot, 48, 7, 90) {
			private final int slot = 48;
			private int x = DiamondBarrelGUIMenu.this.x;
			private int y = DiamondBarrelGUIMenu.this.y;
		}));
		this.customSlots.put(49, this.addSlot(new ResourceHandlerSlot(internal, this::setItemInSlot, 49, 25, 90) {
			private final int slot = 49;
			private int x = DiamondBarrelGUIMenu.this.x;
			private int y = DiamondBarrelGUIMenu.this.y;
		}));
		this.customSlots.put(50, this.addSlot(new ResourceHandlerSlot(internal, this::setItemInSlot, 50, 43, 90) {
			private final int slot = 50;
			private int x = DiamondBarrelGUIMenu.this.x;
			private int y = DiamondBarrelGUIMenu.this.y;
		}));
		this.customSlots.put(51, this.addSlot(new ResourceHandlerSlot(internal, this::setItemInSlot, 51, 61, 90) {
			private final int slot = 51;
			private int x = DiamondBarrelGUIMenu.this.x;
			private int y = DiamondBarrelGUIMenu.this.y;
		}));
		this.customSlots.put(52, this.addSlot(new ResourceHandlerSlot(internal, this::setItemInSlot, 52, 79, 90) {
			private final int slot = 52;
			private int x = DiamondBarrelGUIMenu.this.x;
			private int y = DiamondBarrelGUIMenu.this.y;
		}));
		this.customSlots.put(53, this.addSlot(new ResourceHandlerSlot(internal, this::setItemInSlot, 53, 97, 90) {
			private final int slot = 53;
			private int x = DiamondBarrelGUIMenu.this.x;
			private int y = DiamondBarrelGUIMenu.this.y;
		}));
		this.customSlots.put(54, this.addSlot(new ResourceHandlerSlot(internal, this::setItemInSlot, 54, 115, 90) {
			private final int slot = 54;
			private int x = DiamondBarrelGUIMenu.this.x;
			private int y = DiamondBarrelGUIMenu.this.y;
		}));
		this.customSlots.put(55, this.addSlot(new ResourceHandlerSlot(internal, this::setItemInSlot, 55, 133, 90) {
			private final int slot = 55;
			private int x = DiamondBarrelGUIMenu.this.x;
			private int y = DiamondBarrelGUIMenu.this.y;
		}));
		this.customSlots.put(56, this.addSlot(new ResourceHandlerSlot(internal, this::setItemInSlot, 56, 151, 90) {
			private final int slot = 56;
			private int x = DiamondBarrelGUIMenu.this.x;
			private int y = DiamondBarrelGUIMenu.this.y;
		}));
		this.customSlots.put(57, this.addSlot(new ResourceHandlerSlot(internal, this::setItemInSlot, 57, 169, 90) {
			private final int slot = 57;
			private int x = DiamondBarrelGUIMenu.this.x;
			private int y = DiamondBarrelGUIMenu.this.y;
		}));
		this.customSlots.put(58, this.addSlot(new ResourceHandlerSlot(internal, this::setItemInSlot, 58, 187, 90) {
			private final int slot = 58;
			private int x = DiamondBarrelGUIMenu.this.x;
			private int y = DiamondBarrelGUIMenu.this.y;
		}));
		this.customSlots.put(59, this.addSlot(new ResourceHandlerSlot(internal, this::setItemInSlot, 59, 205, 90) {
			private final int slot = 59;
			private int x = DiamondBarrelGUIMenu.this.x;
			private int y = DiamondBarrelGUIMenu.this.y;
		}));
		this.customSlots.put(60, this.addSlot(new ResourceHandlerSlot(internal, this::setItemInSlot, 60, 7, 108) {
			private final int slot = 60;
			private int x = DiamondBarrelGUIMenu.this.x;
			private int y = DiamondBarrelGUIMenu.this.y;
		}));
		this.customSlots.put(61, this.addSlot(new ResourceHandlerSlot(internal, this::setItemInSlot, 61, 25, 108) {
			private final int slot = 61;
			private int x = DiamondBarrelGUIMenu.this.x;
			private int y = DiamondBarrelGUIMenu.this.y;
		}));
		this.customSlots.put(62, this.addSlot(new ResourceHandlerSlot(internal, this::setItemInSlot, 62, 43, 108) {
			private final int slot = 62;
			private int x = DiamondBarrelGUIMenu.this.x;
			private int y = DiamondBarrelGUIMenu.this.y;
		}));
		this.customSlots.put(63, this.addSlot(new ResourceHandlerSlot(internal, this::setItemInSlot, 63, 61, 108) {
			private final int slot = 63;
			private int x = DiamondBarrelGUIMenu.this.x;
			private int y = DiamondBarrelGUIMenu.this.y;
		}));
		this.customSlots.put(64, this.addSlot(new ResourceHandlerSlot(internal, this::setItemInSlot, 64, 79, 108) {
			private final int slot = 64;
			private int x = DiamondBarrelGUIMenu.this.x;
			private int y = DiamondBarrelGUIMenu.this.y;
		}));
		this.customSlots.put(65, this.addSlot(new ResourceHandlerSlot(internal, this::setItemInSlot, 65, 97, 108) {
			private final int slot = 65;
			private int x = DiamondBarrelGUIMenu.this.x;
			private int y = DiamondBarrelGUIMenu.this.y;
		}));
		this.customSlots.put(66, this.addSlot(new ResourceHandlerSlot(internal, this::setItemInSlot, 66, 115, 108) {
			private final int slot = 66;
			private int x = DiamondBarrelGUIMenu.this.x;
			private int y = DiamondBarrelGUIMenu.this.y;
		}));
		this.customSlots.put(67, this.addSlot(new ResourceHandlerSlot(internal, this::setItemInSlot, 67, 133, 108) {
			private final int slot = 67;
			private int x = DiamondBarrelGUIMenu.this.x;
			private int y = DiamondBarrelGUIMenu.this.y;
		}));
		this.customSlots.put(68, this.addSlot(new ResourceHandlerSlot(internal, this::setItemInSlot, 68, 151, 108) {
			private final int slot = 68;
			private int x = DiamondBarrelGUIMenu.this.x;
			private int y = DiamondBarrelGUIMenu.this.y;
		}));
		this.customSlots.put(69, this.addSlot(new ResourceHandlerSlot(internal, this::setItemInSlot, 69, 169, 108) {
			private final int slot = 69;
			private int x = DiamondBarrelGUIMenu.this.x;
			private int y = DiamondBarrelGUIMenu.this.y;
		}));
		this.customSlots.put(70, this.addSlot(new ResourceHandlerSlot(internal, this::setItemInSlot, 70, 187, 108) {
			private final int slot = 70;
			private int x = DiamondBarrelGUIMenu.this.x;
			private int y = DiamondBarrelGUIMenu.this.y;
		}));
		this.customSlots.put(71, this.addSlot(new ResourceHandlerSlot(internal, this::setItemInSlot, 71, 205, 108) {
			private final int slot = 71;
			private int x = DiamondBarrelGUIMenu.this.x;
			private int y = DiamondBarrelGUIMenu.this.y;
		}));
		for (int si = 0; si < 3; ++si)
			for (int sj = 0; sj < 9; ++sj)
				this.addSlot(new Slot(inv, sj + (si + 1) * 9, 26 + 8 + sj * 18, 50 + 84 + si * 18));
		for (int si = 0; si < 9; ++si)
			this.addSlot(new Slot(inv, si, 26 + 8 + si * 18, 50 + 142));
	}

	private void setItemInSlot(int index, ItemResource resource, int amount) {
		if (internal instanceof ItemStacksResourceHandler handler) {
			handler.set(index, resource, amount);
		} else if (boundBlockEntity instanceof Container container) {
			container.setItem(index, resource.toStack(Math.max(0, amount)));
		} else {
			try (var tx = Transaction.openRoot()) {
				if (!internal.getResource(index).isEmpty())
					internal.extract(index, internal.getResource(index), internal.getAmountAsInt(index), tx);
				if (!resource.isEmpty() && amount > 0)
					internal.insert(index, resource, amount, tx);
				tx.commit();
			}
		}
	}

	@Override
	public boolean stillValid(Player player) {
		if (this.bound) {
			if (this.boundItemMatcher != null)
				return this.boundItemMatcher.get();
			else if (this.boundBlockEntity != null)
				return AbstractContainerMenu.stillValid(this.access, player, this.boundBlockEntity.getBlockState().getBlock());
			else if (this.boundEntity != null)
				return this.boundEntity.isAlive();
		}
		return true;
	}

	@Override
	public ItemStack quickMoveStack(Player playerIn, int index) {
		ItemStack itemstack = ItemStack.EMPTY;
		Slot slot = this.slots.get(index);
		if (slot != null && slot.hasItem()) {
			ItemStack itemstack1 = slot.getItem();
			itemstack = itemstack1.copy();
			if (index < 72) {
				if (!this.moveItemStackTo(itemstack1, 72, this.slots.size(), true))
					return ItemStack.EMPTY;
				slot.onQuickCraft(itemstack1, itemstack);
			} else if (!this.moveItemStackTo(itemstack1, 0, 72, false)) {
				if (index < 72 + 27) {
					if (!this.moveItemStackTo(itemstack1, 72 + 27, this.slots.size(), true))
						return ItemStack.EMPTY;
				} else {
					if (!this.moveItemStackTo(itemstack1, 72, 72 + 27, false))
						return ItemStack.EMPTY;
				}
				return ItemStack.EMPTY;
			}
			if (itemstack1.isEmpty()) {
				slot.setByPlayer(ItemStack.EMPTY);
			} else {
				slot.setChanged();
			}
			if (itemstack1.getCount() == itemstack.getCount()) {
				return ItemStack.EMPTY;
			}
			slot.onTake(playerIn, itemstack1);
		}
		return itemstack;
	}

	@Override
	protected boolean moveItemStackTo(ItemStack itemStack, int startSlot, int endSlot, boolean backwards) {
		boolean anythingChanged = false;
		int destSlot = startSlot;
		if (backwards) {
			destSlot = endSlot - 1;
		}
		if (itemStack.isStackable()) {
			while (!itemStack.isEmpty() && (backwards ? destSlot >= startSlot : destSlot < endSlot)) {
				Slot slot = this.slots.get(destSlot);
				ItemStack target = slot.getItem();
				if (slot.mayPlace(target) && !target.isEmpty() && ItemStack.isSameItemSameComponents(itemStack, target)) {
					int totalStack = target.getCount() + itemStack.getCount();
					int maxStackSize = slot.getMaxStackSize(target);
					if (totalStack <= maxStackSize) {
						itemStack.setCount(0);
						target.setCount(totalStack);
						slot.set(target);
						anythingChanged = true;
					} else if (target.getCount() < maxStackSize) {
						itemStack.shrink(maxStackSize - target.getCount());
						target.setCount(maxStackSize);
						slot.set(target);
						anythingChanged = true;
					}
				}
				if (backwards) {
					destSlot--;
				} else {
					destSlot++;
				}
			}
		}
		if (!itemStack.isEmpty()) {
			if (backwards) {
				destSlot = endSlot - 1;
			} else {
				destSlot = startSlot;
			}
			while (backwards ? destSlot >= startSlot : destSlot < endSlot) {
				Slot slotx = this.slots.get(destSlot);
				ItemStack targetx = slotx.getItem();
				if (targetx.isEmpty() && slotx.mayPlace(itemStack)) {
					int maxStackSize = slotx.getMaxStackSize(itemStack);
					slotx.setByPlayer(itemStack.split(Math.min(itemStack.getCount(), maxStackSize)));
					slotx.setChanged();
					anythingChanged = true;
					break;
				}
				if (backwards) {
					destSlot--;
				} else {
					destSlot++;
				}
			}
		}
		return anythingChanged;
	}

	@Override
	public void removed(Player playerIn) {
		super.removed(playerIn);
		CloseBarrelProcedure.execute(world, x, y, z);
		if (!bound && playerIn instanceof ServerPlayer serverPlayer) {
			if (!serverPlayer.isAlive() || serverPlayer.hasDisconnected()) {
				for (int j = 0; j < internal.size(); ++j) {
					if (j == 0)
						continue;
					if (j == 1)
						continue;
					if (j == 2)
						continue;
					if (j == 3)
						continue;
					if (j == 4)
						continue;
					if (j == 5)
						continue;
					if (j == 6)
						continue;
					if (j == 7)
						continue;
					if (j == 8)
						continue;
					if (j == 9)
						continue;
					if (j == 10)
						continue;
					if (j == 11)
						continue;
					if (j == 12)
						continue;
					if (j == 13)
						continue;
					if (j == 14)
						continue;
					if (j == 15)
						continue;
					if (j == 16)
						continue;
					if (j == 17)
						continue;
					if (j == 18)
						continue;
					if (j == 19)
						continue;
					if (j == 20)
						continue;
					if (j == 21)
						continue;
					if (j == 22)
						continue;
					if (j == 23)
						continue;
					if (j == 24)
						continue;
					if (j == 25)
						continue;
					if (j == 26)
						continue;
					if (j == 27)
						continue;
					if (j == 28)
						continue;
					if (j == 29)
						continue;
					if (j == 30)
						continue;
					if (j == 31)
						continue;
					if (j == 32)
						continue;
					if (j == 33)
						continue;
					if (j == 34)
						continue;
					if (j == 35)
						continue;
					if (j == 36)
						continue;
					if (j == 37)
						continue;
					if (j == 38)
						continue;
					if (j == 39)
						continue;
					if (j == 40)
						continue;
					if (j == 41)
						continue;
					if (j == 42)
						continue;
					if (j == 43)
						continue;
					if (j == 44)
						continue;
					if (j == 45)
						continue;
					if (j == 46)
						continue;
					if (j == 47)
						continue;
					if (j == 48)
						continue;
					if (j == 49)
						continue;
					if (j == 50)
						continue;
					if (j == 51)
						continue;
					if (j == 52)
						continue;
					if (j == 53)
						continue;
					if (j == 54)
						continue;
					if (j == 55)
						continue;
					if (j == 56)
						continue;
					if (j == 57)
						continue;
					if (j == 58)
						continue;
					if (j == 59)
						continue;
					if (j == 60)
						continue;
					if (j == 61)
						continue;
					if (j == 62)
						continue;
					if (j == 63)
						continue;
					if (j == 64)
						continue;
					if (j == 65)
						continue;
					if (j == 66)
						continue;
					if (j == 67)
						continue;
					if (j == 68)
						continue;
					if (j == 69)
						continue;
					if (j == 70)
						continue;
					if (j == 71)
						continue;
					playerIn.drop(ItemUtil.getStack(internal, j), false);
					setItemInSlot(j, ItemResource.EMPTY, 0);
				}
			} else {
				for (int i = 0; i < internal.size(); ++i) {
					if (i == 0)
						continue;
					if (i == 1)
						continue;
					if (i == 2)
						continue;
					if (i == 3)
						continue;
					if (i == 4)
						continue;
					if (i == 5)
						continue;
					if (i == 6)
						continue;
					if (i == 7)
						continue;
					if (i == 8)
						continue;
					if (i == 9)
						continue;
					if (i == 10)
						continue;
					if (i == 11)
						continue;
					if (i == 12)
						continue;
					if (i == 13)
						continue;
					if (i == 14)
						continue;
					if (i == 15)
						continue;
					if (i == 16)
						continue;
					if (i == 17)
						continue;
					if (i == 18)
						continue;
					if (i == 19)
						continue;
					if (i == 20)
						continue;
					if (i == 21)
						continue;
					if (i == 22)
						continue;
					if (i == 23)
						continue;
					if (i == 24)
						continue;
					if (i == 25)
						continue;
					if (i == 26)
						continue;
					if (i == 27)
						continue;
					if (i == 28)
						continue;
					if (i == 29)
						continue;
					if (i == 30)
						continue;
					if (i == 31)
						continue;
					if (i == 32)
						continue;
					if (i == 33)
						continue;
					if (i == 34)
						continue;
					if (i == 35)
						continue;
					if (i == 36)
						continue;
					if (i == 37)
						continue;
					if (i == 38)
						continue;
					if (i == 39)
						continue;
					if (i == 40)
						continue;
					if (i == 41)
						continue;
					if (i == 42)
						continue;
					if (i == 43)
						continue;
					if (i == 44)
						continue;
					if (i == 45)
						continue;
					if (i == 46)
						continue;
					if (i == 47)
						continue;
					if (i == 48)
						continue;
					if (i == 49)
						continue;
					if (i == 50)
						continue;
					if (i == 51)
						continue;
					if (i == 52)
						continue;
					if (i == 53)
						continue;
					if (i == 54)
						continue;
					if (i == 55)
						continue;
					if (i == 56)
						continue;
					if (i == 57)
						continue;
					if (i == 58)
						continue;
					if (i == 59)
						continue;
					if (i == 60)
						continue;
					if (i == 61)
						continue;
					if (i == 62)
						continue;
					if (i == 63)
						continue;
					if (i == 64)
						continue;
					if (i == 65)
						continue;
					if (i == 66)
						continue;
					if (i == 67)
						continue;
					if (i == 68)
						continue;
					if (i == 69)
						continue;
					if (i == 70)
						continue;
					if (i == 71)
						continue;
					playerIn.getInventory().placeItemBackInInventory(ItemUtil.getStack(internal, i));
					setItemInSlot(i, ItemResource.EMPTY, 0);
				}
			}
		}
	}

	@Override
	public Map<Integer, Slot> getSlots() {
		return Collections.unmodifiableMap(customSlots);
	}

	@Override
	public Map<String, Object> getMenuState() {
		return menuState;
	}
}