package net.skellatex.integrated_mining.mixin;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.storage.loot.LootContext;
import net.neoforged.fml.ModList;
import net.skellatex.integrated_mining.IMConfig;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;

import java.util.Set;

import net.minecraft.core.Holder;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.function.Consumer;

import static net.skellatex.integrated_mining.compat.ModCompat.CAVERNS_AND_CHASMS_ID;

@Mixin(LootItem.class)
public class LootItemMixin {

    @Shadow @Final
    private Holder<Item> item;

    private static final Set<String> CC_COPPER_HORSE_ARMOR = Set.of(
            "caverns_and_chasms:copper_horse_armor"
    );

    private static final Set<String> VB_COPPER_HORSE_ARMOR = Set.of(
            "minecraft:copper_horse_armor"
    );

    @Inject(method = "createItemStack", at = @At("HEAD"), cancellable = true)
    private void skipBlockedItem(Consumer<ItemStack> consumer, LootContext context, CallbackInfo ci) {
        if (ModList.get().isLoaded(CAVERNS_AND_CHASMS_ID) && !IMConfig.COMMON.CCCopperEquipment.get()) {
            if (CC_COPPER_HORSE_ARMOR.contains(this.item.value().builtInRegistryHolder().getRegisteredName())) {
                ci.cancel();
            }
        }
        if (ModList.get().isLoaded("vanillabackport") && !IMConfig.COMMON.VBCopperEquipment.get()) {
            if (VB_COPPER_HORSE_ARMOR.contains(this.item.value().builtInRegistryHolder().getRegisteredName())) {
                ci.cancel();
            }
        }
    }
}
