package net.skellatex.integrated_mining.registry;

import com.teamabnormals.caverns_and_chasms.common.block.IngotBlock;
import com.teamabnormals.caverns_and_chasms.core.registry.CCBlocks;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.skellatex.integrated_mining.IntegratedMining;

import java.util.function.Supplier;

import static com.teamabnormals.caverns_and_chasms.core.registry.CCBlocks.SILVER_BLOCK;

public class CCOIntegration {

    public static final DeferredRegister.Blocks BLOCKS =
            DeferredRegister.createBlocks(IntegratedMining.MOD_ID);
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(IntegratedMining.MOD_ID);

    public static final Supplier<Block> BLEMISHED_SILVER_BLOCK = registerBlock("blemished_silver_block",
            () -> new Block(Block.Properties.ofFullCopy(SILVER_BLOCK.get()).requiresCorrectToolForDrops()));
    public static final Supplier<Block> TARNISHED_SILVER_BLOCK = registerBlock("tarnished_silver_block",
            () -> new Block(Block.Properties.ofFullCopy(SILVER_BLOCK.get()).requiresCorrectToolForDrops()));
    public static final Supplier<Block> BLEMISHED_SILVER_BARS = registerBlock("blemished_silver_bars",
            () -> new IronBarsBlock(Block.Properties.ofFullCopy(CCBlocks.SILVER_BARS.get()).requiresCorrectToolForDrops()));
    public static final Supplier<Block> TARNISHED_SILVER_BARS = registerBlock("tarnished_silver_bars",
            () -> new IronBarsBlock(Block.Properties.ofFullCopy(CCBlocks.SILVER_BARS.get()).requiresCorrectToolForDrops()));
    public static final Supplier<Block> BLEMISHED_MEDIUM_WEIGHTED_PRESSURE_PLATE = registerBlock("blemished_medium_weighted_pressure_plate",
            () -> new WeightedPressurePlateBlock(75, CCBlocks.CCProperties.SILVER_BLOCK_SET.get(), CCBlocks.CCProperties.SILVER_PRESSURE_PLATE));
    public static final Supplier<Block> TARNISHED_MEDIUM_WEIGHTED_PRESSURE_PLATE = registerBlock("tarnished_medium_weighted_pressure_plate",
            () -> new WeightedPressurePlateBlock(75, CCBlocks.CCProperties.SILVER_BLOCK_SET.get(), CCBlocks.CCProperties.SILVER_PRESSURE_PLATE));
    public static final Supplier<Block> BLEMISHED_SILVER_CHAIN = registerBlock("blemished_silver_chain",
            () -> new ChainBlock(CCBlocks.CCProperties.SILVER_CHAIN));
    public static final Supplier<Block> TARNISHED_SILVER_CHAIN = registerBlock("tarnished_silver_chain",
            () -> new ChainBlock(CCBlocks.CCProperties.SILVER_CHAIN));
    public static final Supplier<Block> BLEMISHED_SILVER_BRICKS = registerBlock("blemished_silver_bricks",
            () -> new Block(CCBlocks.CCProperties.SILVER_PLATED_BRICKS));
    public static final Supplier<Block> TARNISHED_SILVER_BRICKS = registerBlock("tarnished_silver_bricks",
            () -> new Block(CCBlocks.CCProperties.SILVER_PLATED_BRICKS));
    public static final Supplier<Block> BLEMISHED_SILVER_BRICK_STAIRS = registerBlock("blemished_silver_brick_stairs",
            () -> new StairBlock(BLEMISHED_SILVER_BRICKS.get().defaultBlockState(), CCBlocks.CCProperties.SILVER_PLATED_BRICKS));
    public static final Supplier<Block> TARNISHED_SILVER_BRICK_STAIRS = registerBlock("tarnished_silver_brick_stairs",
            () -> new StairBlock(TARNISHED_SILVER_BRICKS.get().defaultBlockState(), CCBlocks.CCProperties.SILVER_PLATED_BRICKS));
    public static final Supplier<Block> BLEMISHED_SILVER_BRICK_SLAB = registerBlock("blemished_silver_brick_slab",
            () -> new SlabBlock(CCBlocks.CCProperties.SILVER_PLATED_BRICKS));
    public static final Supplier<Block> TARNISHED_SILVER_BRICK_SLAB = registerBlock("tarnished_silver_brick_slab",
            () -> new SlabBlock(CCBlocks.CCProperties.SILVER_PLATED_BRICKS));
    public static final Supplier<Block> BLEMISHED_SILVER_BRICK_WALL = registerBlock("blemished_silver_brick_wall",
            () -> new WallBlock(CCBlocks.CCProperties.SILVER_PLATED_BRICKS));
    public static final Supplier<Block> TARNISHED_SILVER_BRICK_WALL = registerBlock("tarnished_silver_brick_wall",
            () -> new WallBlock(CCBlocks.CCProperties.SILVER_PLATED_BRICKS));
    public static final Supplier<Block> BLEMISHED_CHISELED_SILVER_BRICKS = registerBlock("blemished_chiseled_silver_bricks",
            () -> new Block(CCBlocks.CCProperties.SILVER_PLATED_BRICKS));
    public static final Supplier<Block> TARNISHED_CHISELED_SILVER_BRICKS = registerBlock("tarnished_chiseled_silver_bricks",
            () -> new Block(CCBlocks.CCProperties.SILVER_PLATED_BRICKS));
    public static final Supplier<Block> BLEMISHED_SILVER_INGOT_PLACED = registerBlock("blemished_silver_ingot_placed",
            () -> new IngotBlock(CCOIntegration.BLEMISHED_SILVER_INGOT, BlockBehaviour.Properties.ofFullCopy(SILVER_BLOCK.get())));
    public static final Supplier<Block> TARNISHED_SILVER_INGOT_PLACED = registerBlock("tarnished_silver_ingot_placed",
            () -> new IngotBlock(CCOIntegration.TARNISHED_SILVER_INGOT, BlockBehaviour.Properties.ofFullCopy(SILVER_BLOCK.get())));

    public static final DeferredItem<Item> BLEMISHED_SILVER_INGOT = ITEMS.register("blemished_silver_ingot", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> TARNISHED_SILVER_INGOT = ITEMS.register("tarnished_silver_ingot", () -> new Item(new Item.Properties()));


    private static <T extends Block> DeferredBlock<T> registerBlock(String name, Supplier<T> block) {
        DeferredBlock<T> toReturn = BLOCKS.register(name, block);
        registerBlockItem(name, toReturn);
        return toReturn;
    }

    private static <T extends Block> void registerBlockItem(String name, DeferredBlock<T> block) {
        IMItems.ITEMS.register(name, () -> new BlockItem(block.get(), new Item.Properties()));
    }

    public static void register(IEventBus eventBus) {
        BLOCKS.register(eventBus);
        ITEMS.register(eventBus);
    }


}
