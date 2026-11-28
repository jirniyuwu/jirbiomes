package net.jirniy.jirbiomes.datagen.tag;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.fabricmc.fabric.api.tag.convention.v2.ConventionalItemTags;
import net.jirniy.jirbiomes.block.ModBlocks;
import net.jirniy.jirbiomes.item.ModItems;
import net.jirniy.jirbiomes.misc.ModTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.level.block.Blocks;

import java.util.concurrent.CompletableFuture;

public class ModItemTagsProvider extends FabricTagsProvider.ItemTagsProvider {
    public ModItemTagsProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registryLookupFuture) {
        super(output, registryLookupFuture);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        tag(ItemTags.DIRT)
                .add(ModItems.getKeys(ModBlocks.DRIED_DIRT, ModBlocks.COARSE_DRIED_DIRT, ModBlocks.ROOTED_DRIED_DIRT))
                .add(ModItems.getKeys(ModBlocks.WETLAND, ModBlocks.COARSE_WETLAND, ModBlocks.ROOTED_WETLAND));

        tag(ModTags.Items.ROOTED_BLOCKS)
                .add(ModItems.getKey(ModBlocks.ROOTED_MUD))
                .add(ModItems.getKey(ModBlocks.ROOTED_WETLAND))
                .add(ModItems.getKey(Blocks.ROOTED_DIRT))
                .add(ModItems.getKey(ModBlocks.ROOTED_DRIED_DIRT))
                .add(ModItems.getKey(ModBlocks.ROOTED_SAND))
                .add(ModItems.getKey(ModBlocks.ROOTED_RED_SAND));
        tag(ModTags.Items.FROZEN_GRASS_CRAFTABLE)
                .add(ModItems.getKey(Blocks.SHORT_DRY_GRASS))
                .add(ModItems.getKey(Blocks.TALL_DRY_GRASS))
                .add(ModItems.getKey(Blocks.FERN))
                .add(ModItems.getKey(Blocks.LARGE_FERN))
                .add(ModItems.getKey(Blocks.SHORT_GRASS))
                .add(ModItems.getKey(Blocks.TALL_GRASS));

        tag(ModTags.Items.GINKGO_LOGS)
                .add(ModItems.getKeys(ModBlocks.GINKGO_LOG, ModBlocks.STRIPPED_GINKGO_LOG))
                .add(ModItems.getKeys(ModBlocks.GINKGO_WOOD, ModBlocks.STRIPPED_GINKGO_WOOD));
        tag(ModTags.Items.PALM_LOGS)
                .add(ModItems.getKeys(ModBlocks.PALM_LOG, ModBlocks.STRIPPED_PALM_LOG))
                .add(ModItems.getKeys(ModBlocks.PALM_WOOD, ModBlocks.STRIPPED_PALM_WOOD));
        tag(ModTags.Items.TENEBRIS_LOGS)
                .add(ModItems.getKeys(ModBlocks.TENEBRIS_LOG, ModBlocks.STRIPPED_TENEBRIS_LOG))
                .add(ModItems.getKeys(ModBlocks.TENEBRIS_WOOD, ModBlocks.STRIPPED_TENEBRIS_WOOD));
        tag(ItemTags.LEAVES)
                .add(ModItems.getKey(ModBlocks.GINKGO_LEAVES))
                .add(ModItems.getKey(ModBlocks.PALM_LEAVES))
                .add(ModItems.getKey(ModBlocks.APPLE_LEAVES));
        tag(ItemTags.LOGS_THAT_BURN)
                .addOptionalTag(ModTags.Items.GINKGO_LOGS)
                .addOptionalTag(ModTags.Items.PALM_LOGS);
        tag(ItemTags.LOGS)
                .addOptionalTag(ModTags.Items.TENEBRIS_LOGS)
                .addOptionalTag(ModTags.Items.GINKGO_LOGS)
                .addOptionalTag(ModTags.Items.PALM_LOGS);
        tag(ItemTags.NON_FLAMMABLE_WOOD)
                .addOptionalTag(ModTags.Items.TENEBRIS_LOGS);

        tag(ItemTags.PLANKS)
                .add(ModItems.getKey(ModBlocks.TENEBRIS_PLANKS))
                .add(ModItems.getKey(ModBlocks.GINKGO_PLANKS))
                .add(ModItems.getKey(ModBlocks.TAXITE_PLANKS))
                .add(ModItems.getKey(ModBlocks.PALM_PLANKS));
        tag(ItemTags.SAPLINGS)
                .add(ModItems.getKey(ModBlocks.GINKGO_SAPLING))
                .add(ModItems.getKey(ModBlocks.PALM_SAPLING))
                .add(ModItems.getKey(ModBlocks.APPLE_OAK_SAPLING))
                .add(ModItems.getKey(ModBlocks.TENEBRIS_SAPLING));
        tag(ItemTags.WOODEN_STAIRS)
                .add(ModItems.getKey(ModBlocks.TENEBRIS_STAIRS))
                .add(ModItems.getKey(ModBlocks.GINKGO_STAIRS))
                .add(ModItems.getKey(ModBlocks.TAXITE_STAIRS))
                .add(ModItems.getKey(ModBlocks.PALM_STAIRS));
        tag(ItemTags.WOODEN_SLABS)
                .add(ModItems.getKey(ModBlocks.TENEBRIS_SLAB))
                .add(ModItems.getKey(ModBlocks.GINKGO_SLAB))
                .add(ModItems.getKey(ModBlocks.TAXITE_SLAB))
                .add(ModItems.getKey(ModBlocks.PALM_SLAB));
        tag(ItemTags.WOODEN_DOORS)
                .add(ModItems.getKey(ModBlocks.TENEBRIS_DOOR))
                .add(ModItems.getKey(ModBlocks.GINKGO_DOOR))
                .add(ModItems.getKey(ModBlocks.TAXITE_DOOR))
                .add(ModItems.getKey(ModBlocks.PALM_DOOR));
        tag(ItemTags.WOODEN_TRAPDOORS)
                .add(ModItems.getKey(ModBlocks.TENEBRIS_TRAPDOOR))
                .add(ModItems.getKey(ModBlocks.GINKGO_TRAPDOOR))
                .add(ModItems.getKey(ModBlocks.TAXITE_TRAPDOOR))
                .add(ModItems.getKey(ModBlocks.PALM_TRAPDOOR));
        tag(ItemTags.WOODEN_BUTTONS)
                .add(ModItems.getKey(ModBlocks.TENEBRIS_BUTTON))
                .add(ModItems.getKey(ModBlocks.GINKGO_BUTTON))
                .add(ModItems.getKey(ModBlocks.TAXITE_BUTTON))
                .add(ModItems.getKey(ModBlocks.PALM_BUTTON));
        tag(ItemTags.WOODEN_PRESSURE_PLATES)
                .add(ModItems.getKey(ModBlocks.TENEBRIS_PRESSURE_PLATE))
                .add(ModItems.getKey(ModBlocks.GINKGO_PRESSURE_PLATE))
                .add(ModItems.getKey(ModBlocks.TAXITE_PRESSURE_PLATE))
                .add(ModItems.getKey(ModBlocks.PALM_PRESSURE_PLATE));
        tag(ItemTags.WOODEN_FENCES)
                .add(ModItems.getKey(ModBlocks.TENEBRIS_FENCE))
                .add(ModItems.getKey(ModBlocks.GINKGO_FENCE))
                .add(ModItems.getKey(ModBlocks.TAXITE_FENCE))
                .add(ModItems.getKey(ModBlocks.PALM_FENCE));
        tag(ItemTags.FENCE_GATES)
                .add(ModItems.getKey(ModBlocks.TENEBRIS_FENCE_GATE))
                .add(ModItems.getKey(ModBlocks.GINKGO_FENCE_GATE))
                .add(ModItems.getKey(ModBlocks.TAXITE_FENCE_GATE))
                .add(ModItems.getKey(ModBlocks.PALM_FENCE_GATE));
        tag(ItemTags.WOODEN_SHELVES)
                .add(ModItems.getKey(ModBlocks.TENEBRIS_SHELF))
                .add(ModItems.getKey(ModBlocks.GINKGO_SHELF))
                .add(ModItems.getKey(ModBlocks.TAXITE_SHELF))
                .add(ModItems.getKey(ModBlocks.PALM_SHELF));
        tag(ItemTags.SIGNS)
                .add(ModItems.getKey(ModItems.TENEBRIS_SIGN))
                .add(ModItems.getKey(ModItems.GINKGO_SIGN))
                .add(ModItems.getKey(ModItems.TAXITE_SIGN))
                .add(ModItems.getKey(ModItems.PALM_SIGN));
        tag(ItemTags.HANGING_SIGNS)
                .add(ModItems.getKey(ModItems.HANGING_TENEBRIS_SIGN))
                .add(ModItems.getKey(ModItems.HANGING_GINKGO_SIGN))
                .add(ModItems.getKey(ModItems.HANGING_TAXITE_SIGN))
                .add(ModItems.getKey(ModItems.HANGING_PALM_SIGN));
        tag(ItemTags.BOATS)
                .add(ModItems.getKey(ModItems.GINKGO_BOAT))
                .add(ModItems.getKey(ModItems.TAXITE_BOAT))
                .add(ModItems.getKey(ModItems.PALM_BOAT));
        tag(ItemTags.CHEST_BOATS)
                .add(ModItems.getKey(ModItems.GINKGO_CHEST_BOAT))
                .add(ModItems.getKey(ModItems.TAXITE_CHEST_BOAT))
                .add(ModItems.getKey(ModItems.PALM_CHEST_BOAT));
        tag(ModTags.Items.WOODEN_PLATFORMS)
                .add(ModItems.getKeys(ModBlocks.OAK_PLATFORM, ModBlocks.DARK_OAK_PLATFORM, ModBlocks.PALE_OAK_PLATFORM, ModBlocks.BIRCH_PLATFORM, ModBlocks.SPRUCE_PLATFORM))
                .add(ModItems.getKeys(ModBlocks.ACACIA_PLATFORM, ModBlocks.JUNGLE_PLATFORM, ModBlocks.MANGROVE_PLATFORM, ModBlocks.CHERRY_PLATFORM, ModBlocks.POPLAR_PLATFORM, ModBlocks.BAMBOO_PLATFORM))
                .add(ModItems.getKeys(ModBlocks.GINKGO_PLATFORM, ModBlocks.PALM_PLATFORM, ModBlocks.TAXITE_PLATFORM));

        tag(ItemTags.STONE_CRAFTING_MATERIALS)
                .add(ModItems.getKey(ModBlocks.BRIMSTONE));
        tag(ItemTags.STONE_TOOL_MATERIALS)
                .add(ModItems.getKey(ModBlocks.BRIMSTONE));

        tag(ItemTags.GOLD_ORES)
                .add(ModItems.getKey(ModBlocks.BRIMSTONE_GOLD_ORE));

        tag(ItemTags.WALLS)
                .add(ModItems.getKeys(ModBlocks.BRIMSTONE_BRICKS_WALL, ModBlocks.POLISHED_BRIMSTONE_WALL, ModBlocks.MOSSY_BRIMSTONE_BRICKS_WALL, ModBlocks.CRACKED_BRIMSTONE_BRICKS_WALL))
                .add(ModItems.getKeys(ModBlocks.FROST_BRICKS_WALL, ModBlocks.POLISHED_FROST_WALL))
                .add(ModItems.getKeys(ModBlocks.PACKED_SNOW_BRICKS_WALL, ModBlocks.POLISHED_SNOW_WALL));

        tag(ItemTags.VILLAGER_PLANTABLE_SEEDS)
                .add(ModItems.getKey(ModItems.COTTON_SEEDS))
                .add(ModItems.getKey(ModItems.APPLE_SEEDS));

        tag(ConventionalItemTags.BUCKETS)
                .add(ModItems.getKey(ModItems.ALGAE_BUCKET))
                .add(ModItems.getKey(ModItems.TARR_BUCKET));

        tag(ItemTags.SULFUR_CUBE_ARCHETYPE_BOUNCY);
        tag(ItemTags.SULFUR_CUBE_ARCHETYPE_EXPLOSIVE);
        tag(ItemTags.SULFUR_CUBE_ARCHETYPE_FAST_FLAT)
                .add(ModItems.getKey(ModBlocks.PROTOTAXITE_LOG))
                .add(ModItems.getKey(ModBlocks.STRAW_BLOCK))
                .add(ModItems.getKey(ModBlocks.PACKED_STRAW))
                .add(ModItems.getKey(ModBlocks.PACKED_LEAVES));
        tag(ItemTags.SULFUR_CUBE_ARCHETYPE_FAST_SLIDING)
                .add(ModItems.getKey(ModBlocks.PERMAFROST_BLOCK))
                .add(ModItems.getKeys(ModBlocks.PACKED_SNOW_BRICKS, ModBlocks.PACKED_SNOW, ModBlocks.POLISHED_SNOW));
        tag(ItemTags.SULFUR_CUBE_ARCHETYPE_HIGH_RESISTANCE);
        tag(ItemTags.SULFUR_CUBE_ARCHETYPE_HOT)
                .add(ModItems.getKey(ModBlocks.IGNITED_BRIMSTONE))
                .add(ModItems.getKey(ModBlocks.POTENT_MAGMA_BLOCK))
                .add(ModItems.getKey(ModBlocks.CHISELED_BRIMSTONE_BRICKS));
        tag(ItemTags.SULFUR_CUBE_ARCHETYPE_LIGHT);
        tag(ItemTags.SULFUR_CUBE_ARCHETYPE_REGULAR)
                .add(ModItems.getKey(ModBlocks.ROOTED_MUD))
                .add(ModItems.getKeys(ModBlocks.WETLAND, ModBlocks.COARSE_WETLAND, ModBlocks.ROOTED_WETLAND, ModBlocks.WET_GRASS_BLOCK))
                .add(ModItems.getKeys(ModBlocks.DRIED_DIRT, ModBlocks.COARSE_DRIED_DIRT, ModBlocks.ROOTED_DRIED_DIRT, ModBlocks.DRIED_GRASS_BLOCK));
        tag(ItemTags.SULFUR_CUBE_ARCHETYPE_SLOW_BOUNCY)
                .add(ModItems.getKey(ModBlocks.QUARTZITE))
                .add(ModItems.getKeys(ModBlocks.NETHERSTONE, ModBlocks.NETHERSTONE_BRICKS, ModBlocks.POLISHED_NETHERSTONE))
                .add(ModItems.getKeys(ModBlocks.SALT_BLOCK, ModBlocks.SALT_BRICKS, ModBlocks.POLISHED_SALT))
                .add(ModItems.getKeys(ModBlocks.SOLID_TARR, ModBlocks.TARR_BRICKS, ModBlocks.POLISHED_TARR))
                .add(ModItems.getKeys(ModBlocks.SEASHELL_BLOCK, ModBlocks.SEASHELL_BRICKS))
                .add(ModItems.getKeys(ModBlocks.BRIMGRASS_BLOCK, ModBlocks.BRIMSTONE, ModBlocks.BRIMSTONE_GOLD_ORE))
                .add(ModItems.getKeys(ModBlocks.BRIMSTONE_BRICKS, ModBlocks.POLISHED_BRIMSTONE, ModBlocks.CRACKED_BRIMSTONE_BRICKS, ModBlocks.MOSSY_BRIMSTONE_BRICKS));
        tag(ItemTags.SULFUR_CUBE_ARCHETYPE_SLOW_FLAT);
        tag(ItemTags.SULFUR_CUBE_ARCHETYPE_SLOW_SLIDING)
                .add(ModItems.getKeys(ModBlocks.FROSTED_STONE, ModBlocks.FROST_BRICKS, ModBlocks.POLISHED_FROST));
        tag(ItemTags.SULFUR_CUBE_ARCHETYPE_STICKY);
    }
}
