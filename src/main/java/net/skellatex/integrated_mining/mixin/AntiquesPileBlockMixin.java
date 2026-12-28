package net.skellatex.integrated_mining.mixin;

import galena.oreganized.antiques.world.block.AntiquesPileBlock;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.storage.loot.LootTable;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(AntiquesPileBlock.class)
public class AntiquesPileBlockMixin {

    @Mutable
    @Shadow @Final
    public static ResourceKey<LootTable> POLISH_LOOT_TABLE;

    @Inject(method = "<clinit>", at = @At("TAIL"))
    private static void modify(CallbackInfo ci) {
        POLISH_LOOT_TABLE = ResourceKey.create(
                Registries.LOOT_TABLE, ResourceLocation.fromNamespaceAndPath("integrated_mining", "gameplay/antiques_polishing"));
    }

}
