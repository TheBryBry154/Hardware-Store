package dev.whimsy.hardwarestore.content.nails;

import dev.whimsy.hardwarestore.internal.utilities.FixedConstraintUtils;
import net.minecraft.ChatFormatting;
import net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.ClipContext;
import net.minecraftforge.client.extensions.common.IClientItemExtensions;
import org.valkyrienskies.core.api.ships.ServerShip;
import org.valkyrienskies.mod.common.assembly.ShipAssembler;

import java.util.HashMap;
import java.util.Set;
import java.util.function.Consumer;

import static dev.whimsy.hardwarestore.content.nails.Nail.nails;

public class NailItem extends BlockItem {


  public static HashMap<BlockPos,BlockPos> posMap= new HashMap<>();
  public static Direction coolDirection;
  public static BlockPos blockToBeNailedTo;
    public NailItem(NailBlock pBlock, Properties pProperties) { super(pBlock, pProperties); }


    @Override
    public InteractionResult useOn(UseOnContext context) {


        BlockPos clickedPos = context.getClickedPos();
        coolDirection = context.getClickedFace();
        BlockPos nextPos = clickedPos.relative(coolDirection, 1);
        blockToBeNailedTo = clickedPos;
        Nail nail = Nail.grabThatNailOerThereSonny(clickedPos);

        if ( nail == null) {
            nail = Nail.newNail(0.0, coolDirection, clickedPos);
        }
        posMap.put(nextPos,clickedPos);

        if (Nail.grabThatNailOerThereSonny(clickedPos) != null && context.getPlayer().isShiftKeyDown()){
            if (nail.rotation + 7.5 > 360){nail.rotation = 0.0;}

            nail.rotation += 7.5;
            context.getPlayer().displayClientMessage(Component.literal("Rotation set to " + nail.rotation + " degrees").withStyle(ChatFormatting.GREEN), true);
            return InteractionResult.PASS;
        }

        super.useOn(context);
        if (context.getLevel() instanceof ServerLevel serverLevel) {

            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            ServerShip ship = ShipAssembler.assembleToShip(serverLevel, Set.of(nextPos), 1);
            FixedConstraintUtils.createFixedConstraint(serverLevel, clickedPos, ship, nail);
        }



        return InteractionResult.PASS;
    }

//    @Override
//    public InteractionResult place(BlockPlaceContext context) {
//
//
//        BlockPos clickedPos = context.getClickedPos();
//        coolDirection = context.getClickedFace();
//        BlockPos nextPos = clickedPos.relative(coolDirection, 1);
//        blockToBeNailedTo = clickedPos;
//        Nail nail = Nail.grabThatNailOerThereSonny(clickedPos);
//
//        if ( nail == null) {
//            nail = Nail.newNail(0.0, coolDirection, clickedPos);
//        }
//        posMap.put(nextPos,clickedPos);
//
//        if (Nail.grabThatNailOerThereSonny(clickedPos) != null && context.getPlayer().isShiftKeyDown()){
//            if (nail.rotation + 7.5 > 360){nail.rotation = 0.0;}
//
//            nail.rotation += 7.5;
//            context.getPlayer().displayClientMessage(Component.literal("Rotation set to " + nail.rotation + " degrees").withStyle(ChatFormatting.GREEN), true);
//            return InteractionResult.PASS;
//        }
//
//        super.place(context);
//            if (context.getLevel() instanceof ServerLevel serverLevel) {
//
//                try {
//                    Thread.sleep(1000);
//                } catch (InterruptedException e) {
//                    throw new RuntimeException(e);
//                }
//                ServerShip ship = ShipAssembler.assembleToShip(serverLevel, Set.of(nextPos), 1);
//                FixedConstraintUtils.createFixedConstraint(serverLevel, clickedPos, ship, nail);
//            }
//
//
//
//        return InteractionResult.PASS;
//    }

    public Nail getNail(Integer id) {
        return nails.get(id);
    }


        }

