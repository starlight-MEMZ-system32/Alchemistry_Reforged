package com.smashingmods.alchemistry.common.block.machine;

import com.smashingmods.alchemistry.registry.BlockRegistry;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;

/**
 * Machine registry helper class that simplifies the machine registration process and provides a unified registration interface.
 * This helps maintain and extend the machine registration system.
 */
public class MachineRegistryHelper {
    
    /**
     * Register all machines
     *
     * @param eventBus event bus
     */
    public static void registerMachines(IEventBus eventBus) {
        // Machines are registered in BlockRegistry, so we don't need to do anything here
    }
    
    /**
     * Get machine registry
     *
     * @return machine registry
     */
    public static DeferredRegister<Block> getMachineRegistry() {
        // Return the main block registry where machines are actually registered
        return BlockRegistry.BLOCKS;
    }
}