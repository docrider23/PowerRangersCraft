package com.docrider.powerrangerscraft.entity.boss;

import com.docrider.powerrangerscraft.entity.footsoldier.BaseFootsoldierEntity;
import com.docrider.powerrangerscraft.items.InSpaceItems;
import net.minecraft.ChatFormatting;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerBossEvent;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.BossEvent;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;

import javax.annotation.Nullable;
import java.time.LocalDate;
import java.time.temporal.ChronoField;

public class PsychoRangerEntity extends BaseFootsoldierEntity {

    private final ServerBossEvent bossEvent = (ServerBossEvent)(new ServerBossEvent(Component.translatable(getDisplayName().getString()).withStyle(ChatFormatting.RED), BossEvent.BossBarColor.RED, BossEvent.BossBarOverlay.PROGRESS));

    public PsychoRangerEntity(EntityType<? extends BaseFootsoldierEntity> type, Level level) {
        super(type, level);
        NAME="dr_psycho_ranger";

        LocalDate localdate = LocalDate.now();
        int i = localdate.get(ChronoField.DAY_OF_MONTH);
        int j = localdate.get(ChronoField.MONTH_OF_YEAR);
        if (j == 6 && i == 22) {
            this.setItemSlot(EquipmentSlot.HEAD, new ItemStack(Blocks.AIR));
            this.armorDropChances[EquipmentSlot.HEAD.getIndex()] = 0.0F;
        }
        else this.setItemSlot(EquipmentSlot.HEAD, new ItemStack(InSpaceItems.IN_SPACE_HELMET.get()));
        this.setItemSlot(EquipmentSlot.CHEST, new ItemStack(InSpaceItems.IN_SPACE_CHESTPLATE.get()));
        this.setItemSlot(EquipmentSlot.LEGS, new ItemStack(InSpaceItems.IN_SPACE_LEGGINGS.get()));

        switch (getRandom().nextInt(5)) {
            case 0:
                this.setItemSlot(EquipmentSlot.FEET, new ItemStack(InSpaceItems.PSYCHO_RED_BELT.get()));
                this.setItemSlot(EquipmentSlot.MAINHAND, new ItemStack(InSpaceItems.PSYCHO_SWORD.get()));
                break;
            case 1:
                this.setItemSlot(EquipmentSlot.FEET, new ItemStack(InSpaceItems.PSYCHO_BLACK_BELT.get()));
                this.setItemSlot(EquipmentSlot.MAINHAND, new ItemStack(InSpaceItems.PSYCHO_ROD.get()));
                break;
            case 2:
                this.setItemSlot(EquipmentSlot.FEET, new ItemStack(InSpaceItems.PSYCHO_BLUE_BELT.get()));
                this.setItemSlot(EquipmentSlot.MAINHAND, new ItemStack(InSpaceItems.PSYCHO_AXE.get()));
                break;
            case 3:
                this.setItemSlot(EquipmentSlot.FEET, new ItemStack(InSpaceItems.PSYCHO_YELLOW_BELT.get()));
                this.setItemSlot(EquipmentSlot.MAINHAND, new ItemStack(InSpaceItems.PSYCHO_SLING.get()));
                break;
            case 4:
                this.setItemSlot(EquipmentSlot.FEET, new ItemStack(InSpaceItems.PSYCHO_PINK_BELT.get()));
                this.setItemSlot(EquipmentSlot.MAINHAND, new ItemStack(InSpaceItems.PSYCHO_BOW.get()));
                break;
        }
    }

    protected void customServerAiStep() {
        super.customServerAiStep();
        this.bossEvent.setProgress(this.getHealth() / this.getMaxHealth());
    }


    public void readAdditionalSaveData(CompoundTag p_31474_) {
        super.readAdditionalSaveData(p_31474_);
        if (this.hasCustomName()) {
            this.bossEvent.setName(this.getDisplayName());
        }
    }

    public void setCustomName(@Nullable Component p_31476_) {
        super.setCustomName(p_31476_);
        this.bossEvent.setName(this.getDisplayName());
    }

    public void startSeenByPlayer(ServerPlayer p_31483_) {
        super.startSeenByPlayer(p_31483_);
        this.bossEvent.addPlayer(p_31483_);
    }

    public void stopSeenByPlayer(ServerPlayer p_31488_) {
        super.stopSeenByPlayer(p_31488_);
        this.bossEvent.removePlayer(p_31488_);
    }


    public static AttributeSupplier.Builder setAttributes() {

        return Monster.createMonsterAttributes()
                .add(Attributes.FOLLOW_RANGE, 35.0D)
                .add(Attributes.MOVEMENT_SPEED,(double)0.2F)
                .add(Attributes.ATTACK_DAMAGE, 15.0D)
                .add(Attributes.ARMOR, 4.0D)
                .add(Attributes.MAX_HEALTH, 50.0D);
    }
}