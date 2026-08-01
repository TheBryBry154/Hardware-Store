package dev.whimsy.hardwarestore.content.nails;

import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import org.jetbrains.annotations.NotNull;

public class NailBlock extends Block {

    public NailBlock(Properties pProperties) { super(pProperties); }





    @Override
    @SuppressWarnings("deprecation")
    public @NotNull InteractionResult use(@NotNull BlockState state, @NotNull Level level, @NotNull BlockPos theNailBlockPos, @NotNull Player player, @NotNull InteractionHand hand, @NotNull BlockHitResult hit) {

        BlockPos notTheNailBlockPos = hit.getBlockPos();
        Direction directionOfMalnourishment = hit.getDirection();

        Nail nail = Nail.newNail(0.0, directionOfMalnourishment, notTheNailBlockPos);

        if ( player.isShiftKeyDown()){
            if (nail.rotation + 7.5 > 360){nail.rotation = 0.0;}

            nail.rotation += 7.5;
            player.displayClientMessage(Component.literal("Rotation set to " + nail.rotation + " degrees").withStyle(ChatFormatting.GREEN), true);

        }

        return super.use(state, level, theNailBlockPos, player, hand, hit);
    }


    @Override
    @SuppressWarnings("deprecation")
    public boolean canBeReplaced(BlockState pState, BlockPlaceContext pUseContext) {
        return true;
    }
}
