package com.smashingmods.alchemistry.common.block.machine;

import com.smashingmods.alchemylib.api.recipe.AbstractProcessingRecipe;
import net.minecraft.world.item.ItemStack;

/**
 * Machine helper class that provides common machine operation methods.
 * This helps reduce code duplication and improve modularity.
 */
public class MachineHelper {

    /**
     * Check if the output slot can accept the specified item
     *
     * @param outputSlot    output slot
     * @param outputItem    item to output
     * @param maxStackSize  maximum stack size of the item
     * @return true if it can accept, false otherwise
     */
    public static boolean canInsertOutput(ItemStack outputSlot, ItemStack outputItem, int maxStackSize) {
        return (ItemStack.isSameItemSameTags(outputSlot, outputItem) || outputSlot.isEmpty())
                && (outputSlot.getCount() + outputItem.getCount()) <= maxStackSize;
    }

    /**
     * Process recipe output
     *
     * @param outputHandler output handler
     * @param outputItem    item to output
     * @param slot          output slot index
     */
    public static void processOutput(com.smashingmods.alchemylib.api.storage.ProcessingSlotHandler outputHandler, 
                                   ItemStack outputItem, int slot) {
        outputHandler.setOrIncrement(slot, outputItem.copy());
    }

    /**
     * Compare two recipes for equality
     *
     * @param recipe1 first recipe
     * @param recipe2 second recipe
     * @return true if equal, false otherwise
     */
    public static boolean areRecipesEqual(AbstractProcessingRecipe recipe1, AbstractProcessingRecipe recipe2) {
        if (recipe1 == null || recipe2 == null) {
            return false;
        }
        return recipe1.equals(recipe2);
    }
}