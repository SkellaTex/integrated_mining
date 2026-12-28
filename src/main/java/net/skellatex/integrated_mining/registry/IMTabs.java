package net.skellatex.integrated_mining.registry;

import java.util.function.Supplier;

import com.blackgear.vanillabackport.common.registries.items.ModItems;
import com.ordana.spelunkery.reg.ModBlocks;
import com.simibubi.create.AllCreativeModeTabs;
import com.teamabnormals.caverns_and_chasms.core.registry.CCBlocks;
import com.teamabnormals.caverns_and_chasms.core.registry.CCItems;
import galena.oreganized.argentum.index.ArgentumBlocks;
import galena.oreganized.argentum.index.ArgentumItems;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModList;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.orcinus.galosphere.init.GBlocks;
import net.orcinus.galosphere.init.GItems;
import net.skellatex.integrated_mining.IMConfig;
import net.skellatex.integrated_mining.IntegratedMining;

import static net.minecraft.world.item.CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS;
import static net.skellatex.integrated_mining.compat.ModCompat.*;

@EventBusSubscriber(modid = IntegratedMining.MOD_ID, bus = EventBusSubscriber.Bus.MOD)
public class IMTabs {

    private static final ResourceLocation GS_TAB = ResourceLocation.fromNamespaceAndPath(GALOSPHERE_ID, GALOSPHERE_ID);

