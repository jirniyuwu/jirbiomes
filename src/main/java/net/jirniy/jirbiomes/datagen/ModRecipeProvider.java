package net.jirniy.jirbiomes.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.jirniy.jirbiomes.block.ModBlocks;
import net.jirniy.jirbiomes.item.ModItems;
import net.jirniy.jirbiomes.misc.ModTags;
import net.minecraft.advancements.Advancement;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.*;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Blocks;

import java.util.List;
import java.util.concurrent.CompletableFuture;

public class ModRecipeProvider extends FabricRecipeProvider {
    public static final int BASE_COOKING_TIME = 200;
    public static final int BASE_SMELTING_TIME = BASE_COOKING_TIME/2;
    public static final int BASE_CAMPFIRE_TIME = 600;

    public ModRecipeProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected RecipeProvider createRecipeProvider(HolderLookup.Provider registries, BootstrapContext<Recipe<?>> output, BootstrapContext<Advancement> advancements) {
        return new RecipeProvider(output, advancements) {
            @Override
            public void buildRecipes() {
                final List<ItemLike> DRIED_FIBER_SMELTABLE = List.of(
                        Items.SHORT_GRASS,
                        Items.TALL_GRASS,
                        Items.BUSH,
                        Items.FERN,
                        Items.LARGE_FERN,
                        Items.BAMBOO,
                        Items.SUGAR_CANE,
                        Items.FIREFLY_BUSH,
                        Items.WHEAT,
                        ModBlocks.CATTAIL,
                        ModBlocks.BRIMGRASS
                );
                final List<ItemLike> DRIED_FIBER_QUICK_SMELTABLE = List.of(
                        Items.DRY_SHORT_GRASS,
                        Items.DRY_TALL_GRASS
                );

                oreSmelting(List.of(ModBlocks.FROSTED_STONE), RecipeCategory.BUILDING_BLOCKS, CookingBookCategory.BLOCKS, Blocks.STONE, 0, BASE_COOKING_TIME, "stone_from_frosted");
                oreBlasting(List.of(ModBlocks.FROSTED_STONE), RecipeCategory.BUILDING_BLOCKS, CookingBookCategory.BLOCKS, Blocks.STONE, 0, BASE_SMELTING_TIME, "stone_from_frosted");

                oreSmelting(List.of(ModBlocks.BRIMSTONE_GOLD_ORE), RecipeCategory.MISC, CookingBookCategory.MISC, Items.GOLD_INGOT, 1.0f, BASE_COOKING_TIME, "gold_ingot");
                oreBlasting(List.of(ModBlocks.BRIMSTONE_GOLD_ORE), RecipeCategory.MISC, CookingBookCategory.MISC, Items.GOLD_INGOT, 1.0f, BASE_SMELTING_TIME, "gold_ingot");

                oreSmelting(DRIED_FIBER_SMELTABLE, RecipeCategory.MISC, CookingBookCategory.BLOCKS, ModItems.DRIED_FIBERS, 0.1f, BASE_COOKING_TIME, "dried_fibers");
                oreSmoking(DRIED_FIBER_SMELTABLE, RecipeCategory.MISC, CookingBookCategory.BLOCKS, ModItems.DRIED_FIBERS, 0.1f, BASE_SMELTING_TIME, "dried_fibers");
                campfireCooking(DRIED_FIBER_SMELTABLE, ModItems.DRIED_FIBERS, BASE_CAMPFIRE_TIME, 0.1f);

                oreSmelting(DRIED_FIBER_QUICK_SMELTABLE, RecipeCategory.MISC, CookingBookCategory.BLOCKS, ModItems.DRIED_FIBERS, 0.1f, BASE_COOKING_TIME/4, "dried_fibers");
                oreSmoking(DRIED_FIBER_QUICK_SMELTABLE, RecipeCategory.MISC, CookingBookCategory.BLOCKS, ModItems.DRIED_FIBERS, 0.1f, BASE_SMELTING_TIME/4, "dried_fibers");
                campfireCooking(DRIED_FIBER_QUICK_SMELTABLE, ModItems.DRIED_FIBERS, BASE_CAMPFIRE_TIME/4, 0.1f, "campfire_cooking_quick");

                oreSmelting(List.of(ModBlocks.SEA_URCHIN), RecipeCategory.MISC, CookingBookCategory.MISC, Items.DYE.black(), 0.1f, BASE_COOKING_TIME, "black_dye_from_sea_urchin");

                shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.IRON_GRATE, 4)
                        .pattern(" S ")
                        .pattern("S S")
                        .pattern(" S ")
                        .define('S', Items.IRON_INGOT)
                        .unlockedBy(getHasName(Items.IRON_INGOT), has(Items.IRON_INGOT))
                        .unlockedBy(getHasName(ModBlocks.IRON_GRATE), has(ModBlocks.IRON_GRATE))
                        .save(output, "iron_grate");

                shapeless(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POTENT_MAGMA_BLOCK, 1)
                        .requires(Items.FIRE_CHARGE).requires(Items.MAGMA_BLOCK)
                        .unlockedBy(getHasName(Items.MAGMA_BLOCK), has(Items.MAGMA_BLOCK))
                        .unlockedBy(getHasName(ModBlocks.POTENT_MAGMA_BLOCK), has(ModBlocks.POTENT_MAGMA_BLOCK))
                        .save(output, "potent_magma");

                shapeless(RecipeCategory.MISC, ModItems.APPLE_SEEDS, 1)
                        .requires(Items.APPLE)
                        .unlockedBy(getHasName(Items.APPLE), has(Items.APPLE))
                        .unlockedBy(getHasName(ModItems.APPLE_SEEDS), has(ModItems.APPLE_SEEDS))
                        .group("seeds").save(output, "apple_seeds");
                shapeless(RecipeCategory.MISC, ModItems.CRACKED_COCONUT, 2)
                        .requires(ModItems.COCONUT)
                        .unlockedBy(getHasName(ModItems.COCONUT), has(ModItems.COCONUT))
                        .unlockedBy(getHasName(ModItems.CRACKED_COCONUT), has(ModItems.CRACKED_COCONUT))
                        .save(output, "cracked_coconut");

                shapeless(RecipeCategory.MISC, ModBlocks.SHARP_RIBS, 2)
                        .requires(Items.BONE).requires(Items.BONE)
                        .unlockedBy(getHasName(ModBlocks.SHARP_RIBS), has(ModBlocks.SHARP_RIBS))
                        .save(output, "sharp_ribs");
                shaped(RecipeCategory.DECORATIONS, ModBlocks.SMALL_MUSHROOMS, 6)
                        .pattern("AS")
                        .pattern("SA")
                        .define('A', Items.BROWN_MUSHROOM)
                        .define('S', Items.RED_MUSHROOM)
                        .unlockedBy(getHasName(ModBlocks.SMALL_MUSHROOMS), has(ModBlocks.SMALL_MUSHROOMS))
                        .save(output, "small_mushrooms");

                shapeless(RecipeCategory.MISC, Items.DYE.pink(), 1)
                        .requires(ModItems.LOTUS_FLOWER)
                        .unlockedBy(getHasName(ModItems.LOTUS_FLOWER), has(ModItems.LOTUS_FLOWER))
                        .group("pink_dye").save(output, "pink_dye_lotus");

                shaped(RecipeCategory.BUILDING_BLOCKS, Blocks.WOOL.white(), 1)
                        .pattern("SS")
                        .pattern("SS")
                        .define('S', ModItems.COTTON)
                        .unlockedBy(getHasName(ModItems.COTTON), has(ModItems.COTTON))
                        .save(output, "wool_from_cotton");

                shaped(RecipeCategory.DECORATIONS, ModBlocks.ICY_GLASS, 4)
                        .pattern("IG")
                        .pattern("GI")
                        .define('G', Blocks.GLASS)
                        .define('I', Blocks.ICE)
                        .unlockedBy(getHasName(ModBlocks.ICY_GLASS), has(ModBlocks.ICY_GLASS))
                        .unlockedBy(getHasName(Blocks.GLASS), has(Blocks.GLASS))
                        .save(output, "icy_glass");
                stainedGlassPaneFromStainedGlass(ModBlocks.ICY_GLASS_PANE, ModBlocks.ICY_GLASS);

                shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.PACKED_LEAVES, 1)
                        .pattern("SSS")
                        .pattern("SSS")
                        .pattern("SSS")
                        .define('S', Blocks.LEAF_LITTER)
                        .unlockedBy(getHasName(Blocks.LEAF_LITTER), has(Blocks.LEAF_LITTER))
                        .unlockedBy(getHasName(ModBlocks.PACKED_LEAVES), has(ModBlocks.PACKED_LEAVES))
                        .save(output, "packed_leaves");
                shapeless(RecipeCategory.BUILDING_BLOCKS, Blocks.LEAF_LITTER, 9)
                        .requires(ModBlocks.PACKED_LEAVES)
                        .unlockedBy(getHasName(Blocks.LEAF_LITTER), has(Blocks.LEAF_LITTER))
                        .unlockedBy(getHasName(ModBlocks.PACKED_LEAVES), has(ModBlocks.PACKED_LEAVES))
                        .save(output, "leaf_litter_from_packed_leaves");
                shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.STRAW_BLOCK, 1)
                        .pattern("SS")
                        .pattern("SS")
                        .define('S', ModItems.DRIED_FIBERS)
                        .unlockedBy(getHasName(ModItems.DRIED_FIBERS), has(ModItems.DRIED_FIBERS))
                        .unlockedBy(getHasName(ModBlocks.STRAW_BLOCK), has(ModBlocks.STRAW_BLOCK))
                        .save(output, "straw_block");
                shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.PACKED_STRAW, 4)
                        .pattern("SS")
                        .pattern("SS")
                        .define('S', ModBlocks.STRAW_BLOCK)
                        .unlockedBy(getHasName(ModBlocks.PACKED_STRAW), has(ModBlocks.PACKED_STRAW))
                        .unlockedBy(getHasName(ModBlocks.STRAW_BLOCK), has(ModBlocks.STRAW_BLOCK))
                        .save(output, "packed_straw");
                stairBuilder(ModBlocks.PACKED_STRAW_STAIRS, Ingredient.of(ModBlocks.PACKED_STRAW))
                        .unlockedBy(getHasName(ModBlocks.PACKED_STRAW), has(ModBlocks.PACKED_STRAW))
                        .group("stairs").save(output, "packed_straw_stairs");
                slabBuilder(RecipeCategory.BUILDING_BLOCKS, ModBlocks.PACKED_STRAW_SLAB, Ingredient.of(ModBlocks.PACKED_STRAW))
                        .unlockedBy(getHasName(ModBlocks.PACKED_STRAW), has(ModBlocks.PACKED_STRAW))
                        .group("slabs").save(output, "packed_straw_slab");

                shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.THICK_ICICLE, 4)
                        .pattern("I")
                        .pattern("I")
                        .define('I', Blocks.ICE)
                        .unlockedBy(getHasName(ModBlocks.THICK_ICICLE), has(ModBlocks.THICK_ICICLE))
                        .unlockedBy(getHasName(Blocks.ICE), has(Blocks.ICE))
                        .group("speleothem").save(output, "icicle");
                shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.PERMAFROST_BLOCK, 4)
                        .pattern("BB")
                        .pattern("BB")
                        .define('B', Blocks.BLUE_ICE)
                        .unlockedBy(getHasName(ModBlocks.PERMAFROST_BLOCK), has(ModBlocks.PERMAFROST_BLOCK))
                        .unlockedBy(getHasName(Blocks.BLUE_ICE), has(Blocks.BLUE_ICE))
                        .save(output, "permafrost_block");

                shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.DRIED_DIRT, 4)
                        .pattern("DS")
                        .pattern("SD")
                        .define('S', Blocks.SAND)
                        .define('D', Blocks.DIRT)
                        .unlockedBy(getHasName(ModBlocks.DRIED_DIRT), has(ModBlocks.DRIED_DIRT))
                        .unlockedBy(getHasName(Blocks.DIRT), has(Blocks.DIRT))
                        .unlockedBy(getHasName(Blocks.SAND), has(Blocks.SAND))
                        .group("dirt_convertible").save(output, "dried_dirt");
                shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.WETLAND, 4)
                        .pattern("DS")
                        .pattern("SD")
                        .define('S', Blocks.MUD)
                        .define('D', Blocks.DIRT)
                        .unlockedBy(getHasName(ModBlocks.WETLAND), has(ModBlocks.WETLAND))
                        .unlockedBy(getHasName(Blocks.DIRT), has(Blocks.DIRT))
                        .unlockedBy(getHasName(Blocks.MUD), has(Blocks.MUD))
                        .group("dirt_convertible").save(output, "wetland");

                shapeless(RecipeCategory.BUILDING_BLOCKS, ModBlocks.ROOTED_MUD, 1)
                        .requires(Blocks.MUD).requires(Blocks.HANGING_ROOTS)
                        .unlockedBy(getHasName(ModBlocks.ROOTED_MUD), has(ModBlocks.ROOTED_MUD))
                        .group("rooted_dirt").save(output, "rooted_mud");
                shapeless(RecipeCategory.BUILDING_BLOCKS, ModBlocks.ROOTED_SAND, 1)
                        .requires(Blocks.SAND).requires(Blocks.HANGING_ROOTS)
                        .unlockedBy(getHasName(ModBlocks.ROOTED_SAND), has(ModBlocks.ROOTED_SAND))
                        .group("rooted_dirt").save(output, "rooted_sand");
                shapeless(RecipeCategory.BUILDING_BLOCKS, ModBlocks.ROOTED_RED_SAND, 1)
                        .requires(Blocks.RED_SAND).requires(Blocks.HANGING_ROOTS)
                        .unlockedBy(getHasName(ModBlocks.ROOTED_RED_SAND), has(ModBlocks.ROOTED_RED_SAND))
                        .group("rooted_dirt").save(output, "rooted_red_sand");
                shapeless(RecipeCategory.BUILDING_BLOCKS, ModBlocks.ROOTED_DRIED_DIRT, 1)
                        .requires(ModBlocks.DRIED_DIRT).requires(Blocks.HANGING_ROOTS)
                        .unlockedBy(getHasName(ModBlocks.ROOTED_DRIED_DIRT), has(ModBlocks.ROOTED_DRIED_DIRT))
                        .group("rooted_dirt").save(output, "rooted_dried_dirt");
                shapeless(RecipeCategory.BUILDING_BLOCKS, ModBlocks.ROOTED_WETLAND, 1)
                        .requires(ModBlocks.WETLAND).requires(Blocks.HANGING_ROOTS)
                        .unlockedBy(getHasName(ModBlocks.ROOTED_WETLAND), has(ModBlocks.ROOTED_WETLAND))
                        .group("rooted_dirt").save(output, "rooted_wetland");
                shapeless(RecipeCategory.BUILDING_BLOCKS, Blocks.ROOTED_DIRT, 1)
                        .requires(Blocks.DIRT).requires(Blocks.HANGING_ROOTS)
                        .unlockedBy(getHasName(Blocks.ROOTED_DIRT), has(Blocks.ROOTED_DIRT))
                        .group("rooted_dirt").save(output, "rooted_regular_dirt");

                shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.SAND_SHELLS, 1)
                        .pattern("SA")
                        .pattern("AS")
                        .define('S', Blocks.SAND)
                        .define('A', ModItems.SEASHELL)
                        .unlockedBy(getHasName(ModItems.SEASHELL), has(ModItems.SEASHELL))
                        .unlockedBy(getHasName(ModBlocks.SAND_SHELLS), has(ModBlocks.SAND_SHELLS))
                        .save(output, "sand_shells");
                shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.RED_SAND_SHELLS, 1)
                        .pattern("SA")
                        .pattern("AS")
                        .define('S', Blocks.RED_SAND)
                        .define('A', ModItems.SEASHELL)
                        .unlockedBy(getHasName(ModItems.SEASHELL), has(ModItems.SEASHELL))
                        .unlockedBy(getHasName(ModBlocks.RED_SAND_SHELLS), has(ModBlocks.RED_SAND_SHELLS))
                        .save(output, "red_sand_shells");
                shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.SEASHELL_BLOCK, 1)
                        .pattern("AA")
                        .pattern("AA")
                        .define('A', ModItems.SEASHELL)
                        .unlockedBy(getHasName(ModItems.SEASHELL), has(ModItems.SEASHELL))
                        .unlockedBy(getHasName(ModBlocks.SEASHELL_BLOCK), has(ModBlocks.SEASHELL_BLOCK))
                        .save(output, "seashell_block");
                bricksBuilder(RecipeCategory.BUILDING_BLOCKS, ModBlocks.SEASHELL_BRICKS, Ingredient.of(ModBlocks.SEASHELL_BLOCK))
                        .unlockedBy(getHasName(ModBlocks.SEASHELL_BRICKS), has(ModBlocks.SEASHELL_BRICKS))
                        .unlockedBy(getHasName(ModBlocks.SEASHELL_BLOCK), has(ModBlocks.SEASHELL_BLOCK))
                        .group("bricks").save(output, "seashell_bricks");
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.SEASHELL_BRICKS, ModBlocks.SEASHELL_BLOCK);
                stairBuilder(ModBlocks.SEASHELL_BRICKS_STAIRS, Ingredient.of(ModBlocks.SEASHELL_BRICKS))
                        .unlockedBy(getHasName(ModBlocks.SEASHELL_BRICKS), has(ModBlocks.SEASHELL_BRICKS))
                        .group("stairs").save(output, "seashell_bricks_stairs");
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.SEASHELL_BRICKS_STAIRS, ModBlocks.SEASHELL_BRICKS);
                slabBuilder(RecipeCategory.BUILDING_BLOCKS, ModBlocks.SEASHELL_BRICKS_SLAB, Ingredient.of(ModBlocks.SEASHELL_BRICKS))
                        .unlockedBy(getHasName(ModBlocks.SEASHELL_BRICKS), has(ModBlocks.SEASHELL_BRICKS))
                        .group("slabs").save(output, "seashell_bricks_slab");
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.SEASHELL_BRICKS_SLAB, ModBlocks.SEASHELL_BRICKS, 2);
                wallBuilder(RecipeCategory.BUILDING_BLOCKS, ModBlocks.SEASHELL_BRICKS_WALL, Ingredient.of(ModBlocks.SEASHELL_BRICKS))
                        .unlockedBy(getHasName(ModBlocks.SEASHELL_BRICKS), has(ModBlocks.SEASHELL_BRICKS))
                        .group("walls").save(output, "seashell_bricks_wall");
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.SEASHELL_BRICKS_WALL, ModBlocks.SEASHELL_BRICKS);

                shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.NETHERSTONE, 4)
                        .pattern("SS")
                        .pattern("SS")
                        .define('S', Blocks.NETHERRACK)
                        .unlockedBy(getHasName(Blocks.NETHERRACK), has(Blocks.NETHERRACK))
                        .unlockedBy(getHasName(ModBlocks.NETHERSTONE), has(ModBlocks.NETHERSTONE))
                        .save(output, "netherstone");
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.NETHERSTONE, Blocks.NETHERRACK);
                bricksBuilder(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_NETHERSTONE, Ingredient.of(ModBlocks.NETHERSTONE))
                        .unlockedBy(getHasName(ModBlocks.NETHERSTONE), has(ModBlocks.NETHERSTONE))
                        .unlockedBy(getHasName(ModBlocks.POLISHED_NETHERSTONE), has(ModBlocks.POLISHED_NETHERSTONE))
                        .group("polished").save(output, "polished_netherrack");
                stairBuilder(ModBlocks.NETHERSTONE_STAIRS, Ingredient.of(ModBlocks.NETHERSTONE))
                        .unlockedBy(getHasName(ModBlocks.NETHERSTONE), has(ModBlocks.NETHERSTONE))
                        .group("stairs").save(output, "netherstone_stairs");
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.NETHERSTONE_STAIRS, ModBlocks.NETHERSTONE);
                slabBuilder(RecipeCategory.BUILDING_BLOCKS, ModBlocks.NETHERSTONE_SLAB, Ingredient.of(ModBlocks.NETHERSTONE))
                        .unlockedBy(getHasName(ModBlocks.NETHERSTONE), has(ModBlocks.NETHERSTONE))
                        .group("slabs").save(output, "netherstone_slab");
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.NETHERSTONE_SLAB, ModBlocks.NETHERSTONE, 2);
                wallBuilder(RecipeCategory.BUILDING_BLOCKS, ModBlocks.NETHERSTONE_WALL, Ingredient.of(ModBlocks.NETHERSTONE))
                        .unlockedBy(getHasName(ModBlocks.NETHERSTONE), has(ModBlocks.NETHERSTONE))
                        .group("walls").save(output, "netherstone_wall");
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.NETHERSTONE_WALL, ModBlocks.NETHERSTONE);
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_NETHERSTONE, ModBlocks.NETHERSTONE);
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_NETHERSTONE, Blocks.NETHERRACK);
                stairBuilder(ModBlocks.POLISHED_NETHERSTONE_STAIRS, Ingredient.of(ModBlocks.POLISHED_NETHERSTONE))
                        .unlockedBy(getHasName(ModBlocks.POLISHED_NETHERSTONE), has(ModBlocks.POLISHED_NETHERSTONE))
                        .group("stairs").save(output, "polished_netherrack_stairs");
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_NETHERSTONE_STAIRS, ModBlocks.POLISHED_NETHERSTONE);
                slabBuilder(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_NETHERSTONE_SLAB, Ingredient.of(ModBlocks.POLISHED_NETHERSTONE))
                        .unlockedBy(getHasName(ModBlocks.POLISHED_NETHERSTONE), has(ModBlocks.POLISHED_NETHERSTONE))
                        .group("slabs").save(output, "polished_netherrack_slab");
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_NETHERSTONE_SLAB, ModBlocks.POLISHED_NETHERSTONE, 2);
                wallBuilder(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_NETHERSTONE_WALL, Ingredient.of(ModBlocks.POLISHED_NETHERSTONE))
                        .unlockedBy(getHasName(ModBlocks.POLISHED_NETHERSTONE), has(ModBlocks.POLISHED_NETHERSTONE))
                        .group("walls").save(output, "polished_netherrack_wall");
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_NETHERSTONE_WALL, ModBlocks.POLISHED_NETHERSTONE);
                bricksBuilder(RecipeCategory.BUILDING_BLOCKS, ModBlocks.NETHERSTONE_BRICKS, Ingredient.of(ModBlocks.POLISHED_NETHERSTONE))
                        .unlockedBy(getHasName(ModBlocks.POLISHED_NETHERSTONE), has(ModBlocks.POLISHED_NETHERSTONE))
                        .unlockedBy(getHasName(ModBlocks.NETHERSTONE_BRICKS), has(ModBlocks.NETHERSTONE_BRICKS))
                        .group("bricks").save(output, "netherrack_bricks");
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.NETHERSTONE_BRICKS, ModBlocks.NETHERSTONE);
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.NETHERSTONE_BRICKS, Blocks.NETHERRACK);
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.NETHERSTONE_BRICKS, ModBlocks.POLISHED_NETHERSTONE);
                stairBuilder(ModBlocks.NETHERSTONE_BRICKS_STAIRS, Ingredient.of(ModBlocks.NETHERSTONE_BRICKS))
                        .unlockedBy(getHasName(ModBlocks.NETHERSTONE_BRICKS), has(ModBlocks.NETHERSTONE_BRICKS))
                        .group("stairs").save(output, "netherrack_bricks_stairs");
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.NETHERSTONE_BRICKS_STAIRS, ModBlocks.NETHERSTONE_BRICKS);
                slabBuilder(RecipeCategory.BUILDING_BLOCKS, ModBlocks.NETHERSTONE_BRICKS_SLAB, Ingredient.of(ModBlocks.NETHERSTONE_BRICKS))
                        .unlockedBy(getHasName(ModBlocks.NETHERSTONE_BRICKS), has(ModBlocks.NETHERSTONE_BRICKS))
                        .group("slabs").save(output, "netherrack_bricks_slab");
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.NETHERSTONE_BRICKS_SLAB, ModBlocks.NETHERSTONE_BRICKS, 2);
                wallBuilder(RecipeCategory.BUILDING_BLOCKS, ModBlocks.NETHERSTONE_BRICKS_WALL, Ingredient.of(ModBlocks.NETHERSTONE_BRICKS))
                        .unlockedBy(getHasName(ModBlocks.NETHERSTONE_BRICKS), has(ModBlocks.NETHERSTONE_BRICKS))
                        .group("walls").save(output, "netherrack_bricks_wall");
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.NETHERSTONE_BRICKS_WALL, ModBlocks.NETHERSTONE_BRICKS);

                stairBuilder(ModBlocks.SALT_BLOCK_STAIRS, Ingredient.of(ModBlocks.SALT_BLOCK))
                        .unlockedBy(getHasName(ModBlocks.SALT_BLOCK), has(ModBlocks.SALT_BLOCK))
                        .group("stairs").save(output, "salt_block_stairs");
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.SALT_BLOCK_STAIRS, ModBlocks.SALT_BLOCK);
                slabBuilder(RecipeCategory.BUILDING_BLOCKS, ModBlocks.SALT_BLOCK_SLAB, Ingredient.of(ModBlocks.SALT_BLOCK))
                        .unlockedBy(getHasName(ModBlocks.SALT_BLOCK), has(ModBlocks.SALT_BLOCK))
                        .group("slabs").save(output, "salt_block_slab");
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.SALT_BLOCK_SLAB, ModBlocks.SALT_BLOCK, 2);
                wallBuilder(RecipeCategory.BUILDING_BLOCKS, ModBlocks.SALT_BLOCK_WALL, Ingredient.of(ModBlocks.SALT_BLOCK))
                        .unlockedBy(getHasName(ModBlocks.SALT_BLOCK), has(ModBlocks.SALT_BLOCK))
                        .group("walls").save(output, "salt_block_wall");
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.SALT_BLOCK_WALL, ModBlocks.SALT_BLOCK);
                bricksBuilder(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_SALT, Ingredient.of(ModBlocks.SALT_BLOCK))
                        .unlockedBy(getHasName(ModBlocks.SALT_BLOCK), has(ModBlocks.SALT_BLOCK))
                        .unlockedBy(getHasName(ModBlocks.POLISHED_SALT), has(ModBlocks.POLISHED_SALT))
                        .group("polished").save(output, "polished_salt");
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_SALT, ModBlocks.SALT_BLOCK);
                stairBuilder(ModBlocks.POLISHED_SALT_STAIRS, Ingredient.of(ModBlocks.POLISHED_SALT))
                        .unlockedBy(getHasName(ModBlocks.POLISHED_SALT), has(ModBlocks.POLISHED_SALT))
                        .group("stairs").save(output, "polished_salt_stairs");
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_SALT_STAIRS, ModBlocks.POLISHED_SALT);
                slabBuilder(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_SALT_SLAB, Ingredient.of(ModBlocks.POLISHED_SALT))
                        .unlockedBy(getHasName(ModBlocks.POLISHED_SALT), has(ModBlocks.POLISHED_SALT))
                        .group("slabs").save(output, "polished_salt_slab");
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_SALT_SLAB, ModBlocks.POLISHED_SALT, 2);
                wallBuilder(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_SALT_WALL, Ingredient.of(ModBlocks.POLISHED_SALT))
                        .unlockedBy(getHasName(ModBlocks.POLISHED_SALT), has(ModBlocks.POLISHED_SALT))
                        .group("walls").save(output, "polished_salt_wall");
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_SALT_WALL, ModBlocks.POLISHED_SALT);
                bricksBuilder(RecipeCategory.BUILDING_BLOCKS, ModBlocks.SALT_BRICKS, Ingredient.of(ModBlocks.POLISHED_SALT))
                        .unlockedBy(getHasName(ModBlocks.POLISHED_SALT), has(ModBlocks.POLISHED_SALT))
                        .unlockedBy(getHasName(ModBlocks.SALT_BRICKS), has(ModBlocks.SALT_BRICKS))
                        .group("bricks").save(output, "salt_bricks");
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.SALT_BRICKS, ModBlocks.SALT_BLOCK);
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.SALT_BRICKS, ModBlocks.POLISHED_SALT);
                stairBuilder(ModBlocks.SALT_BRICKS_STAIRS, Ingredient.of(ModBlocks.SALT_BRICKS))
                        .unlockedBy(getHasName(ModBlocks.SALT_BRICKS), has(ModBlocks.SALT_BRICKS))
                        .group("stairs").save(output, "salt_bricks_stairs");
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.SALT_BRICKS_STAIRS, ModBlocks.SALT_BRICKS);
                slabBuilder(RecipeCategory.BUILDING_BLOCKS, ModBlocks.SALT_BRICKS_SLAB, Ingredient.of(ModBlocks.SALT_BRICKS))
                        .unlockedBy(getHasName(ModBlocks.SALT_BRICKS), has(ModBlocks.SALT_BRICKS))
                        .group("slabs").save(output, "salt_bricks_slab");
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.SALT_BRICKS_SLAB, ModBlocks.SALT_BRICKS, 2);
                wallBuilder(RecipeCategory.BUILDING_BLOCKS, ModBlocks.SALT_BRICKS_WALL, Ingredient.of(ModBlocks.SALT_BRICKS))
                        .unlockedBy(getHasName(ModBlocks.SALT_BRICKS), has(ModBlocks.SALT_BRICKS))
                        .group("walls").save(output, "salt_bricks_wall");
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.SALT_BRICKS_WALL, ModBlocks.SALT_BRICKS);
                shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.SALT_LAMP, 1)
                        .pattern("B")
                        .pattern("I")
                        .define('I', Items.TORCH)
                        .define('B', ModBlocks.SALT_BLOCK)
                        .unlockedBy(getHasName(ModBlocks.SALT_BLOCK), has(ModBlocks.SALT_BLOCK))
                        .unlockedBy(getHasName(ModBlocks.SALT_LAMP), has(ModBlocks.SALT_LAMP))
                        .save(output, "salt_lamp");

                stairBuilder(ModBlocks.SOLID_TARR_STAIRS, Ingredient.of(ModBlocks.SOLID_TARR))
                        .unlockedBy(getHasName(ModBlocks.SOLID_TARR), has(ModBlocks.SOLID_TARR))
                        .group("stairs").save(output, "solid_tarr_stairs");
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.SOLID_TARR_STAIRS, ModBlocks.SOLID_TARR);
                slabBuilder(RecipeCategory.BUILDING_BLOCKS, ModBlocks.SOLID_TARR_SLAB, Ingredient.of(ModBlocks.SOLID_TARR))
                        .unlockedBy(getHasName(ModBlocks.SOLID_TARR), has(ModBlocks.SOLID_TARR))
                        .group("slabs").save(output, "solid_tarr_slab");
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.SOLID_TARR_SLAB, ModBlocks.SOLID_TARR, 2);
                wallBuilder(RecipeCategory.BUILDING_BLOCKS, ModBlocks.SOLID_TARR_WALL, Ingredient.of(ModBlocks.SOLID_TARR))
                        .unlockedBy(getHasName(ModBlocks.SOLID_TARR), has(ModBlocks.SOLID_TARR))
                        .group("walls").save(output, "solid_tarr_wall");
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.SOLID_TARR_WALL, ModBlocks.SOLID_TARR);
                bricksBuilder(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_TARR, Ingredient.of(ModBlocks.SOLID_TARR))
                        .unlockedBy(getHasName(ModBlocks.SOLID_TARR), has(ModBlocks.SOLID_TARR))
                        .unlockedBy(getHasName(ModBlocks.POLISHED_TARR), has(ModBlocks.POLISHED_TARR))
                        .group("polished").save(output, "polished_tarr");
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_TARR, ModBlocks.SOLID_TARR);
                stairBuilder(ModBlocks.POLISHED_TARR_STAIRS, Ingredient.of(ModBlocks.POLISHED_TARR))
                        .unlockedBy(getHasName(ModBlocks.POLISHED_TARR), has(ModBlocks.POLISHED_TARR))
                        .group("stairs").save(output, "polished_tarr_stairs");
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_TARR_STAIRS, ModBlocks.POLISHED_TARR);
                slabBuilder(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_TARR_SLAB, Ingredient.of(ModBlocks.POLISHED_TARR))
                        .unlockedBy(getHasName(ModBlocks.POLISHED_TARR), has(ModBlocks.POLISHED_TARR))
                        .group("slabs").save(output, "polished_tarr_slab");
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_TARR_SLAB, ModBlocks.POLISHED_TARR, 2);
                wallBuilder(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_TARR_WALL, Ingredient.of(ModBlocks.POLISHED_TARR))
                        .unlockedBy(getHasName(ModBlocks.POLISHED_TARR), has(ModBlocks.POLISHED_TARR))
                        .group("walls").save(output, "polished_tarr_wall");
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_TARR_WALL, ModBlocks.POLISHED_TARR);
                bricksBuilder(RecipeCategory.BUILDING_BLOCKS, ModBlocks.TARR_BRICKS, Ingredient.of(ModBlocks.POLISHED_TARR))
                        .unlockedBy(getHasName(ModBlocks.POLISHED_TARR), has(ModBlocks.POLISHED_TARR))
                        .unlockedBy(getHasName(ModBlocks.TARR_BRICKS), has(ModBlocks.TARR_BRICKS))
                        .group("bricks").save(output, "tarr_bricks");
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.TARR_BRICKS, ModBlocks.SOLID_TARR);
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.TARR_BRICKS, ModBlocks.POLISHED_TARR);
                stairBuilder(ModBlocks.TARR_BRICKS_STAIRS, Ingredient.of(ModBlocks.TARR_BRICKS))
                        .unlockedBy(getHasName(ModBlocks.TARR_BRICKS), has(ModBlocks.TARR_BRICKS))
                        .group("stairs").save(output, "tarr_bricks_stairs");
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.TARR_BRICKS_STAIRS, ModBlocks.TARR_BRICKS);
                slabBuilder(RecipeCategory.BUILDING_BLOCKS, ModBlocks.TARR_BRICKS_SLAB, Ingredient.of(ModBlocks.TARR_BRICKS))
                        .unlockedBy(getHasName(ModBlocks.TARR_BRICKS), has(ModBlocks.TARR_BRICKS))
                        .group("slabs").save(output, "tarr_bricks_slab");
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.TARR_BRICKS_SLAB, ModBlocks.TARR_BRICKS, 2);
                wallBuilder(RecipeCategory.BUILDING_BLOCKS, ModBlocks.TARR_BRICKS_WALL, Ingredient.of(ModBlocks.TARR_BRICKS))
                        .unlockedBy(getHasName(ModBlocks.TARR_BRICKS), has(ModBlocks.TARR_BRICKS))
                        .group("walls").save(output, "tarr_bricks_wall");
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.TARR_BRICKS_WALL, ModBlocks.TARR_BRICKS);

                shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.FROSTED_STONE, 4)
                        .pattern("BI")
                        .pattern("IB")
                        .define('I', Blocks.ICE)
                        .define('B', Blocks.STONE)
                        .unlockedBy(getHasName(Blocks.ICE), has(Blocks.ICE))
                        .unlockedBy(getHasName(ModBlocks.FROSTED_STONE), has(ModBlocks.FROSTED_STONE))
                        .save(output, "frosted_stone");
                stairBuilder(ModBlocks.FROSTED_STONE_STAIRS, Ingredient.of(ModBlocks.FROSTED_STONE))
                        .unlockedBy(getHasName(ModBlocks.FROSTED_STONE), has(ModBlocks.FROSTED_STONE))
                        .group("stairs").save(output, "frosted_stone_stairs");
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.FROSTED_STONE_STAIRS, ModBlocks.FROSTED_STONE);
                slabBuilder(RecipeCategory.BUILDING_BLOCKS, ModBlocks.FROSTED_STONE_SLAB, Ingredient.of(ModBlocks.FROSTED_STONE))
                        .unlockedBy(getHasName(ModBlocks.FROSTED_STONE), has(ModBlocks.FROSTED_STONE))
                        .group("slabs").save(output, "frosted_stone_slab");
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.FROSTED_STONE_SLAB, ModBlocks.FROSTED_STONE, 2);
                wallBuilder(RecipeCategory.BUILDING_BLOCKS, ModBlocks.FROSTED_STONE_WALL, Ingredient.of(ModBlocks.FROSTED_STONE))
                        .unlockedBy(getHasName(ModBlocks.FROSTED_STONE), has(ModBlocks.FROSTED_STONE))
                        .group("walls").save(output, "frosted_stone_wall");
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.FROSTED_STONE_WALL, ModBlocks.FROSTED_STONE);
                bricksBuilder(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_FROST, Ingredient.of(ModBlocks.FROSTED_STONE))
                        .unlockedBy(getHasName(ModBlocks.FROSTED_STONE), has(ModBlocks.FROSTED_STONE))
                        .unlockedBy(getHasName(ModBlocks.POLISHED_FROST), has(ModBlocks.POLISHED_FROST))
                        .group("polished").save(output, "polished_frost");
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_FROST, ModBlocks.FROSTED_STONE);
                stairBuilder(ModBlocks.POLISHED_FROST_STAIRS, Ingredient.of(ModBlocks.POLISHED_FROST))
                        .unlockedBy(getHasName(ModBlocks.POLISHED_FROST), has(ModBlocks.POLISHED_FROST))
                        .group("stairs").save(output, "polished_frost_stairs");
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_FROST_STAIRS, ModBlocks.POLISHED_FROST);
                slabBuilder(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_FROST_SLAB, Ingredient.of(ModBlocks.POLISHED_FROST))
                        .unlockedBy(getHasName(ModBlocks.POLISHED_FROST), has(ModBlocks.POLISHED_FROST))
                        .group("slabs").save(output, "polished_frost_slab");
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_FROST_SLAB, ModBlocks.POLISHED_FROST, 2);
                wallBuilder(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_FROST_WALL, Ingredient.of(ModBlocks.POLISHED_FROST))
                        .unlockedBy(getHasName(ModBlocks.POLISHED_FROST), has(ModBlocks.POLISHED_FROST))
                        .group("walls").save(output, "polished_frost_wall");
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_FROST_WALL, ModBlocks.POLISHED_FROST);
                bricksBuilder(RecipeCategory.BUILDING_BLOCKS, ModBlocks.FROST_BRICKS, Ingredient.of(ModBlocks.POLISHED_FROST))
                        .unlockedBy(getHasName(ModBlocks.POLISHED_FROST), has(ModBlocks.POLISHED_FROST))
                        .unlockedBy(getHasName(ModBlocks.FROST_BRICKS), has(ModBlocks.FROST_BRICKS))
                        .group("bricks").save(output, "frost_bricks");
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.FROST_BRICKS, ModBlocks.FROSTED_STONE);
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.FROST_BRICKS, ModBlocks.POLISHED_FROST);
                stairBuilder(ModBlocks.FROST_BRICKS_STAIRS, Ingredient.of(ModBlocks.FROST_BRICKS))
                        .unlockedBy(getHasName(ModBlocks.FROST_BRICKS), has(ModBlocks.FROST_BRICKS))
                        .group("stairs").save(output, "frost_bricks_stairs");
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.FROST_BRICKS_STAIRS, ModBlocks.FROST_BRICKS);
                slabBuilder(RecipeCategory.BUILDING_BLOCKS, ModBlocks.FROST_BRICKS_SLAB, Ingredient.of(ModBlocks.FROST_BRICKS))
                        .unlockedBy(getHasName(ModBlocks.FROST_BRICKS), has(ModBlocks.FROST_BRICKS))
                        .group("slabs").save(output, "frost_bricks_slab");
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.FROST_BRICKS_SLAB, ModBlocks.FROST_BRICKS, 2);
                wallBuilder(RecipeCategory.BUILDING_BLOCKS, ModBlocks.FROST_BRICKS_WALL, Ingredient.of(ModBlocks.FROST_BRICKS))
                        .unlockedBy(getHasName(ModBlocks.FROST_BRICKS), has(ModBlocks.FROST_BRICKS))
                        .group("walls").save(output, "frost_bricks_wall");
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.FROST_BRICKS_WALL, ModBlocks.FROST_BRICKS);

                shapeless(RecipeCategory.DECORATIONS, ModBlocks.SNOWY_BUSH)
                        .requires(Items.SNOWBALL).requires(Items.SNOWBALL).requires(Items.SNOWBALL)
                        .requires(Items.BUSH)
                        .unlockedBy(getHasName(ModBlocks.SNOWY_BUSH), has(ModBlocks.SNOWY_BUSH))
                        .save(output, "snowy_bush");
                shapeless(RecipeCategory.DECORATIONS, ModBlocks.GRASS_GROWTHS, 4)
                        .requires(Blocks.SHORT_GRASS)
                        .unlockedBy(getHasName(ModBlocks.GRASS_GROWTHS), has(ModBlocks.GRASS_GROWTHS))
                        .group("grass_growths").save(output, "grass_growths_from_short_grass");
                shapeless(RecipeCategory.DECORATIONS, ModBlocks.GRASS_GROWTHS, 8)
                        .requires(Blocks.TALL_GRASS)
                        .unlockedBy(getHasName(ModBlocks.GRASS_GROWTHS), has(ModBlocks.GRASS_GROWTHS))
                        .group("grass_growths").save(output, "grass_growths_from_tall_grass");
                shapeless(RecipeCategory.MISC, ModBlocks.FROZEN_GRASS)
                        .requires(Blocks.ICE).requires(ModTags.Items.FROZEN_GRASS_CRAFTABLE)
                        .unlockedBy(getHasName(ModBlocks.FROZEN_GRASS), has(ModBlocks.FROZEN_GRASS))
                        .save(output, "frozen_grass");
                shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.PACKED_SNOW, 1)
                        .pattern("II")
                        .pattern("II")
                        .define('I', Blocks.SNOW_BLOCK)
                        .unlockedBy(getHasName(Blocks.SNOW_BLOCK), has(Blocks.SNOW_BLOCK))
                        .unlockedBy(getHasName(ModBlocks.PACKED_SNOW), has(ModBlocks.PACKED_SNOW))
                        .save(output, "packed_snow");
                bricksBuilder(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_SNOW, Ingredient.of(ModBlocks.PACKED_SNOW))
                        .unlockedBy(getHasName(ModBlocks.PACKED_SNOW), has(ModBlocks.PACKED_SNOW))
                        .unlockedBy(getHasName(ModBlocks.POLISHED_SNOW), has(ModBlocks.POLISHED_SNOW))
                        .group("polished").save(output, "polished_snow");
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_SNOW, ModBlocks.PACKED_SNOW);
                stairBuilder(ModBlocks.POLISHED_SNOW_STAIRS, Ingredient.of(ModBlocks.POLISHED_SNOW))
                        .unlockedBy(getHasName(ModBlocks.POLISHED_SNOW), has(ModBlocks.POLISHED_SNOW))
                        .group("stairs").save(output, "polished_snow_stairs");
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_SNOW_STAIRS, ModBlocks.POLISHED_SNOW);
                slabBuilder(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_SNOW_SLAB, Ingredient.of(ModBlocks.POLISHED_SNOW))
                        .unlockedBy(getHasName(ModBlocks.POLISHED_SNOW), has(ModBlocks.POLISHED_SNOW))
                        .group("slabs").save(output, "polished_snow_slab");
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_SNOW_SLAB, ModBlocks.POLISHED_SNOW, 2);
                wallBuilder(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_SNOW_WALL, Ingredient.of(ModBlocks.POLISHED_SNOW))
                        .unlockedBy(getHasName(ModBlocks.POLISHED_SNOW), has(ModBlocks.POLISHED_SNOW))
                        .group("walls").save(output, "polished_snow_wall");
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_SNOW_WALL, ModBlocks.POLISHED_SNOW);
                bricksBuilder(RecipeCategory.BUILDING_BLOCKS, ModBlocks.PACKED_SNOW_BRICKS, Ingredient.of(ModBlocks.POLISHED_SNOW))
                        .unlockedBy(getHasName(ModBlocks.POLISHED_SNOW), has(ModBlocks.POLISHED_SNOW))
                        .unlockedBy(getHasName(ModBlocks.PACKED_SNOW_BRICKS), has(ModBlocks.PACKED_SNOW_BRICKS))
                        .group("bricks").save(output, "snow_bricks");
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.PACKED_SNOW_BRICKS, ModBlocks.PACKED_SNOW);
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.PACKED_SNOW_BRICKS, ModBlocks.POLISHED_SNOW);
                stairBuilder(ModBlocks.PACKED_SNOW_BRICKS_STAIRS, Ingredient.of(ModBlocks.PACKED_SNOW_BRICKS))
                        .unlockedBy(getHasName(ModBlocks.PACKED_SNOW_BRICKS), has(ModBlocks.PACKED_SNOW_BRICKS))
                        .group("stairs").save(output, "snow_bricks_stairs");
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.PACKED_SNOW_BRICKS_STAIRS, ModBlocks.PACKED_SNOW_BRICKS);
                slabBuilder(RecipeCategory.BUILDING_BLOCKS, ModBlocks.PACKED_SNOW_BRICKS_SLAB, Ingredient.of(ModBlocks.PACKED_SNOW_BRICKS))
                        .unlockedBy(getHasName(ModBlocks.PACKED_SNOW_BRICKS), has(ModBlocks.PACKED_SNOW_BRICKS))
                        .group("slabs").save(output, "snow_bricks_slab");
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.PACKED_SNOW_BRICKS_SLAB, ModBlocks.PACKED_SNOW_BRICKS, 2);
                wallBuilder(RecipeCategory.BUILDING_BLOCKS, ModBlocks.PACKED_SNOW_BRICKS_WALL, Ingredient.of(ModBlocks.PACKED_SNOW_BRICKS))
                        .unlockedBy(getHasName(ModBlocks.PACKED_SNOW_BRICKS), has(ModBlocks.PACKED_SNOW_BRICKS))
                        .group("walls").save(output, "snow_bricks_wall");
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.PACKED_SNOW_BRICKS_WALL, ModBlocks.PACKED_SNOW_BRICKS);

                stairBuilder(ModBlocks.QUARTZITE_STAIRS, Ingredient.of(ModBlocks.QUARTZITE))
                        .unlockedBy(getHasName(ModBlocks.QUARTZITE), has(ModBlocks.QUARTZITE))
                        .group("stairs").save(output, "quartzite_stairs");
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.QUARTZITE_STAIRS, ModBlocks.QUARTZITE);
                slabBuilder(RecipeCategory.BUILDING_BLOCKS, ModBlocks.QUARTZITE_SLAB, Ingredient.of(ModBlocks.QUARTZITE))
                        .unlockedBy(getHasName(ModBlocks.QUARTZITE), has(ModBlocks.QUARTZITE))
                        .group("slabs").save(output, "quartzite_slab");
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.QUARTZITE_SLAB, ModBlocks.QUARTZITE, 2);
                wallBuilder(RecipeCategory.BUILDING_BLOCKS, ModBlocks.QUARTZITE_WALL, Ingredient.of(ModBlocks.QUARTZITE))
                        .unlockedBy(getHasName(ModBlocks.QUARTZITE), has(ModBlocks.QUARTZITE))
                        .group("walls").save(output, "quartzite_wall");
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.QUARTZITE_WALL, ModBlocks.QUARTZITE);
                bricksBuilder(RecipeCategory.BUILDING_BLOCKS, Blocks.QUARTZ_BLOCK, Ingredient.of(ModBlocks.QUARTZITE))
                        .unlockedBy(getHasName(ModBlocks.QUARTZITE), has(ModBlocks.QUARTZITE))
                        .unlockedBy(getHasName(Blocks.QUARTZ_BLOCK), has(Blocks.QUARTZ_BLOCK))
                        .group("polished").save(output, "quartz_block_from_quartzite");
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, Blocks.QUARTZ_BLOCK, ModBlocks.QUARTZITE);
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, Blocks.QUARTZ_BRICKS, ModBlocks.QUARTZITE);
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, Blocks.QUARTZ_PILLAR, ModBlocks.QUARTZITE);

                shapeless(RecipeCategory.BUILDING_BLOCKS, ModBlocks.IGNITED_BRIMSTONE, 4)
                        .requires(Blocks.MAGMA_BLOCK).requires(ModBlocks.BRIMSTONE)
                        .requires(ModBlocks.BRIMSTONE).requires(Blocks.MAGMA_BLOCK)
                        .unlockedBy(getHasName(ModBlocks.BRIMSTONE), has(ModBlocks.BRIMSTONE))
                        .unlockedBy(getHasName(ModBlocks.IGNITED_BRIMSTONE), has(ModBlocks.IGNITED_BRIMSTONE))
                        .save(output, "ignited_brimstone");
                shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_BRIMSTONE_BRICKS, 4)
                        .pattern("BBB")
                        .pattern("III")
                        .pattern("BBB")
                        .define('I', ModBlocks.IGNITED_BRIMSTONE)
                        .define('B', ModBlocks.BRIMSTONE_BRICKS)
                        .unlockedBy(getHasName(ModBlocks.IGNITED_BRIMSTONE), has(ModBlocks.IGNITED_BRIMSTONE))
                        .unlockedBy(getHasName(ModBlocks.CHISELED_BRIMSTONE_BRICKS), has(ModBlocks.CHISELED_BRIMSTONE_BRICKS))
                        .group("chiseled_bricks").save(output, "chiseled_brimstone_bricks");
                bricksBuilder(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_BRIMSTONE, Ingredient.of(ModBlocks.BRIMSTONE))
                        .unlockedBy(getHasName(ModBlocks.BRIMSTONE), has(ModBlocks.BRIMSTONE))
                        .unlockedBy(getHasName(ModBlocks.POLISHED_BRIMSTONE), has(ModBlocks.POLISHED_BRIMSTONE))
                        .group("polished").save(output, "polished_brimstone");
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_BRIMSTONE, ModBlocks.BRIMSTONE);
                stairBuilder(ModBlocks.POLISHED_BRIMSTONE_STAIRS, Ingredient.of(ModBlocks.POLISHED_BRIMSTONE))
                        .unlockedBy(getHasName(ModBlocks.POLISHED_BRIMSTONE), has(ModBlocks.POLISHED_BRIMSTONE))
                        .group("stairs").save(output, "polished_brimstone_stairs");
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_BRIMSTONE_STAIRS, ModBlocks.POLISHED_BRIMSTONE);
                slabBuilder(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_BRIMSTONE_SLAB, Ingredient.of(ModBlocks.POLISHED_BRIMSTONE))
                        .unlockedBy(getHasName(ModBlocks.POLISHED_BRIMSTONE), has(ModBlocks.POLISHED_BRIMSTONE))
                        .group("slabs").save(output, "polished_brimstone_slab");
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_BRIMSTONE_SLAB, ModBlocks.POLISHED_BRIMSTONE, 2);
                wallBuilder(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_BRIMSTONE_WALL, Ingredient.of(ModBlocks.POLISHED_BRIMSTONE))
                        .unlockedBy(getHasName(ModBlocks.POLISHED_BRIMSTONE), has(ModBlocks.POLISHED_BRIMSTONE))
                        .group("walls").save(output, "polished_brimstone_wall");
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_BRIMSTONE_WALL, ModBlocks.POLISHED_BRIMSTONE);
                bricksBuilder(RecipeCategory.BUILDING_BLOCKS, ModBlocks.BRIMSTONE_BRICKS, Ingredient.of(ModBlocks.POLISHED_BRIMSTONE))
                        .unlockedBy(getHasName(ModBlocks.POLISHED_BRIMSTONE), has(ModBlocks.POLISHED_BRIMSTONE))
                        .unlockedBy(getHasName(ModBlocks.BRIMSTONE_BRICKS), has(ModBlocks.BRIMSTONE_BRICKS))
                        .group("bricks").save(output, "brimstone_bricks");
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.BRIMSTONE_BRICKS, ModBlocks.BRIMSTONE);
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.BRIMSTONE_BRICKS, ModBlocks.POLISHED_BRIMSTONE);
                stairBuilder(ModBlocks.BRIMSTONE_BRICKS_STAIRS, Ingredient.of(ModBlocks.BRIMSTONE_BRICKS))
                        .unlockedBy(getHasName(ModBlocks.BRIMSTONE_BRICKS), has(ModBlocks.BRIMSTONE_BRICKS))
                        .group("stairs").save(output, "brimstone_bricks_stairs");
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.BRIMSTONE_BRICKS_STAIRS, ModBlocks.BRIMSTONE_BRICKS);
                slabBuilder(RecipeCategory.BUILDING_BLOCKS, ModBlocks.BRIMSTONE_BRICKS_SLAB, Ingredient.of(ModBlocks.BRIMSTONE_BRICKS))
                        .unlockedBy(getHasName(ModBlocks.BRIMSTONE_BRICKS), has(ModBlocks.BRIMSTONE_BRICKS))
                        .group("slabs").save(output, "brimstone_bricks_slab");
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.BRIMSTONE_BRICKS_SLAB, ModBlocks.BRIMSTONE_BRICKS, 2);
                wallBuilder(RecipeCategory.BUILDING_BLOCKS, ModBlocks.BRIMSTONE_BRICKS_WALL, Ingredient.of(ModBlocks.BRIMSTONE_BRICKS))
                        .unlockedBy(getHasName(ModBlocks.BRIMSTONE_BRICKS), has(ModBlocks.BRIMSTONE_BRICKS))
                        .group("walls").save(output, "brimstone_bricks_wall");
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.BRIMSTONE_BRICKS_WALL, ModBlocks.BRIMSTONE_BRICKS);
                oreSmelting(List.of(ModBlocks.BRIMSTONE_BRICKS), RecipeCategory.BUILDING_BLOCKS, CookingBookCategory.BLOCKS, ModBlocks.CRACKED_BRIMSTONE_BRICKS, 0, 200, "cracked_brimstone_bricks");
                oreBlasting(List.of(ModBlocks.BRIMSTONE_BRICKS), RecipeCategory.BUILDING_BLOCKS, CookingBookCategory.BLOCKS, ModBlocks.CRACKED_BRIMSTONE_BRICKS, 0, 100, "cracked_brimstone_bricks");
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CRACKED_BRIMSTONE_BRICKS, ModBlocks.BRIMSTONE_BRICKS);
                stairBuilder(ModBlocks.CRACKED_BRIMSTONE_BRICKS_STAIRS, Ingredient.of(ModBlocks.CRACKED_BRIMSTONE_BRICKS))
                        .unlockedBy(getHasName(ModBlocks.CRACKED_BRIMSTONE_BRICKS), has(ModBlocks.CRACKED_BRIMSTONE_BRICKS))
                        .group("stairs").save(output, "cracked_brimstone_bricks_stairs");
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CRACKED_BRIMSTONE_BRICKS_STAIRS, ModBlocks.CRACKED_BRIMSTONE_BRICKS);
                slabBuilder(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CRACKED_BRIMSTONE_BRICKS_SLAB, Ingredient.of(ModBlocks.CRACKED_BRIMSTONE_BRICKS))
                        .unlockedBy(getHasName(ModBlocks.CRACKED_BRIMSTONE_BRICKS), has(ModBlocks.CRACKED_BRIMSTONE_BRICKS))
                        .group("slabs").save(output, "cracked_brimstone_bricks_slab");
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CRACKED_BRIMSTONE_BRICKS_SLAB, ModBlocks.CRACKED_BRIMSTONE_BRICKS, 2);
                wallBuilder(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CRACKED_BRIMSTONE_BRICKS_WALL, Ingredient.of(ModBlocks.CRACKED_BRIMSTONE_BRICKS))
                        .unlockedBy(getHasName(ModBlocks.CRACKED_BRIMSTONE_BRICKS), has(ModBlocks.CRACKED_BRIMSTONE_BRICKS))
                        .group("walls").save(output, "cracked_brimstone_bricks_wall");
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CRACKED_BRIMSTONE_BRICKS_WALL, ModBlocks.CRACKED_BRIMSTONE_BRICKS);
                shapeless(RecipeCategory.BUILDING_BLOCKS, ModBlocks.MOSSY_BRIMSTONE_BRICKS, 1)
                        .requires(ModBlocks.BRIMGRASS).requires(ModBlocks.BRIMSTONE_BRICKS)
                        .unlockedBy(getHasName(ModBlocks.BRIMSTONE_BRICKS), has(ModBlocks.BRIMSTONE_BRICKS))
                        .unlockedBy(getHasName(ModBlocks.MOSSY_BRIMSTONE_BRICKS), has(ModBlocks.MOSSY_BRIMSTONE_BRICKS))
                        .save(output, "mossy_brimstone_bricks");
                stairBuilder(ModBlocks.MOSSY_BRIMSTONE_BRICKS_STAIRS, Ingredient.of(ModBlocks.MOSSY_BRIMSTONE_BRICKS))
                        .unlockedBy(getHasName(ModBlocks.MOSSY_BRIMSTONE_BRICKS), has(ModBlocks.MOSSY_BRIMSTONE_BRICKS))
                        .group("stairs").save(output, "mossy_brimstone_bricks_stairs");
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.MOSSY_BRIMSTONE_BRICKS_STAIRS, ModBlocks.MOSSY_BRIMSTONE_BRICKS);
                slabBuilder(RecipeCategory.BUILDING_BLOCKS, ModBlocks.MOSSY_BRIMSTONE_BRICKS_SLAB, Ingredient.of(ModBlocks.MOSSY_BRIMSTONE_BRICKS))
                        .unlockedBy(getHasName(ModBlocks.MOSSY_BRIMSTONE_BRICKS), has(ModBlocks.MOSSY_BRIMSTONE_BRICKS))
                        .group("slabs").save(output, "mossy_brimstone_bricks_slab");
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.MOSSY_BRIMSTONE_BRICKS_SLAB, ModBlocks.MOSSY_BRIMSTONE_BRICKS, 2);
                wallBuilder(RecipeCategory.BUILDING_BLOCKS, ModBlocks.MOSSY_BRIMSTONE_BRICKS_WALL, Ingredient.of(ModBlocks.MOSSY_BRIMSTONE_BRICKS))
                        .unlockedBy(getHasName(ModBlocks.MOSSY_BRIMSTONE_BRICKS), has(ModBlocks.MOSSY_BRIMSTONE_BRICKS))
                        .group("walls").save(output, "mossy_brimstone_bricks_wall");
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.MOSSY_BRIMSTONE_BRICKS_WALL, ModBlocks.MOSSY_BRIMSTONE_BRICKS);

                shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.COARSE_DRIED_DIRT, 4)
                        .pattern("DS")
                        .pattern("SD")
                        .define('S', Blocks.GRAVEL)
                        .define('D', ModBlocks.DRIED_DIRT)
                        .unlockedBy(getHasName(ModBlocks.DRIED_DIRT), has(ModBlocks.DRIED_DIRT))
                        .unlockedBy(getHasName(ModBlocks.COARSE_DRIED_DIRT), has(ModBlocks.COARSE_DRIED_DIRT))
                        .group("coarse_dirt").save(output, "coarse_dried_dirt");
                shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.COARSE_WETLAND, 4)
                        .pattern("DS")
                        .pattern("SD")
                        .define('S', Blocks.GRAVEL)
                        .define('D', ModBlocks.WETLAND)
                        .unlockedBy(getHasName(ModBlocks.WETLAND), has(ModBlocks.WETLAND))
                        .unlockedBy(getHasName(ModBlocks.COARSE_WETLAND), has(ModBlocks.COARSE_WETLAND))
                        .group("coarse_dirt").save(output, "coarse_wetland");

                shaped(RecipeCategory.MISC, Blocks.CACTUS)
                        .pattern("OO")
                        .pattern("OO")
                        .define('O', ModItems.BARREL_CACTUS)
                        .unlockedBy(getHasName(ModItems.BARREL_CACTUS), has(ModItems.BARREL_CACTUS))
                        .save(output, "cactus_from_barrel_cactus");

                shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.OAK_PLATFORM, 16)
                        .pattern("LLL")
                        .pattern("/ /")
                        .pattern("LLL")
                        .define('L', Blocks.OAK_LOG)
                        .define('/', Items.STICK)
                        .unlockedBy(getHasName(ModBlocks.OAK_PLATFORM), has(ModBlocks.OAK_PLATFORM))
                        .unlockedBy(getHasName(Blocks.OAK_LOG), has(Blocks.OAK_LOG))
                        .group("platform").save(output, "oak_platform");
                shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.BIRCH_PLATFORM, 16)
                        .pattern("LLL")
                        .pattern("/ /")
                        .pattern("LLL")
                        .define('L', Blocks.BIRCH_LOG)
                        .define('/', Items.STICK)
                        .unlockedBy(getHasName(ModBlocks.BIRCH_PLATFORM), has(ModBlocks.BIRCH_PLATFORM))
                        .unlockedBy(getHasName(Blocks.BIRCH_LOG), has(Blocks.BIRCH_LOG))
                        .group("platform").save(output, "birch_platform");
                shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.SPRUCE_PLATFORM, 16)
                        .pattern("LLL")
                        .pattern("/ /")
                        .pattern("LLL")
                        .define('L', Blocks.SPRUCE_LOG)
                        .define('/', Items.STICK)
                        .unlockedBy(getHasName(ModBlocks.SPRUCE_PLATFORM), has(ModBlocks.SPRUCE_PLATFORM))
                        .unlockedBy(getHasName(Blocks.SPRUCE_LOG), has(Blocks.SPRUCE_LOG))
                        .group("platform").save(output, "spruce_platform");
                shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.JUNGLE_PLATFORM, 16)
                        .pattern("LLL")
                        .pattern("/ /")
                        .pattern("LLL")
                        .define('L', Blocks.JUNGLE_LOG)
                        .define('/', Items.STICK)
                        .unlockedBy(getHasName(ModBlocks.JUNGLE_PLATFORM), has(ModBlocks.JUNGLE_PLATFORM))
                        .unlockedBy(getHasName(Blocks.JUNGLE_LOG), has(Blocks.JUNGLE_LOG))
                        .group("platform").save(output, "jungle_platform");
                shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.ACACIA_PLATFORM, 16)
                        .pattern("LLL")
                        .pattern("/ /")
                        .pattern("LLL")
                        .define('L', Blocks.ACACIA_LOG)
                        .define('/', Items.STICK)
                        .unlockedBy(getHasName(ModBlocks.ACACIA_PLATFORM), has(ModBlocks.ACACIA_PLATFORM))
                        .unlockedBy(getHasName(Blocks.ACACIA_LOG), has(Blocks.ACACIA_LOG))
                        .group("platform").save(output, "acacia_platform");
                shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.DARK_OAK_PLATFORM, 16)
                        .pattern("LLL")
                        .pattern("/ /")
                        .pattern("LLL")
                        .define('L', Blocks.DARK_OAK_LOG)
                        .define('/', Items.STICK)
                        .unlockedBy(getHasName(ModBlocks.DARK_OAK_PLATFORM), has(ModBlocks.DARK_OAK_PLATFORM))
                        .unlockedBy(getHasName(Blocks.DARK_OAK_LOG), has(Blocks.DARK_OAK_LOG))
                        .group("platform").save(output, "dark_oak_platform");
                shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.MANGROVE_PLATFORM, 16)
                        .pattern("LLL")
                        .pattern("/ /")
                        .pattern("LLL")
                        .define('L', Blocks.MANGROVE_LOG)
                        .define('/', Items.STICK)
                        .unlockedBy(getHasName(ModBlocks.MANGROVE_PLATFORM), has(ModBlocks.MANGROVE_PLATFORM))
                        .unlockedBy(getHasName(Blocks.MANGROVE_LOG), has(Blocks.MANGROVE_LOG))
                        .group("platform").save(output, "mangrove_platform");
                shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHERRY_PLATFORM, 16)
                        .pattern("LLL")
                        .pattern("/ /")
                        .pattern("LLL")
                        .define('L', Blocks.CHERRY_LOG)
                        .define('/', Items.STICK)
                        .unlockedBy(getHasName(ModBlocks.CHERRY_PLATFORM), has(ModBlocks.CHERRY_PLATFORM))
                        .unlockedBy(getHasName(Blocks.CHERRY_LOG), has(Blocks.CHERRY_LOG))
                        .group("platform").save(output, "cherry_platform");
                shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.PALE_OAK_PLATFORM, 16)
                        .pattern("LLL")
                        .pattern("/ /")
                        .pattern("LLL")
                        .define('L', Blocks.PALE_OAK_LOG)
                        .define('/', Items.STICK)
                        .unlockedBy(getHasName(ModBlocks.PALE_OAK_PLATFORM), has(ModBlocks.PALE_OAK_PLATFORM))
                        .unlockedBy(getHasName(Blocks.PALE_OAK_LOG), has(Blocks.PALE_OAK_LOG))
                        .group("platform").save(output, "pale_oak_platform");
                shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POPLAR_PLATFORM, 16)
                        .pattern("LLL")
                        .pattern("/ /")
                        .pattern("LLL")
                        .define('L', Blocks.POPLAR_LOG)
                        .define('/', Items.STICK)
                        .unlockedBy(getHasName(ModBlocks.POPLAR_PLATFORM), has(ModBlocks.POPLAR_PLATFORM))
                        .unlockedBy(getHasName(Blocks.POPLAR_LOG), has(Blocks.POPLAR_LOG))
                        .group("platform").save(output, "poplar_platform");
                shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.BAMBOO_PLATFORM, 16)
                        .pattern("LLL")
                        .pattern("/ /")
                        .pattern("LLL")
                        .define('L', Blocks.BAMBOO_BLOCK)
                        .define('/', Items.STICK)
                        .unlockedBy(getHasName(ModBlocks.BAMBOO_PLATFORM), has(ModBlocks.BAMBOO_PLATFORM))
                        .unlockedBy(getHasName(Blocks.BAMBOO_BLOCK), has(Blocks.BAMBOO_BLOCK))
                        .group("platform").save(output, "bamboo_platform");

                shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.GINKGO_WOOD, 3)
                        .pattern("LL")
                        .pattern("LL")
                        .define('L', ModBlocks.GINKGO_LOG)
                        .unlockedBy(getHasName(ModBlocks.GINKGO_LOG), has(ModBlocks.GINKGO_LOG))
                        .unlockedBy(getHasName(ModBlocks.GINKGO_WOOD), has(ModBlocks.GINKGO_WOOD))
                        .group("wood").save(output, "ginkgo_wood");
                shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.STRIPPED_GINKGO_WOOD, 3)
                        .pattern("LL")
                        .pattern("LL")
                        .define('L', ModBlocks.STRIPPED_GINKGO_LOG)
                        .unlockedBy(getHasName(ModBlocks.STRIPPED_GINKGO_LOG), has(ModBlocks.STRIPPED_GINKGO_LOG))
                        .unlockedBy(getHasName(ModBlocks.STRIPPED_GINKGO_WOOD), has(ModBlocks.STRIPPED_GINKGO_WOOD))
                        .group("wood").save(output, "stripped_ginkgo_wood");
                shapeless(RecipeCategory.BUILDING_BLOCKS, ModBlocks.GINKGO_PLANKS, 4)
                        .requires(ModTags.Items.GINKGO_LOGS)
                        .unlockedBy(getHasName(ModBlocks.GINKGO_LOG), has(ModTags.Items.GINKGO_LOGS))
                        .group("planks").save(output, "ginkgo_planks");
                stairBuilder(ModBlocks.GINKGO_STAIRS, Ingredient.of(ModBlocks.GINKGO_PLANKS))
                        .unlockedBy(getHasName(ModBlocks.GINKGO_PLANKS), has(ModBlocks.GINKGO_PLANKS))
                        .group("wooden_stairs").save(output, "ginkgo_stairs");
                slabBuilder(RecipeCategory.BUILDING_BLOCKS, ModBlocks.GINKGO_SLAB, Ingredient.of(ModBlocks.GINKGO_PLANKS))
                        .unlockedBy(getHasName(ModBlocks.GINKGO_PLANKS), has(ModBlocks.GINKGO_PLANKS))
                        .group("wooden_slabs").save(output, "ginkgo_slab");
                fenceBuilder(ModBlocks.GINKGO_FENCE, Ingredient.of(ModBlocks.GINKGO_PLANKS))
                        .unlockedBy(getHasName(ModBlocks.GINKGO_PLANKS), has(ModBlocks.GINKGO_PLANKS))
                        .group("wooden_fences").save(output, "ginkgo_fence");
                fenceGateBuilder(ModBlocks.GINKGO_FENCE_GATE, Ingredient.of(ModBlocks.GINKGO_PLANKS))
                        .unlockedBy(getHasName(ModBlocks.GINKGO_PLANKS), has(ModBlocks.GINKGO_PLANKS))
                        .group("wooden_fence_gates").save(output, "ginkgo_fence_gate");
                pressurePlateBuilder(RecipeCategory.REDSTONE, ModBlocks.GINKGO_PRESSURE_PLATE, Ingredient.of(ModBlocks.GINKGO_PLANKS))
                        .unlockedBy(getHasName(ModBlocks.GINKGO_PLANKS), has(ModBlocks.GINKGO_PLANKS))
                        .group("wooden_pressure_plates").save(output, "ginkgo_pressure_plate");
                buttonBuilder(ModBlocks.GINKGO_BUTTON, Ingredient.of(ModBlocks.GINKGO_PLANKS))
                        .unlockedBy(getHasName(ModBlocks.GINKGO_PLANKS), has(ModBlocks.GINKGO_PLANKS))
                        .group("wooden_buttons").save(output, "ginkgo_button");
                doorBuilder(ModBlocks.GINKGO_DOOR, Ingredient.of(ModBlocks.GINKGO_PLANKS))
                        .unlockedBy(getHasName(ModBlocks.GINKGO_PLANKS), has(ModBlocks.GINKGO_PLANKS))
                        .group("wooden_doors").save(output, "ginkgo_door");
                trapdoorBuilder(ModBlocks.GINKGO_TRAPDOOR, Ingredient.of(ModBlocks.GINKGO_PLANKS))
                        .unlockedBy(getHasName(ModBlocks.GINKGO_PLANKS), has(ModBlocks.GINKGO_PLANKS))
                        .group("wooden_trapdoors").save(output, "ginkgo_trapdoor");
                shelf(ModBlocks.GINKGO_SHELF, ModBlocks.STRIPPED_GINKGO_LOG);
                signBuilder(ModItems.GINKGO_SIGN, Ingredient.of(ModBlocks.GINKGO_PLANKS))
                        .unlockedBy(getHasName(ModBlocks.GINKGO_PLANKS), has(ModBlocks.GINKGO_PLANKS))
                        .group("signs").save(output, "ginkgo_sign");
                hangingSignBuilder(ModItems.HANGING_GINKGO_SIGN, Ingredient.of(ModBlocks.STRIPPED_GINKGO_LOG))
                        .unlockedBy(getHasName(ModBlocks.STRIPPED_GINKGO_LOG), has(ModBlocks.STRIPPED_GINKGO_LOG))
                        .group("hanging_signs").save(output, "hanging_ginkgo_sign");
                chestBoat(ModItems.GINKGO_CHEST_BOAT, ModItems.GINKGO_BOAT);
                woodenBoat(ModItems.GINKGO_BOAT, ModBlocks.GINKGO_PLANKS);
                shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.GINKGO_PLATFORM, 16)
                        .pattern("LLL")
                        .pattern("/ /")
                        .pattern("LLL")
                        .define('L', ModBlocks.GINKGO_LOG)
                        .define('/', Items.STICK)
                        .unlockedBy(getHasName(ModBlocks.GINKGO_PLATFORM), has(ModBlocks.GINKGO_PLATFORM))
                        .unlockedBy(getHasName(ModBlocks.GINKGO_LOG), has(ModBlocks.GINKGO_LOG))
                        .group("platform").save(output, "ginkgo_platform");

                shapeless(RecipeCategory.BUILDING_BLOCKS, ModBlocks.TAXITE_PLANKS, 2)
                        .requires(ModBlocks.PROTOTAXITE_LOG)
                        .unlockedBy(getHasName(ModBlocks.PROTOTAXITE_LOG), has(ModBlocks.PROTOTAXITE_LOG))
                        .group("planks").save(output, "taxite_planks");
                stairBuilder(ModBlocks.TAXITE_STAIRS, Ingredient.of(ModBlocks.TAXITE_PLANKS))
                        .unlockedBy(getHasName(ModBlocks.TAXITE_PLANKS), has(ModBlocks.TAXITE_PLANKS))
                        .group("wooden_stairs").save(output, "taxite_stairs");
                slabBuilder(RecipeCategory.BUILDING_BLOCKS, ModBlocks.TAXITE_SLAB, Ingredient.of(ModBlocks.TAXITE_PLANKS))
                        .unlockedBy(getHasName(ModBlocks.TAXITE_PLANKS), has(ModBlocks.TAXITE_PLANKS))
                        .group("wooden_slabs").save(output, "taxite_slab");
                fenceBuilder(ModBlocks.TAXITE_FENCE, Ingredient.of(ModBlocks.TAXITE_PLANKS))
                        .unlockedBy(getHasName(ModBlocks.TAXITE_PLANKS), has(ModBlocks.TAXITE_PLANKS))
                        .group("wooden_fences").save(output, "taxite_fence");
                fenceGateBuilder(ModBlocks.TAXITE_FENCE_GATE, Ingredient.of(ModBlocks.TAXITE_PLANKS))
                        .unlockedBy(getHasName(ModBlocks.TAXITE_PLANKS), has(ModBlocks.TAXITE_PLANKS))
                        .group("wooden_fence_gates").save(output, "taxite_fence_gate");
                pressurePlateBuilder(RecipeCategory.REDSTONE, ModBlocks.TAXITE_PRESSURE_PLATE, Ingredient.of(ModBlocks.TAXITE_PLANKS))
                        .unlockedBy(getHasName(ModBlocks.TAXITE_PLANKS), has(ModBlocks.TAXITE_PLANKS))
                        .group("wooden_pressure_plates").save(output, "taxite_pressure_plate");
                buttonBuilder(ModBlocks.TAXITE_BUTTON, Ingredient.of(ModBlocks.TAXITE_PLANKS))
                        .unlockedBy(getHasName(ModBlocks.TAXITE_PLANKS), has(ModBlocks.TAXITE_PLANKS))
                        .group("wooden_buttons").save(output, "taxite_button");
                doorBuilder(ModBlocks.TAXITE_DOOR, Ingredient.of(ModBlocks.TAXITE_PLANKS))
                        .unlockedBy(getHasName(ModBlocks.TAXITE_PLANKS), has(ModBlocks.TAXITE_PLANKS))
                        .group("wooden_doors").save(output, "taxite_door");
                trapdoorBuilder(ModBlocks.TAXITE_TRAPDOOR, Ingredient.of(ModBlocks.TAXITE_PLANKS))
                        .unlockedBy(getHasName(ModBlocks.TAXITE_PLANKS), has(ModBlocks.TAXITE_PLANKS))
                        .group("wooden_trapdoors").save(output, "taxite_trapdoor");
                shelf(ModBlocks.TAXITE_SHELF, ModBlocks.PROTOTAXITE_LOG);
                signBuilder(ModItems.TAXITE_SIGN, Ingredient.of(ModBlocks.TAXITE_PLANKS))
                        .unlockedBy(getHasName(ModBlocks.TAXITE_PLANKS), has(ModBlocks.TAXITE_PLANKS))
                        .group("signs").save(output, "taxite_sign");
                hangingSignBuilder(ModItems.HANGING_TAXITE_SIGN, Ingredient.of(ModBlocks.PROTOTAXITE_LOG))
                        .unlockedBy(getHasName(ModBlocks.PROTOTAXITE_LOG), has(ModBlocks.PROTOTAXITE_LOG))
                        .group("hanging_signs").save(output, "hanging_taxite_sign");
                chestBoat(ModItems.TAXITE_CHEST_BOAT, ModItems.TAXITE_BOAT);
                woodenBoat(ModItems.TAXITE_BOAT, ModBlocks.TAXITE_PLANKS);
                shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.TAXITE_PLATFORM, 16)
                        .pattern("LLL")
                        .pattern("/ /")
                        .pattern("LLL")
                        .define('L', ModBlocks.PROTOTAXITE_LOG)
                        .define('/', Items.STICK)
                        .unlockedBy(getHasName(ModBlocks.TAXITE_PLATFORM), has(ModBlocks.TAXITE_PLATFORM))
                        .unlockedBy(getHasName(ModBlocks.PROTOTAXITE_LOG), has(ModBlocks.PROTOTAXITE_LOG))
                        .group("platform").save(output, "taxite_platform");

                shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.PALM_WOOD, 3)
                        .pattern("LL")
                        .pattern("LL")
                        .define('L', ModBlocks.PALM_LOG)
                        .unlockedBy(getHasName(ModBlocks.PALM_LOG), has(ModBlocks.PALM_LOG))
                        .unlockedBy(getHasName(ModBlocks.PALM_WOOD), has(ModBlocks.PALM_WOOD))
                        .group("wood").save(output, "palm_wood");
                shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.STRIPPED_PALM_WOOD, 3)
                        .pattern("LL")
                        .pattern("LL")
                        .define('L', ModBlocks.STRIPPED_PALM_LOG)
                        .unlockedBy(getHasName(ModBlocks.STRIPPED_PALM_LOG), has(ModBlocks.STRIPPED_PALM_LOG))
                        .unlockedBy(getHasName(ModBlocks.STRIPPED_PALM_WOOD), has(ModBlocks.STRIPPED_PALM_WOOD))
                        .group("wood").save(output, "stripped_palm_wood");
                shapeless(RecipeCategory.BUILDING_BLOCKS, ModBlocks.PALM_PLANKS, 4)
                        .requires(ModTags.Items.PALM_LOGS)
                        .unlockedBy(getHasName(ModBlocks.PALM_LOG), has(ModTags.Items.PALM_LOGS))
                        .group("planks").save(output, "palm_planks");
                stairBuilder(ModBlocks.PALM_STAIRS, Ingredient.of(ModBlocks.PALM_PLANKS))
                        .unlockedBy(getHasName(ModBlocks.PALM_PLANKS), has(ModBlocks.PALM_PLANKS))
                        .group("wooden_stairs").save(output, "palm_stairs");
                slabBuilder(RecipeCategory.BUILDING_BLOCKS, ModBlocks.PALM_SLAB, Ingredient.of(ModBlocks.PALM_PLANKS))
                        .unlockedBy(getHasName(ModBlocks.PALM_PLANKS), has(ModBlocks.PALM_PLANKS))
                        .group("wooden_slabs").save(output, "palm_slab");
                fenceBuilder(ModBlocks.PALM_FENCE, Ingredient.of(ModBlocks.PALM_PLANKS))
                        .unlockedBy(getHasName(ModBlocks.PALM_PLANKS), has(ModBlocks.PALM_PLANKS))
                        .group("wooden_fences").save(output, "palm_fence");
                fenceGateBuilder(ModBlocks.PALM_FENCE_GATE, Ingredient.of(ModBlocks.PALM_PLANKS))
                        .unlockedBy(getHasName(ModBlocks.PALM_PLANKS), has(ModBlocks.PALM_PLANKS))
                        .group("wooden_fence_gates").save(output, "palm_fence_gate");
                pressurePlateBuilder(RecipeCategory.REDSTONE, ModBlocks.PALM_PRESSURE_PLATE, Ingredient.of(ModBlocks.PALM_PLANKS))
                        .unlockedBy(getHasName(ModBlocks.PALM_PLANKS), has(ModBlocks.PALM_PLANKS))
                        .group("wooden_pressure_plates").save(output, "palm_pressure_plate");
                buttonBuilder(ModBlocks.PALM_BUTTON, Ingredient.of(ModBlocks.PALM_PLANKS))
                        .unlockedBy(getHasName(ModBlocks.PALM_PLANKS), has(ModBlocks.PALM_PLANKS))
                        .group("wooden_buttons").save(output, "palm_button");
                doorBuilder(ModBlocks.PALM_DOOR, Ingredient.of(ModBlocks.PALM_PLANKS))
                        .unlockedBy(getHasName(ModBlocks.PALM_PLANKS), has(ModBlocks.PALM_PLANKS))
                        .group("wooden_doors").save(output, "palm_door");
                trapdoorBuilder(ModBlocks.PALM_TRAPDOOR, Ingredient.of(ModBlocks.PALM_PLANKS))
                        .unlockedBy(getHasName(ModBlocks.PALM_PLANKS), has(ModBlocks.PALM_PLANKS))
                        .group("wooden_trapdoors").save(output, "palm_trapdoor");
                shelf(ModBlocks.PALM_SHELF, ModBlocks.STRIPPED_PALM_LOG);
                signBuilder(ModItems.PALM_SIGN, Ingredient.of(ModBlocks.PALM_PLANKS))
                        .unlockedBy(getHasName(ModBlocks.PALM_PLANKS), has(ModBlocks.PALM_PLANKS))
                        .group("signs").save(output, "palm_sign");
                hangingSignBuilder(ModItems.HANGING_PALM_SIGN, Ingredient.of(ModBlocks.STRIPPED_PALM_LOG))
                        .unlockedBy(getHasName(ModBlocks.STRIPPED_PALM_LOG), has(ModBlocks.STRIPPED_PALM_LOG))
                        .group("hanging_signs").save(output, "hanging_palm_sign");
                chestBoat(ModItems.PALM_CHEST_BOAT, ModItems.PALM_BOAT);
                woodenBoat(ModItems.PALM_BOAT, ModBlocks.PALM_PLANKS);
                shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.PALM_PLATFORM, 16)
                        .pattern("LLL")
                        .pattern("/ /")
                        .pattern("LLL")
                        .define('L', ModBlocks.PALM_LOG)
                        .define('/', Items.STICK)
                        .unlockedBy(getHasName(ModBlocks.PALM_PLATFORM), has(ModBlocks.PALM_PLATFORM))
                        .unlockedBy(getHasName(ModBlocks.PALM_LOG), has(ModBlocks.PALM_LOG))
                        .group("platform").save(output, "palm_platform");

                shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.TENEBRIS_PILEUS, 2)
                        .pattern("LL")
                        .pattern("LL")
                        .define('L', ModBlocks.TENEBRIS_LEAVES)
                        .unlockedBy(getHasName(ModBlocks.TENEBRIS_PILEUS), has(ModBlocks.TENEBRIS_PILEUS))
                        .unlockedBy(getHasName(ModBlocks.TENEBRIS_LEAVES), has(ModBlocks.TENEBRIS_LEAVES))
                        .save(output, "tenebris_pileus");
                shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.TENEBRIS_SAPLING, 2)
                        .pattern("S")
                        .pattern("L")
                        .define('S', Blocks.SHROOMLIGHT)
                        .define('L', ModBlocks.TENEBRIS_LEAVES)
                        .unlockedBy(getHasName(ModBlocks.TENEBRIS_LOG), has(ModBlocks.TENEBRIS_LOG))
                        .unlockedBy(getHasName(ModBlocks.TENEBRIS_SAPLING), has(ModBlocks.TENEBRIS_SAPLING))
                        .unlockedBy(getHasName(ModBlocks.TENEBRIS_LEAVES), has(ModBlocks.TENEBRIS_LEAVES))
                        .save(output, "tenebris_bud");
                shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.TENEBRIS_WOOD, 3)
                        .pattern("LL")
                        .pattern("LL")
                        .define('L', ModBlocks.TENEBRIS_LOG)
                        .unlockedBy(getHasName(ModBlocks.TENEBRIS_LOG), has(ModBlocks.TENEBRIS_LOG))
                        .unlockedBy(getHasName(ModBlocks.TENEBRIS_WOOD), has(ModBlocks.TENEBRIS_WOOD))
                        .group("wood").save(output, "tenebris_wood");
                shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.STRIPPED_TENEBRIS_WOOD, 3)
                        .pattern("LL")
                        .pattern("LL")
                        .define('L', ModBlocks.STRIPPED_TENEBRIS_LOG)
                        .unlockedBy(getHasName(ModBlocks.STRIPPED_TENEBRIS_LOG), has(ModBlocks.STRIPPED_TENEBRIS_LOG))
                        .unlockedBy(getHasName(ModBlocks.STRIPPED_TENEBRIS_WOOD), has(ModBlocks.STRIPPED_TENEBRIS_WOOD))
                        .group("wood").save(output, "stripped_tenebris_wood");
                shapeless(RecipeCategory.BUILDING_BLOCKS, ModBlocks.TENEBRIS_PLANKS, 4)
                        .requires(ModTags.Items.TENEBRIS_LOGS)
                        .unlockedBy(getHasName(ModBlocks.TENEBRIS_LOG), has(ModTags.Items.TENEBRIS_LOGS))
                        .group("planks").save(output, "tenebris_planks");
                stairBuilder(ModBlocks.TENEBRIS_STAIRS, Ingredient.of(ModBlocks.TENEBRIS_PLANKS))
                        .unlockedBy(getHasName(ModBlocks.TENEBRIS_PLANKS), has(ModBlocks.TENEBRIS_PLANKS))
                        .group("wooden_stairs").save(output, "tenebris_stairs");
                slabBuilder(RecipeCategory.BUILDING_BLOCKS, ModBlocks.TENEBRIS_SLAB, Ingredient.of(ModBlocks.TENEBRIS_PLANKS))
                        .unlockedBy(getHasName(ModBlocks.TENEBRIS_PLANKS), has(ModBlocks.TENEBRIS_PLANKS))
                        .group("wooden_slabs").save(output, "tenebris_slab");
                fenceBuilder(ModBlocks.TENEBRIS_FENCE, Ingredient.of(ModBlocks.TENEBRIS_PLANKS))
                        .unlockedBy(getHasName(ModBlocks.TENEBRIS_PLANKS), has(ModBlocks.TENEBRIS_PLANKS))
                        .group("wooden_fences").save(output, "tenebris_fence");
                fenceGateBuilder(ModBlocks.TENEBRIS_FENCE_GATE, Ingredient.of(ModBlocks.TENEBRIS_PLANKS))
                        .unlockedBy(getHasName(ModBlocks.TENEBRIS_PLANKS), has(ModBlocks.TENEBRIS_PLANKS))
                        .group("wooden_fence_gates").save(output, "tenebris_fence_gate");
                pressurePlateBuilder(RecipeCategory.REDSTONE, ModBlocks.TENEBRIS_PRESSURE_PLATE, Ingredient.of(ModBlocks.TENEBRIS_PLANKS))
                        .unlockedBy(getHasName(ModBlocks.TENEBRIS_PLANKS), has(ModBlocks.TENEBRIS_PLANKS))
                        .group("wooden_pressure_plates").save(output, "tenebris_pressure_plate");
                buttonBuilder(ModBlocks.TENEBRIS_BUTTON, Ingredient.of(ModBlocks.TENEBRIS_PLANKS))
                        .unlockedBy(getHasName(ModBlocks.TENEBRIS_PLANKS), has(ModBlocks.TENEBRIS_PLANKS))
                        .group("wooden_buttons").save(output, "tenebris_button");
                doorBuilder(ModBlocks.TENEBRIS_DOOR, Ingredient.of(ModBlocks.TENEBRIS_PLANKS))
                        .unlockedBy(getHasName(ModBlocks.TENEBRIS_PLANKS), has(ModBlocks.TENEBRIS_PLANKS))
                        .group("wooden_doors").save(output, "tenebris_door");
                trapdoorBuilder(ModBlocks.TENEBRIS_TRAPDOOR, Ingredient.of(ModBlocks.TENEBRIS_PLANKS))
                        .unlockedBy(getHasName(ModBlocks.TENEBRIS_PLANKS), has(ModBlocks.TENEBRIS_PLANKS))
                        .group("wooden_trapdoors").save(output, "tenebris_trapdoor");
                shelf(ModBlocks.TENEBRIS_SHELF, ModBlocks.STRIPPED_TENEBRIS_LOG);
                signBuilder(ModItems.TENEBRIS_SIGN, Ingredient.of(ModBlocks.TENEBRIS_PLANKS))
                        .unlockedBy(getHasName(ModBlocks.TENEBRIS_PLANKS), has(ModBlocks.TENEBRIS_PLANKS))
                        .group("signs").save(output, "tenebris_sign");
                hangingSignBuilder(ModItems.HANGING_TENEBRIS_SIGN, Ingredient.of(ModBlocks.STRIPPED_TENEBRIS_LOG))
                        .unlockedBy(getHasName(ModBlocks.STRIPPED_TENEBRIS_LOG), has(ModBlocks.STRIPPED_TENEBRIS_LOG))
                        .group("hanging_signs").save(output, "hanging_tenebris_sign");
            }

            public void oreSmoking(final List<ItemLike> smeltables, final RecipeCategory craftingCategory, final CookingBookCategory cookingCategory, final ItemLike result, final float experience, final int cookingTime, final String group) {
                this.oreCooking(SmokingRecipe::new, smeltables, craftingCategory, cookingCategory, result, experience, cookingTime, group, "_from_smoking");
            }
            public void campfireCooking(final ItemLike smeltable, final ItemLike result, final int cookingTime, final float experience, final String source) {
                this.simpleCookingRecipe(source, CampfireCookingRecipe::new, cookingTime, smeltable, result, experience);
            }
            public void campfireCooking(final List<ItemLike> smeltables, final ItemLike result, final int cookingTime, final float experience, final String source) {
                for (int i = 0; i < smeltables.size(); i++) {
                    ItemLike item = smeltables.get(i);
                    campfireCooking(item, result, cookingTime, experience, source + i);
                }
            }
            public void campfireCooking(final ItemLike smeltable, final ItemLike result, final int cookingTime, final String source) {
                this.simpleCookingRecipe(source, CampfireCookingRecipe::new, cookingTime, smeltable, result, 0.35f);
            }
            public void campfireCooking(final List<ItemLike> smeltables, final ItemLike result, final int cookingTime, final String source) {
                for (int i = 0; i < smeltables.size(); i++) {
                    ItemLike item = smeltables.get(i);
                    campfireCooking(item, result, cookingTime, source + i);
                }
            }
            public void campfireCooking(final ItemLike smeltable, final ItemLike result, final int cookingTime, final float experience) {
                this.simpleCookingRecipe("campfire_cooking", CampfireCookingRecipe::new, cookingTime, smeltable, result, experience);
            }
            public void campfireCooking(final List<ItemLike> smeltables, final ItemLike result, final int cookingTime, final float experience) {
                for (int i = 0; i < smeltables.size(); i++) {
                    ItemLike item = smeltables.get(i);
                    campfireCooking(item, result, cookingTime, experience, "campfire_cooking" + i);
                }
            }
            public void campfireCooking(final ItemLike smeltable, final ItemLike result, final int cookingTime) {
                this.simpleCookingRecipe("campfire_cooking", CampfireCookingRecipe::new, cookingTime, smeltable, result, 0.35f);
            }
            public void campfireCooking(final List<ItemLike> smeltables, final ItemLike result, final int cookingTime) {
                for (int i = 0; i < smeltables.size(); i++) {
                    ItemLike item = smeltables.get(i);
                    campfireCooking(item, result, cookingTime, "campfire_cooking" + i);
                }
            }
        };
    }

    @Override
    public String getName() {
        return "Recipes";
    }
}
