package es.albertsanchez.testmod.datagen;

import es.albertsanchez.testmod.block.ModBlocks;
import es.albertsanchez.testmod.item.ModItems;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.block.Blocks;
import net.minecraft.data.recipe.RecipeExporter;
import net.minecraft.data.recipe.RecipeGenerator;
import net.minecraft.item.ItemConvertible;
import net.minecraft.item.Items;
import net.minecraft.recipe.RecipeSerializer;
import net.minecraft.recipe.book.RecipeCategory;
import net.minecraft.registry.RegistryWrapper;

import java.util.List;
import java.util.concurrent.CompletableFuture;

public class ModRecipeProvider extends FabricRecipeProvider {
    public ModRecipeProvider(FabricDataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected RecipeGenerator getRecipeGenerator(RegistryWrapper.WrapperLookup wrapperLookup, RecipeExporter recipeExporter) {
        return new RecipeGenerator(wrapperLookup, recipeExporter) {
            @Override
            public void generate() {

                //========== CRAFTING RECIPES ==========
                //Crafteo de Pink Garnet Block a Pink Garnet y viceversa (9 Pink Garnet = 1 Pink Garnet Block)
                offerReversibleCompactingRecipes(RecipeCategory.BUILDING_BLOCKS, ModItems.PINK_GARNET, RecipeCategory.DECORATIONS, ModBlocks.PINK_GARNET_BLOCK);

                //Crafteo de Bloque de Diamante con Diamantes y Pink Garnet
                createShaped(RecipeCategory.MISC, Blocks.DIAMOND_BLOCK)
                        .pattern("PDP")
                        .pattern("DDD")
                        .pattern("PDP")
                        .input('P', ModItems.PINK_GARNET)
                        .input('D', Items.DIAMOND)
                        .criterion(hasItem(ModItems.PINK_GARNET), conditionsFromItem(ModItems.PINK_GARNET))
                        .offerTo(exporter);

                //========== SMELTING RECIPES ==========
                List<ItemConvertible> PINK_GARNET_SMELTABLES = List.of(
                        ModItems.RAW_PINK_GARNET
                );

                //Items quemables en horno(Smelting) y blast furnace (Blasting) con su experiencia y tiempo de smelting
                offerSmelting(PINK_GARNET_SMELTABLES, RecipeCategory.MISC, ModItems.PINK_GARNET, 0.25f, 200, "pink_garnet");
                offerBlasting(PINK_GARNET_SMELTABLES, RecipeCategory.MISC, ModItems.PINK_GARNET, 0.25f, 100, "pink_garnet");
            }
        };
    }

    @Override
    public String getName() {
        return "";
    }
}
