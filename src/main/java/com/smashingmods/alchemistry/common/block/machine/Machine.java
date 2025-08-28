package com.smashingmods.alchemistry.common.block.machine;

import com.smashingmods.alchemylib.api.recipe.AbstractProcessingRecipe;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.AbstractContainerMenu;

import javax.annotation.Nullable;
import java.util.LinkedList;

/**
 * Generic machine interface that defines methods all machines should implement.
 * This helps create a more modular code structure that is easier to maintain and extend.
 */
public interface Machine {

    /**
     * Check if the current recipe can be processed
     *
     * @return true if it can be processed, false otherwise
     */
    boolean canProcessRecipe();

    /**
     * Process the current recipe
     */
    void processRecipe();

    /**
     * Set the current recipe
     *
     * @param pRecipe the recipe to set
     * @param <R>     recipe type
     */
    <R extends AbstractProcessingRecipe> void setRecipe(@Nullable R pRecipe);

    /**
     * Get the current recipe
     *
     * @param <R> recipe type
     * @return current recipe
     */
    <R extends AbstractProcessingRecipe> R getRecipe();

    /**
     * Get all available recipes
     *
     * @param <R> recipe type
     * @return list of available recipes
     */
    <R extends AbstractProcessingRecipe> LinkedList<R> getAllRecipes();

    /**
     * Get recipe ID
     *
     * @return recipe ID
     */
    ResourceLocation getRecipeId();

    /**
     * Create menu
     *
     * @param pContainerId container ID
     * @param pInventory   player inventory
     * @param pPlayer      player
     * @return menu instance
     */
    @Nullable
    AbstractContainerMenu createMenu(int pContainerId, Inventory pInventory, net.minecraft.world.entity.player.Player pPlayer);
}