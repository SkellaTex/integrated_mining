package net.skellatex.integrated_mining.registry;

import com.blackgear.vanillabackport.common.level.items.NautilusArmorItem;
import com.blackgear.vanillabackport.common.level.items.spear.SpearItem;
import com.teamabnormals.caverns_and_chasms.core.other.CCTiers;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.WeatheringCopper;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.skellatex.integrated_mining.IntegratedMining;
import net.skellatex.integrated_mining.content.item.WeatheringSpearItem;

import java.util.function.Supplier;

public class CCVBIntegration {

    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(IntegratedMining.MOD_ID);

    public static final DeferredItem<Item> SILVER_SPEAR = ITEMS.register("silver_spear",
            properties -> new SpearItem(
                    CCTiers.CCItemTiers.SILVER,
                    0.95F,
                    0.7F,
                    0.7F,
                    3.5F,
                    10.0F,
                    8.5F,
                    5.1F,
                    13.75F,
                    4.6F,
                    new Item.Properties()));

    public static final DeferredItem<Item> NECROMIUM_SPEAR = ITEMS.register("necromium_spear",
            properties -> new SpearItem(
                    CCTiers.CCItemTiers.NECROMIUM,
                    1.05F,
                    1.075F,
                    0.5F,
                    3.0F,
                    7.5F,
                    6.5F,
                    5.1F,
                    10.0F,
                    4.6F,
                    new Item.Properties().fireResistant()));

    public static final DeferredItem<Item> COPPER_SPEAR = ITEMS.register("copper_spear",
            properties -> new WeatheringSpearItem(
                    WeatheringCopper.WeatherState.UNAFFECTED,
                    CCTiers.CCItemTiers.COPPER,
                    0.85F,
                    0.82F,
                    0.65F,
                    4.0F,
                    9.0F,
                    8.25F,
                    5.1F,
                    12.5F,
                    4.6F,
                    new Item.Properties()));

    public static final DeferredItem<Item> EXPOSED_COPPER_SPEAR = ITEMS.register("exposed_copper_spear",
            properties -> new WeatheringSpearItem(
                    WeatheringCopper.WeatherState.EXPOSED,
                    CCTiers.CCItemTiers.COPPER,
                    0.85F,
                    0.82F,
                    0.65F,
                    4.0F,
                    9.0F,
                    8.25F,
                    5.1F,
                    12.5F,
                    4.6F,
                    new Item.Properties()));

    public static final DeferredItem<Item> WEATHERED_COPPER_SPEAR = ITEMS.register("weathered_copper_spear",
            properties -> new WeatheringSpearItem(
                    WeatheringCopper.WeatherState.WEATHERED,
                    CCTiers.CCItemTiers.COPPER,
                    0.85F,
                    0.82F,
                    0.65F,
                    4.0F,
                    9.0F,
                    8.25F,
                    5.1F,
                    12.5F,
                    4.6F,
                    new Item.Properties()));

    public static final DeferredItem<Item> OXIDIZED_COPPER_SPEAR = ITEMS.register("oxidized_copper_spear",
            properties -> new WeatheringSpearItem(
                    WeatheringCopper.WeatherState.OXIDIZED,
                    CCTiers.CCItemTiers.COPPER,
                    0.85F,
                    0.82F,
                    0.65F,
                    4.0F,
                    9.0F,
                    8.25F,
                    5.1F,
                    12.5F,
                    4.6F,
                    new Item.Properties()));

    public static final DeferredItem<Item> WAXED_COPPER_SPEAR = ITEMS.register("waxed_copper_spear",
            properties -> new SpearItem(
                    CCTiers.CCItemTiers.COPPER,
                    0.85F,
                    0.82F,
                    0.65F,
                    4.0F,
                    9.0F,
                    8.25F,
                    5.1F,
                    12.5F,
                    4.6F,
                    new Item.Properties()));

    public static final DeferredItem<Item> WAXED_EXPOSED_COPPER_SPEAR = ITEMS.register("waxed_exposed_copper_spear",
            properties -> new SpearItem(
                    CCTiers.CCItemTiers.COPPER,
                    0.85F,
                    0.82F,
                    0.65F,
                    4.0F,
                    9.0F,
                    8.25F,
                    5.1F,
                    12.5F,
                    4.6F,
                    new Item.Properties()));

    public static final DeferredItem<Item> WAXED_WEATHERED_COPPER_SPEAR = ITEMS.register("waxed_weathered_copper_spear",
            properties -> new SpearItem(
                    CCTiers.CCItemTiers.COPPER,
                    0.85F,
                    0.82F,
                    0.65F,
                    4.0F,
                    9.0F,
                    8.25F,
                    5.1F,
                    12.5F,
                    4.6F,
                    new Item.Properties()));

    public static final DeferredItem<Item> WAXED_OXIDIZED_COPPER_SPEAR = ITEMS.register("waxed_oxidized_copper_spear",
            properties -> new SpearItem(
                    CCTiers.CCItemTiers.COPPER,
                    0.85F,
                    0.82F,
                    0.65F,
                    4.0F,
                    9.0F,
                    8.25F,
                    5.1F,
                    12.5F,
                    4.6F,
                    new Item.Properties()));

    public static final Supplier<Item> SILVER_NAUTILUS_ARMOR = ITEMS.register("silver_nautilus_armor",
            properties -> new NautilusArmorItem(CCTiers.CCArmorMaterials.SILVER, new Item.Properties().stacksTo(1)));

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
