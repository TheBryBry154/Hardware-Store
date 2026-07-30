package dev.whimsy.hardwarestore.events;

import dev.whimsy.hardwarestore.HardwareStore;
import dev.whimsy.hardwarestore.content.nails.Nail;
import dev.whimsy.hardwarestore.content.nails.NailItem;
import dev.whimsy.hardwarestore.internal.utilities.FixedConstraintUtils;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.Level;
import net.minecraftforge.event.level.BlockEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import org.valkyrienskies.core.api.ships.ServerShip;
import org.valkyrienskies.mod.common.assembly.ShipAssembler;

import java.util.Set;

@Mod.EventBusSubscriber(modid = HardwareStore.MOD_ID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public class CommonEvents {

    @SubscribeEvent
    public static void onPlayerPlaceBlock(BlockEvent.EntityPlaceEvent event) throws InterruptedException {

        Level level = event.getEntity().level();

        BlockPos blockToBePhysd = event.getPos();                          //the yapper that becomes a ship / gets constrained to other block
        BlockPos blockToBeNailedTo = NailItem.posMap.get(blockToBePhysd);  // the yapper that is/isnt a ship and gets the other block nailed to it
        Nail nail = Nail.grabThatNailOerThereSonny(blockToBeNailedTo);     // certified nail lovers

        NailItem.posMap.remove(blockToBePhysd);

        if (blockToBeNailedTo != null) {
            if (level instanceof ServerLevel serverLevel) {

                ServerShip ship = ShipAssembler.assembleToShip(serverLevel, Set.of(blockToBePhysd), 1);
                FixedConstraintUtils.createFixedConstraint(serverLevel, blockToBeNailedTo, ship, nail);
            }

        }
    }

}
