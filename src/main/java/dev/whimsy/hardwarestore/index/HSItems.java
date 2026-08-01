package dev.whimsy.hardwarestore.index;

import com.tterrag.registrate.Registrate;
import com.tterrag.registrate.util.entry.ItemEntry;
import dev.whimsy.hardwarestore.HardwareStore;
import dev.whimsy.hardwarestore.content.fluids.bucket.FiveGallonBucketItem;
import dev.whimsy.hardwarestore.content.nails.NailItem;

public class HSItems {

    static Registrate REGISTRATE = HardwareStore.registrate();

    public static final ItemEntry<FiveGallonBucketItem> FIVE_GALLON_BUCKET =
            REGISTRATE.item("five_gallon_bucket", FiveGallonBucketItem::new)
                    .properties(p -> p
                            .stacksTo(1)
                    )
                    .register();

//    public static final ItemEntry<NailItem> NAIL =
//            REGISTRATE.item("nail", NailItem::new)
//                    .properties(p -> p
//                            .stacksTo(64)
//                    )
//                    .defaultModel()
//                    .register();

    public static void register() {}
}
