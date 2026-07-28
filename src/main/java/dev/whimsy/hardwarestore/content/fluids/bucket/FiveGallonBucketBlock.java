package dev.whimsy.hardwarestore.content.fluids.bucket;

import dev.whimsy.hardwarestore.internal.IBE;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntityType;

public class FiveGallonBucketBlock extends Block implements IBE<FiveGallonBucketBlockEntity> {
    public FiveGallonBucketBlock(Properties properties) {
        super(properties);
    }

    @Override
    public Class<FiveGallonBucketBlockEntity> getBlockEntityClass() {
        return FiveGallonBucketBlockEntity.class;
    }

    @Override
    public BlockEntityType<? extends FiveGallonBucketBlockEntity> getBlockEntityType() {
        return null;
    }
}
