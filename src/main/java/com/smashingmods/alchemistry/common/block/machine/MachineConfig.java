package com.smashingmods.alchemistry.common.block.machine;

import com.smashingmods.alchemistry.Config;

/**
 * Machine configuration class that centrally manages configuration parameters for all machines.
 * This makes it easier to maintain and modify machine configurations.
 */
public class MachineConfig {
    
    public static class AtomizerConfig {
        public static int getEnergyCapacity() {
            return Config.Common.atomizerEnergyCapacity.get();
        }
        
        public static int getEnergyPerTick() {
            return Config.Common.atomizerEnergyPerTick.get();
        }
        
        public static int getTicksPerOperation() {
            return Config.Common.atomizerTicksPerOperation.get();
        }
        
        public static int getFluidCapacity() {
            return Config.Common.atomizerFluidCapacity.get();
        }
    }
    
    public static class CompactorConfig {
        public static int getEnergyCapacity() {
            return Config.Common.compactorEnergyCapacity.get();
        }
        
        public static int getEnergyPerTick() {
            return Config.Common.compactorEnergyPerTick.get();
        }
        
        public static int getTicksPerOperation() {
            return Config.Common.compactorTicksPerOperation.get();
        }
    }
    
    public static class CombinerConfig {
        public static int getEnergyCapacity() {
            return Config.Common.combinerEnergyCapacity.get();
        }
        
        public static int getEnergyPerTick() {
            return Config.Common.combinerEnergyPerTick.get();
        }
        
        public static int getTicksPerOperation() {
            return Config.Common.combinerTicksPerOperation.get();
        }
    }
    
    public static class DissolverConfig {
        public static int getEnergyCapacity() {
            return Config.Common.dissolverEnergyCapacity.get();
        }
        
        public static int getEnergyPerTick() {
            return Config.Common.dissolverEnergyPerTick.get();
        }
        
        public static int getTicksPerOperation() {
            return Config.Common.dissolverTicksPerOperation.get();
        }
    }
    
    public static class LiquifierConfig {
        public static int getEnergyCapacity() {
            return Config.Common.liquifierEnergyCapacity.get();
        }
        
        public static int getEnergyPerTick() {
            return Config.Common.liquifierEnergyPerTick.get();
        }
        
        public static int getTicksPerOperation() {
            return Config.Common.liquifierTicksPerOperation.get();
        }
        
        public static int getFluidCapacity() {
            return Config.Common.liquifierFluidCapacity.get();
        }
    }
    
    public static class FissionConfig {
        public static int getEnergyCapacity() {
            return Config.Common.fissionEnergyCapacity.get();
        }
        
        public static int getEnergyPerTick() {
            return Config.Common.fissionEnergyPerTick.get();
        }
        
        public static int getTicksPerOperation() {
            return Config.Common.fissionTicksPerOperation.get();
        }
    }
    
    public static class FusionConfig {
        public static int getEnergyCapacity() {
            return Config.Common.fusionEnergyCapacity.get();
        }
        
        public static int getEnergyPerTick() {
            return Config.Common.fusionEnergyPerTick.get();
        }
        
        public static int getTicksPerOperation() {
            return Config.Common.fusionTicksPerOperation.get();
        }
    }
}