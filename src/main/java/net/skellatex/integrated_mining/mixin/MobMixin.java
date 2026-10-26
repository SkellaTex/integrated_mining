package net.skellatex.integrated_mining.mixin;

import net.minecraft.util.RandomSource;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.item.ItemStack;
import net.neoforged.fml.ModList;
import net.skellatex.integrated_mining.IMConfig;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.Set;

import static net.skellatex.integrated_mining.compat.ModCompat.CAVERNS_AND_CHASMS_ID;

@Mixin(Mob.class)
public abstract class MobMixin {

    private static final Set<String> CC_SILVER_ITEMS = Set.of(
            "caverns_and_chasms:silver_helmet",
            "caverns_and_chasms:silver_chestplate",
            "caverns_and_chasms:silver_leggings",
            "caverns_and_chasms:silver_boots"
    );

    private static final Set<String> CC_COPPER_ITEMS = Set.of(
            "caverns_and_chasms:copper_helmet",
            "caverns_and_chasms:copper_chestplate",
            "caverns_and_chasms:copper_leggings",
            "caverns_and_chasms:copper_boots"
    );

    private static final Set<String> VB_COPPER_ITEMS = Set.of(
            "minecraft:copper_helmet",
            "minecraft:copper_chestplate",
            "minecraft:copper_leggings",
            "minecraft:copper_boots"
    );

    @Inject(
            method = "populateDefaultEquipmentSlots(Lnet/minecraft/util/RandomSource;Lnet/minecraft/world/DifficultyInstance;)V",
            at = @At("TAIL")
    )
    private void stripSilverArmor(RandomSource random, DifficultyInstance difficulty, CallbackInfo ci) {
        Mob self = (Mob) (Object) this;
        if (ModList.get().isLoaded(CAVERNS_AND_CHASMS_ID) && !IMConfig.COMMON.silverEquipmentCavernsAndChasms.get()) {
            for (EquipmentSlot slot : EquipmentSlot.values()) {
                if (slot.isArmor()) {
                    ItemStack stack = self.getItemBySlot(slot);
                    if (!stack.isEmpty() && CC_SILVER_ITEMS.contains(stack.getItem().builtInRegistryHolder().getRegisteredName())) {
                            self.setItemSlot(slot, ItemStack.EMPTY);
                        }
                    }
                }
            }
        if (ModList.get().isLoaded(CAVERNS_AND_CHASMS_ID) && !IMConfig.COMMON.CCCopperEquipment.get()) {
            for (EquipmentSlot slot : EquipmentSlot.values()) {
                if (slot.isArmor()) {
                    ItemStack stack = self.getItemBySlot(slot);
                    if (!stack.isEmpty() && CC_COPPER_ITEMS.contains(stack.getItem().builtInRegistryHolder().getRegisteredName())) {
                        self.setItemSlot(slot, ItemStack.EMPTY);
                    }
                }
            }
        }
        if (ModList.get().isLoaded("vanillabackport") && !IMConfig.COMMON.VBCopperEquipment.get()) {
            for (EquipmentSlot slot : EquipmentSlot.values()) {
                if (slot.isArmor()) {
                    ItemStack stack = self.getItemBySlot(slot);
                    if (!stack.isEmpty() && VB_COPPER_ITEMS.contains(stack.getItem().builtInRegistryHolder().getRegisteredName())) {
                        self.setItemSlot(slot, ItemStack.EMPTY);
                    }
                }
            }
        }
    }
}