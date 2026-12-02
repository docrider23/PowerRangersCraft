package com.docrider.powerrangerscraft.entity.footsoldier;

import com.docrider.powerrangerscraft.entity.MobsCore;
import com.docrider.powerrangerscraft.items.MobsItems;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class CrateriteEntity extends BaseFootsoldierEntity {

    public CrateriteEntity(EntityType<? extends BaseFootsoldierEntity> type, Level level) {
        super(type, level);
        NAME="craterite";
        this.setItemSlot(EquipmentSlot.MAINHAND, new ItemStack(MobsItems.CRATERITE_SWORD.get()));
    }

    public void remove(RemovalReason p_149847_) {
    	if ( this.isDeadOrDying()) {
    		if (this.random.nextInt(5) == 1) {
				BaseFootsoldierEntity boss = MobsCore.PSYCHO_RANGER.get().create(this.level());
				if (boss != null) {
					boss.moveTo(this.getX(), this.getY(), this.getZ(), this.getYRot(), 0.0F);
					this.level().addFreshEntity(boss);
				}
			}
		}
		super.remove(p_149847_);
	}
}