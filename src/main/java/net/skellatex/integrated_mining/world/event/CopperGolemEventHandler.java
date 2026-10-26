package net.skellatex.integrated_mining.world.event;

import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModList;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.EntityJoinLevelEvent;
import net.skellatex.integrated_mining.IntegratedMining;

@EventBusSubscriber(modid = IntegratedMining.MOD_ID)
public class CopperGolemEventHandler {

    @SubscribeEvent
    public static void onEntityJoinLevel(EntityJoinLevelEvent event) {
        if (!ModList.get().isLoaded("vanillabackport") || (!ModList.get().isLoaded("caverns_and_chasms"))) return;
        CopperGolemHook.handleCopperGolem(event); // only reference is by class name
    }
}

