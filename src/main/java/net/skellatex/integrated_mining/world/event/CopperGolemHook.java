package net.skellatex.integrated_mining.world.event;

import com.blackgear.vanillabackport.common.level.entities.mob.animal.golem.copper_golem.CopperGolem;
import com.blackgear.vanillabackport.common.registries.entities.ModEntityTypes;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import net.neoforged.neoforge.event.entity.EntityJoinLevelEvent;

public class CopperGolemHook {

    public static void handleCopperGolem(EntityJoinLevelEvent event) {
        if (event.loadedFromDisk()) return;
        if (event.getLevel().isClientSide()) return;

        Entity entity = event.getEntity();

        if (entity instanceof com.teamabnormals.caverns_and_chasms.common.entity.animal.CopperGolem CCCcopperGolem) {
            event.setCanceled(true);

            Level level = event.getLevel();
            CopperGolem VBCopperGolem = new CopperGolem(ModEntityTypes.COPPER_GOLEM.get(), level);
            VBCopperGolem.moveTo(CCCcopperGolem.getX(), CCCcopperGolem.getY(), CCCcopperGolem.getZ(),
                    CCCcopperGolem.getYRot(), CCCcopperGolem.getXRot());
            level.addFreshEntity(VBCopperGolem);
        }
    }
}
