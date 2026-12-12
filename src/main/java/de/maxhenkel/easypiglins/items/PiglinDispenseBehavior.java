package de.maxhenkel.easypiglins.items;

import com.mojang.serialization.MapCodec;
import de.maxhenkel.easypiglins.datacomponents.PiglinData;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.dispenser.BlockSource;
import net.minecraft.core.dispenser.DispenseBehavior;
import net.minecraft.world.entity.monster.piglin.Piglin;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.DispenserBlock;

public class PiglinDispenseBehavior implements DispenseBehavior {

    public static final PiglinDispenseBehavior INSTANCE = new PiglinDispenseBehavior();
    public static final MapCodec<PiglinDispenseBehavior> MAP_CODEC = MapCodec.unit(INSTANCE);

    private PiglinDispenseBehavior() {
    }

    @Override
    public DispenseResult execute(BlockSource source, ItemStack dispensed) {
        Direction direction = source.state().getValue(DispenserBlock.FACING);
        BlockPos blockpos = source.pos().relative(direction);
        Level world = source.level();
        Piglin piglin = PiglinData.createPiglin(dispensed, world, false);
        piglin.snapTo(blockpos.getX() + 0.5D, blockpos.getY(), blockpos.getZ() + 0.5D, direction.toYRot(), 0F);
        world.addFreshEntity(piglin);
        dispensed.shrink(1);
        return DispenseResult.success(dispensed);
    }

    @Override
    public MapCodec<PiglinDispenseBehavior> codec() {
        return MAP_CODEC;
    }

}