    @SubscribeEvent
    public static void buildCreativeModeTabContents(BuildCreativeModeTabContentsEvent event) {
        ResourceKey<CreativeModeTab> tab = event.getTabKey();

        if (tab == CreativeModeTabs.BUILDING_BLOCKS) {
            if (ModList.get().isLoaded(CAVERNS_AND_CHASMS_ID) && ModList.get().isLoaded(OREGANIZED_ID)) {
                putBefore(event, Blocks.REDSTONE_BLOCK, CCOIntegration.BLEMISHED_SILVER_BLOCK);
                putAfter(event, CCOIntegration.BLEMISHED_SILVER_BLOCK.get(), CCOIntegration.BLEMISHED_SILVER_BRICKS);
                putAfter(event, CCOIntegration.BLEMISHED_SILVER_BRICKS.get(), CCOIntegration.BLEMISHED_SILVER_BRICK_STAIRS);
                putAfter(event, CCOIntegration.BLEMISHED_SILVER_BRICK_STAIRS.get(), CCOIntegration.BLEMISHED_SILVER_BRICK_SLAB);
                putAfter(event, CCOIntegration.BLEMISHED_SILVER_BRICK_SLAB.get(), CCOIntegration.BLEMISHED_SILVER_BRICK_WALL);
                putAfter(event, CCOIntegration.BLEMISHED_SILVER_BRICK_WALL.get(), CCOIntegration.BLEMISHED_CHISELED_SILVER_BRICKS);
                putAfter(event, CCOIntegration.BLEMISHED_CHISELED_SILVER_BRICKS.get(), CCOIntegration.BLEMISHED_SILVER_BARS);
                putAfter(event, CCOIntegration.BLEMISHED_SILVER_BARS.get(), CCOIntegration.BLEMISHED_SILVER_CHAIN);
                putAfter(event, CCOIntegration.BLEMISHED_SILVER_CHAIN.get(), CCOIntegration.BLEMISHED_MEDIUM_WEIGHTED_PRESSURE_PLATE);
                putAfter(event, CCOIntegration.BLEMISHED_MEDIUM_WEIGHTED_PRESSURE_PLATE.get(), CCOIntegration.TARNISHED_SILVER_BLOCK);
                putAfter(event, CCOIntegration.TARNISHED_SILVER_BLOCK.get(), CCOIntegration.TARNISHED_SILVER_BRICKS);
                putAfter(event, CCOIntegration.TARNISHED_SILVER_BRICKS.get(), CCOIntegration.TARNISHED_SILVER_BRICK_STAIRS);
                putAfter(event, CCOIntegration.TARNISHED_SILVER_BRICK_STAIRS.get(), CCOIntegration.TARNISHED_SILVER_BRICK_SLAB);
                putAfter(event, CCOIntegration.TARNISHED_SILVER_BRICK_SLAB.get(), CCOIntegration.TARNISHED_SILVER_BRICK_WALL);
                putAfter(event, CCOIntegration.TARNISHED_SILVER_BRICK_WALL.get(), CCOIntegration.TARNISHED_CHISELED_SILVER_BRICKS);
                putAfter(event, CCOIntegration.TARNISHED_CHISELED_SILVER_BRICKS.get(), CCOIntegration.TARNISHED_SILVER_BARS);
                putAfter(event, CCOIntegration.TARNISHED_SILVER_BARS.get(), CCOIntegration.TARNISHED_SILVER_CHAIN);
                putAfter(event, CCOIntegration.TARNISHED_SILVER_CHAIN.get(), CCOIntegration.TARNISHED_MEDIUM_WEIGHTED_PRESSURE_PLATE);
            }
        }

        if (tab == CreativeModeTabs.NATURAL_BLOCKS) {
            if (ModList.get().isLoaded(CAVERNS_AND_CHASMS_ID) && ModList.get().isLoaded(SPELUNKERY_ID)) {
                if (IMConfig.COMMON.roughGems.get()) {
                    putBefore(event, Blocks.RAW_GOLD_BLOCK, IMBlocks.ROUGH_SPINEL_BLOCK);
                }
                if (IMConfig.COMMON.mores.get()) {
                    putBefore(event, Blocks.GOLD_ORE, IMBlocks.ANDESITE_TIN_ORE);
                    putAfter(event, IMBlocks.ANDESITE_TIN_ORE.get(), IMBlocks.DIORITE_TIN_ORE);
                    putAfter(event, IMBlocks.DIORITE_TIN_ORE.get(), IMBlocks.GRANITE_TIN_ORE);
                    putAfter(event, IMBlocks.GRANITE_TIN_ORE.get(), IMBlocks.TUFF_TIN_ORE);
                    if (IMConfig.COMMON.defaultSilver.get()) {
                        putBefore(event, Blocks.REDSTONE_ORE, IMBlocks.ANDESITE_SILVER_ORE);
                        putAfter(event, IMBlocks.ANDESITE_SILVER_ORE.get(), IMBlocks.DIORITE_SILVER_ORE);
                        putAfter(event, IMBlocks.DIORITE_SILVER_ORE.get(), IMBlocks.GRANITE_SILVER_ORE);
                        putAfter(event, IMBlocks.GRANITE_SILVER_ORE.get(), IMBlocks.TUFF_SILVER_ORE);
                    }
                    putBefore(event, Blocks.DIAMOND_ORE, IMBlocks.ANDESITE_SPINEL_ORE);
                    putAfter(event, IMBlocks.ANDESITE_SPINEL_ORE.get(), IMBlocks.DIORITE_SPINEL_ORE);
                    putAfter(event, IMBlocks.DIORITE_SPINEL_ORE.get(), IMBlocks.GRANITE_SPINEL_ORE);
                    putAfter(event, IMBlocks.GRANITE_SPINEL_ORE.get(), IMBlocks.TUFF_SPINEL_ORE);
                }
            }
            if (ModList.get().isLoaded(GALOSPHERE_ID) && ModList.get().isLoaded(SPELUNKERY_ID)) {
                if (IMConfig.COMMON.mores.get()) {
                    putBefore(event, Blocks.COPPER_ORE, IMBlocks.ANDESITE_PALLADIUM_ORE);
                    putAfter(event, IMBlocks.ANDESITE_PALLADIUM_ORE.get(), IMBlocks.DIORITE_PALLADIUM_ORE);
                    putAfter(event, IMBlocks.DIORITE_PALLADIUM_ORE.get(), IMBlocks.GRANITE_PALLADIUM_ORE);
                    putAfter(event, IMBlocks.GRANITE_PALLADIUM_ORE.get(), IMBlocks.TUFF_PALLADIUM_ORE);
                }
            }
        }

        if (tab == CreativeModeTabs.INGREDIENTS) {
            if (ModList.get().isLoaded(CAVERNS_AND_CHASMS_ID) && ModList.get().isLoaded(SPELUNKERY_ID)) {
                if (IMConfig.COMMON.roughGems.get()) {
                    putBefore(event, Items.COAL, IMItems.ROUGH_SPINEL_SHARD);
                    putAfter(event, Items.GOLD_NUGGET, IMItems.SPINEL_SHARD);
                    putAfter(event, Items.RAW_GOLD, IMItems.ROUGH_SPINEL);
                }
                if (IMConfig.COMMON.rawNuggets.get()) {
                    putBefore(event, Items.COAL, IMItems.RAW_TIN_NUGGET);
                    if (IMConfig.COMMON.defaultSilver.get()) {
                        putAfter(event, IMItems.RAW_TIN_NUGGET, IMItems.RAW_SILVER_NUGGET);
                    }
                }
            }
            if (ModList.get().isLoaded(GALOSPHERE_ID) && ModList.get().isLoaded(SPELUNKERY_ID)) {
                if (IMConfig.COMMON.rawNuggets.get()) {
                    putBefore(event, Items.COAL, IMItems.RAW_PALLADIUM_NUGGET);
                }
            }
            if (ModList.get().isLoaded(CAVERNS_AND_CHASMS_ID) && ModList.get().isLoaded(OREGANIZED_ID)) {
                event.accept(CCOIntegration.BLEMISHED_SILVER_INGOT);
                event.accept(CCOIntegration.TARNISHED_SILVER_INGOT);
            }
        }
        if (ModList.get().isLoaded(GALOSPHERE_ID)) {
            if (ModList.get().isLoaded(CREATE_ID)) {
                if (event.getTabKey().equals(AllCreativeModeTabs.BASE_CREATIVE_TAB.getKey())) {
                    event.accept(IMItems.CRUSHED_RAW_PALLADIUM);
                }
                if (IMConfig.COMMON.oldSterling.get() && tab.location().equals(GS_TAB)) {
                    putBefore(event, GItems.STERLING_HELMET.get(), IMItems.PALLADIUM_UPGRADE_SMITHING_TEMPLATE);
                }
                if (ModList.get().isLoaded(CAVERNS_AND_CHASMS_ID) && tab.location().equals(GS_TAB)) {
                    putAfter(event, GBlocks.SOUL_LIGHT_STAND.get(), IMBlocks.CUPRIC_CHANDELIER);
                    putAfter(event, IMBlocks.CUPRIC_CHANDELIER.get(), IMBlocks.CUPRIC_LIGHT_STAND);
                }
            }
        }
        if (IMConfig.COMMON.removeDisabledContentFromTabs.get()) {
            if (ModList.get().isLoaded(GALOSPHERE_ID) && ModList.get().isLoaded(SPELUNKERY_ID)) {
                event.remove(new ItemStack(ModBlocks.ROCK_SALT.get()), PARENT_AND_SEARCH_TABS);
                event.remove(new ItemStack(ModBlocks.ROCK_SALT_BLOCK.get()), PARENT_AND_SEARCH_TABS);
                event.remove(new ItemStack(ModBlocks.ROCK_SALT_STAIRS.get()), PARENT_AND_SEARCH_TABS);
                event.remove(new ItemStack(ModBlocks.ROCK_SALT_SLAB.get()), PARENT_AND_SEARCH_TABS);
                event.remove(new ItemStack(ModBlocks.ROCK_SALT_WALL.get()), PARENT_AND_SEARCH_TABS);
                event.remove(new ItemStack(ModBlocks.POLISHED_ROCK_SALT.get()), PARENT_AND_SEARCH_TABS);
                event.remove(new ItemStack(ModBlocks.POLISHED_ROCK_SALT_STAIRS.get()), PARENT_AND_SEARCH_TABS);
                event.remove(new ItemStack(ModBlocks.POLISHED_ROCK_SALT_SLAB.get()), PARENT_AND_SEARCH_TABS);
                event.remove(new ItemStack(ModBlocks.POLISHED_ROCK_SALT_WALL.get()), PARENT_AND_SEARCH_TABS);
                event.remove(new ItemStack(ModBlocks.ROCK_SALT_BRICKS.get()), PARENT_AND_SEARCH_TABS);
                event.remove(new ItemStack(ModBlocks.ROCK_SALT_BRICK_STAIRS.get()), PARENT_AND_SEARCH_TABS);
                event.remove(new ItemStack(ModBlocks.ROCK_SALT_BRICK_SLAB.get()), PARENT_AND_SEARCH_TABS);
                event.remove(new ItemStack(ModBlocks.ROCK_SALT_BRICK_WALL.get()), PARENT_AND_SEARCH_TABS);
            }
            if (ModList.get().isLoaded(VANILLA_BACKPORT_ID) && !IMConfig.COMMON.VBCopperEquipment.get()) {
                event.remove(new ItemStack(ModItems.COPPER_SWORD.get()), PARENT_AND_SEARCH_TABS);
                event.remove(new ItemStack(ModItems.COPPER_AXE.get()), PARENT_AND_SEARCH_TABS);
                event.remove(new ItemStack(ModItems.COPPER_PICKAXE.get()), PARENT_AND_SEARCH_TABS);
                event.remove(new ItemStack(ModItems.COPPER_SHOVEL.get()), PARENT_AND_SEARCH_TABS);
                event.remove(new ItemStack(ModItems.COPPER_HOE.get()), PARENT_AND_SEARCH_TABS);
                event.remove(new ItemStack(ModItems.COPPER_SPEAR.get()), PARENT_AND_SEARCH_TABS);
                event.remove(new ItemStack(ModItems.COPPER_HELMET.get()), PARENT_AND_SEARCH_TABS);
                event.remove(new ItemStack(ModItems.COPPER_CHESTPLATE.get()), PARENT_AND_SEARCH_TABS);
                event.remove(new ItemStack(ModItems.COPPER_LEGGINGS.get()), PARENT_AND_SEARCH_TABS);
                event.remove(new ItemStack(ModItems.COPPER_BOOTS.get()), PARENT_AND_SEARCH_TABS);
                event.remove(new ItemStack(ModItems.COPPER_HORSE_ARMOR.get()), PARENT_AND_SEARCH_TABS);
                event.remove(new ItemStack(ModItems.COPPER_NAUTILUS_ARMOR.get()), PARENT_AND_SEARCH_TABS);
            }
            if (ModList.get().isLoaded(CAVERNS_AND_CHASMS_ID) && !IMConfig.COMMON.CCCopperEquipment.get()) {
                event.remove(new ItemStack(CCItems.COPPER_SWORD.get()), PARENT_AND_SEARCH_TABS);
                event.remove(new ItemStack(CCItems.COPPER_AXE.get()), PARENT_AND_SEARCH_TABS);
                event.remove(new ItemStack(CCItems.COPPER_PICKAXE.get()), PARENT_AND_SEARCH_TABS);
                event.remove(new ItemStack(CCItems.COPPER_SHOVEL.get()), PARENT_AND_SEARCH_TABS);
                event.remove(new ItemStack(CCItems.COPPER_HOE.get()), PARENT_AND_SEARCH_TABS);
                event.remove(new ItemStack(CCItems.COPPER_SPEAR.get()), PARENT_AND_SEARCH_TABS);
                event.remove(new ItemStack(CCItems.COPPER_HELMET.get()), PARENT_AND_SEARCH_TABS);
                event.remove(new ItemStack(CCItems.COPPER_CHESTPLATE.get()), PARENT_AND_SEARCH_TABS);
                event.remove(new ItemStack(CCItems.COPPER_LEGGINGS.get()), PARENT_AND_SEARCH_TABS);
                event.remove(new ItemStack(CCItems.COPPER_BOOTS.get()), PARENT_AND_SEARCH_TABS);
                event.remove(new ItemStack(CCItems.COPPER_HORSE_ARMOR.get()), PARENT_AND_SEARCH_TABS);
                event.remove(new ItemStack(CCItems.COPPER_NAUTILUS_ARMOR.get()), PARENT_AND_SEARCH_TABS);
            }
            if (ModList.get().isLoaded(OREGANIZED_ID) && !IMConfig.COMMON.OSilverEquipment.get()) {
                event.remove(new ItemStack(ArgentumItems.SILVER_SWORD.get()), PARENT_AND_SEARCH_TABS);
                event.remove(new ItemStack(ArgentumItems.SILVER_AXE.get()), PARENT_AND_SEARCH_TABS);
                event.remove(new ItemStack(ArgentumItems.SILVER_PICKAXE.get()), PARENT_AND_SEARCH_TABS);
                event.remove(new ItemStack(ArgentumItems.SILVER_SHOVEL.get()), PARENT_AND_SEARCH_TABS);
                event.remove(new ItemStack(ArgentumItems.SILVER_HOE.get()), PARENT_AND_SEARCH_TABS);
                event.remove(new ItemStack(ArgentumItems.SILVER_HELMET.get()), PARENT_AND_SEARCH_TABS);
                event.remove(new ItemStack(ArgentumItems.SILVER_LEGGINGS.get()), PARENT_AND_SEARCH_TABS);
                event.remove(new ItemStack(ArgentumItems.SILVER_CHESTPLATE.get()), PARENT_AND_SEARCH_TABS);
                event.remove(new ItemStack(ArgentumItems.SILVER_BOOTS.get()), PARENT_AND_SEARCH_TABS);
            }
            if (ModList.get().isLoaded(CAVERNS_AND_CHASMS_ID) && !IMConfig.COMMON.CCSilverEquipment.get()) {
                event.remove(new ItemStack(CCItems.SILVER_SWORD.get()), PARENT_AND_SEARCH_TABS);
                event.remove(new ItemStack(CCItems.SILVER_AXE.get()), PARENT_AND_SEARCH_TABS);
                event.remove(new ItemStack(CCItems.SILVER_PICKAXE.get()), PARENT_AND_SEARCH_TABS);
                event.remove(new ItemStack(CCItems.SILVER_SHOVEL.get()), PARENT_AND_SEARCH_TABS);
                event.remove(new ItemStack(CCItems.SILVER_HOE.get()), PARENT_AND_SEARCH_TABS);
                event.remove(new ItemStack(CCItems.SILVER_HELMET.get()), PARENT_AND_SEARCH_TABS);
                event.remove(new ItemStack(CCItems.SILVER_CHESTPLATE.get()), PARENT_AND_SEARCH_TABS);
                event.remove(new ItemStack(CCItems.SILVER_LEGGINGS.get()), PARENT_AND_SEARCH_TABS);
                event.remove(new ItemStack(CCItems.SILVER_BOOTS.get()), PARENT_AND_SEARCH_TABS);
            }
            if (ModList.get().isLoaded(CAVERNS_AND_CHASMS_ID) && IMConfig.COMMON.defaultSilver.get()) {
                event.remove(new ItemStack(ArgentumItems.RAW_SILVER.get()), PARENT_AND_SEARCH_TABS);
                event.remove(new ItemStack(ArgentumItems.SILVER_INGOT.get()), PARENT_AND_SEARCH_TABS);
                event.remove(new ItemStack(ArgentumItems.SILVER_NUGGET.get()), PARENT_AND_SEARCH_TABS);
                event.remove(new ItemStack(ArgentumBlocks.SILVER_ORE.get()), PARENT_AND_SEARCH_TABS);
                event.remove(new ItemStack(ArgentumBlocks.DEEPSLATE_SILVER_ORE.get()), PARENT_AND_SEARCH_TABS);
                event.remove(new ItemStack(ArgentumBlocks.RAW_SILVER_BLOCK.get()), PARENT_AND_SEARCH_TABS);
                if (ModList.get().isLoaded(SPELUNKERY_ID)) {
                    event.remove(new ItemStack(com.ordana.spelunkery.reg.ModItems.RAW_SILVER_NUGGET.get()), PARENT_AND_SEARCH_TABS);
                    event.remove(new ItemStack(ModBlocks.ANDESITE_SILVER_ORE.get()), PARENT_AND_SEARCH_TABS);
                    event.remove(new ItemStack(ModBlocks.DIORITE_SILVER_ORE.get()), PARENT_AND_SEARCH_TABS);
                    event.remove(new ItemStack(ModBlocks.GRANITE_SILVER_ORE.get()), PARENT_AND_SEARCH_TABS);
                    event.remove(new ItemStack(ModBlocks.TUFF_SILVER_ORE.get()), PARENT_AND_SEARCH_TABS);
                }
            }
            if (ModList.get().isLoaded(GALOSPHERE_ID) && ModList.get().isLoaded(CAVERNS_AND_CHASMS_ID)) {
                event.remove(new ItemStack(CCBlocks.CUT_AMETHYST.get()), PARENT_AND_SEARCH_TABS);
                event.remove(new ItemStack(CCBlocks.CUT_AMETHYST_BRICKS.get()), PARENT_AND_SEARCH_TABS);
                event.remove(new ItemStack(CCBlocks.CUT_AMETHYST_BRICK_STAIRS.get()), PARENT_AND_SEARCH_TABS);
                event.remove(new ItemStack(CCBlocks.CUT_AMETHYST_BRICK_SLAB.get()), PARENT_AND_SEARCH_TABS);
                event.remove(new ItemStack(CCBlocks.CUT_AMETHYST_BRICK_WALL.get()), PARENT_AND_SEARCH_TABS);
                event.remove(new ItemStack(CCBlocks.AMETHYST_LAMP.get()), PARENT_AND_SEARCH_TABS);
            }
        }
    }

    @SafeVarargs
    private static void putAfter(BuildCreativeModeTabContentsEvent event, ItemLike after, Supplier<? extends ItemLike>... supplier) {
        for (int i = supplier.length - 1; i >= 0; i--) {
            ItemLike key = supplier[i].get();
            event.insertAfter(new ItemStack(after), new ItemStack(key), PARENT_AND_SEARCH_TABS);
        }
    }

    @SafeVarargs
    private static void putBefore(BuildCreativeModeTabContentsEvent event, ItemLike before, Supplier<? extends ItemLike>... supplier) {
        for (Supplier<? extends ItemLike> supplier1 : supplier) {
            ItemLike key = supplier1.get();
            event.insertBefore(new ItemStack(before), new ItemStack(key), PARENT_AND_SEARCH_TABS);
        }
    }

}
