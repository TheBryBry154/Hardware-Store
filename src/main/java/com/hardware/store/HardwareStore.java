package com.hardware.store;

import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

@Mod(HardwareStore.MODID)
public class HardwareStore {
    public static final String MODID = "hardwarestore";
    public static final String NAME = "Hardware Store";
    private static final Logger LOGGER = LogManager.getLogger("Hardware Store");

    public HardwareStore(FMLJavaModLoadingContext context) {
        IEventBus modEventBus = context.getModEventBus();

        LOGGER.info("The hardware store is open!");
        // mmmmmmm hardware
    }
}
