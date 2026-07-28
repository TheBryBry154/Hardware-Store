package dev.whimsy.hardwarestore.index;

import com.tterrag.registrate.Registrate;
import com.tterrag.registrate.util.entry.ItemEntry;
import dev.whimsy.hardwarestore.HardwareStore;
import dev.whimsy.hardwarestore.content.fluids.bucket.FiveGallonBucketItem;

public class HSItems {

    static Registrate REGISTRATE = HardwareStore.registrate();

    public static final ItemEntry<FiveGallonBucketItem> FIVE_B_BUCKET =
            REGISTRATE.item("five_gallon_bucket", FiveGallonBucketItem::new)
                    .register();

    public static void register() {}
}
