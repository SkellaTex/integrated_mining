package net.skellatex.integrated_mining.registry;

import java.util.function.Supplier;

import com.blackgear.vanillabackport.common.registries.items.ModItems;
import com.simibubi.create.AllCreativeModeTabs;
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

import static net.skellatex.integrated_mining.compat.ModCompat.*;

@EventBusSubscriber(modid = IntegratedMining.MOD_ID, bus = EventBusSubscriber.Bus.MOD)
public class IMTabs {

    private static final ResourceLocation GS_TAB = ResourceLocation.fromNamespaceAndPath(GALOSPHERE_ID, GALOSPHERE_ID);

    @SubscribeEvent
    public static void buildCreativeModeTabContents(BuildCreativeModeTabContentsEvent event) {
        ResourceKey<CreativeModeTab> tab = event.getTabKey();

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
        if (tab == CreativeModeTabs.COMBAT) {
            if (ModList.get().isLoaded(CAVERNS_AND_CHASMS_ID) && ModList.get().isLoaded(VANILLA_BACKPORT_ID)) {
                putAfter(event, ModItems.STONE_SPEAR.get(), CCVBIntegration.COPPER_SPEAR);
                putAfter(event, ModItems.GOLDEN_SPEAR.get(), CCVBIntegration.SILVER_SPEAR);
                putAfter(event, ModItems.NETHERITE_SPEAR.get(), CCVBIntegration.NECROMIUM_SPEAR);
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
    }


    @SafeVarargs
    private static void putAfter(BuildCreativeModeTabContentsEvent event, ItemLike after, Supplier<? extends ItemLike>... supplier) {
        for (int i = supplier.length - 1; i >= 0; i--) {
            ItemLike key = supplier[i].get();
            event.insertAfter(new ItemStack(after), new ItemStack(key), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
        }
    }

    @SafeVarargs
    private static void putBefore(BuildCreativeModeTabContentsEvent event, ItemLike before, Supplier<? extends ItemLike>... supplier) {
        for (Supplier<? extends ItemLike> supplier1 : supplier) {
            ItemLike key = supplier1.get();
            event.insertBefore(new ItemStack(before), new ItemStack(key), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
        }
    }

}
