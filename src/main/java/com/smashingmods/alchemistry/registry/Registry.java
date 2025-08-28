package com.smashingmods.alchemistry.registry;

import net.minecraftforge.eventbus.api.IEventBus;

public class Registry {
    public static void register(IEventBus eventBus) {
        BlockRegistry.register(eventBus);
        ItemRegistry.register(eventBus);
        MenuRegistry.register(eventBus);
        BlockEntityRegistry.register(eventBus);
        RecipeRegistry.register(eventBus);
        TabRegistry.register(eventBus);
        // Remove call to MachineRegistryHelper.registerMachines(eventBus)
    }
}