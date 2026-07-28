package dev.whimsy.hardwarestore;

import com.tterrag.registrate.Registrate;
import com.tterrag.registrate.util.entry.RegistryEntry;
import dev.whimsy.hardwarestore.index.HSBlockEntities;
import dev.whimsy.hardwarestore.index.HSBlocks;
import dev.whimsy.hardwarestore.index.HSItems;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

@Mod(HardwareStore.MODID)
public class HardwareStore {
    public static final String MODID = "hardwarestore";
    public static final String NAME = "Hardware Store";
    private static final Logger LOGGER = LogManager.getLogger("Aisle 15");

    private static final Registrate REGISTRATE = Registrate.create(MODID);

    private static final RegistryEntry<CreativeModeTab> defaultCreativeModeTab = REGISTRATE.object("hardware")
            .defaultCreativeTab(tab -> tab
                    .withBackgroundLocation(asResource("textures/gui/homedepot_inventory.png"))
                    .withLabelColor(0xFFFFF0)
                    .withTabsImage(asResource("textures/gui/homedepot_tabs.png"))
            )
            .register();

    public HardwareStore(FMLJavaModLoadingContext context) {
        IEventBus modEventBus = context.getModEventBus();

        HSBlockEntities.register();
        HSBlocks.register();
        HSItems.register();

        LOGGER.info("The hardware store is open!");
    }

    public static ResourceLocation asResource(String path) {
        return ResourceLocation.fromNamespaceAndPath(MODID, path);
    }

    public static Registrate registrate() {
        return REGISTRATE;
    }

    public static RegistryEntry<CreativeModeTab> getDefaultCreativeModeTab() {
        return defaultCreativeModeTab;
    }
}
