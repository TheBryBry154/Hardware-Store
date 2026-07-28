package dev.whimsy.hardwarestore.index;

import com.tterrag.registrate.Registrate;
import com.tterrag.registrate.util.entry.BlockEntityEntry;
import dev.whimsy.hardwarestore.HardwareStore;
import dev.whimsy.hardwarestore.content.fluids.bucket.FiveGallonBucketBlockEntity;

public class HSBlockEntities {

    static Registrate REGISRATE = HardwareStore.registrate();

    public static final BlockEntityEntry<FiveGallonBucketBlockEntity> FIVE_GALLON_BUCKET =
            REGISRATE.blockEntity("five_gallon_bucket", FiveGallonBucketBlockEntity::new)
                    .register();

    public static void register() {}
}
