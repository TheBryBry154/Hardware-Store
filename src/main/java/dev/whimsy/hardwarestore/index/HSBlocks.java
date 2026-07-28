package dev.whimsy.hardwarestore.index;

import com.tterrag.registrate.Registrate;
import com.tterrag.registrate.util.entry.BlockEntry;
import dev.whimsy.hardwarestore.HardwareStore;
import dev.whimsy.hardwarestore.content.fluids.bucket.FiveGallonBucketBlock;

public class HSBlocks {

    static Registrate REGISTRATE = HardwareStore.registrate();

    public static final BlockEntry<FiveGallonBucketBlock> FIVE_GALLON_BUCKET =
            REGISTRATE.block("five_gallon_bucket", FiveGallonBucketBlock::new)
                    .register();

    public static void register() {}
}
