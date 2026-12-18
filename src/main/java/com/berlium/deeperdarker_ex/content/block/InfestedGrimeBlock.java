package com.berlium.deeperdarker_ex.content.block;

import com.berlium.deeperdarker_ex.content.EXItems;
import com.berlium.deeperdarker_ex.util.CentipedeHelper;
import com.kyanite.deeperdarker.content.DDBlocks;
import com.kyanite.deeperdarker.content.DDEntities;
import com.kyanite.deeperdarker.content.DDItems;
import com.kyanite.deeperdarker.content.DDSounds;
import com.kyanite.deeperdarker.content.entities.SculkCentipede;
import com.kyanite.deeperdarker.util.DDTags;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.level.pathfinder.PathComputationType;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

// Sorry Got Lazy And Just Copied The Sniffer
// I need to make le blockstates SKULL EMOJI
public class InfestedGrimeBlock extends Block {
    protected static final VoxelShape SHAPE = Block.box(0.0, 0.0, 0.0, 16.0, 14.0, 16.0);

    public static final IntegerProperty HATCH = BlockStateProperties.HATCH;

    public InfestedGrimeBlock(Properties properties) {
        super(properties);
        this.registerDefaultState(this.stateDefinition.any().setValue(HATCH, 0));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(HATCH);
    }

    @Override
    public VoxelShape getCollisionShape(BlockState blockState, BlockGetter blockGetter, BlockPos blockPos, CollisionContext collisionContext) {
        return SHAPE;
    }

    @Override
    public VoxelShape getBlockSupportShape(BlockState blockState, BlockGetter blockGetter, BlockPos blockPos) {
        return Shapes.block();
    }

    @Override
    public VoxelShape getVisualShape(BlockState blockState, BlockGetter blockGetter, BlockPos blockPos, CollisionContext collisionContext) {
        return Shapes.block();
    }

    public int getHatchLevel(BlockState blockState) {
        return blockState.getValue(HATCH);
    }

    private boolean isReadyToHatch(BlockState blockState) {
        return this.getHatchLevel(blockState) == 2;
    }

    @Override
    public void tick(BlockState blockState, ServerLevel serverLevel, BlockPos blockPos, RandomSource randomSource) {
        if (!this.isReadyToHatch(blockState)) {
            ItemStack grime = new ItemStack(DDItems.GRIME_BALL.get());
            serverLevel.playSound(null, blockPos, SoundEvents.SCULK_BLOCK_BREAK, SoundSource.BLOCKS, 0.7F, 1.0F + randomSource.nextFloat() * 0.2F);
            serverLevel.playSound(null, blockPos, DDSounds.VASE_BREAK.get(), SoundSource.BLOCKS, 0.3F, 0.9F + randomSource.nextFloat() * 0.2F);
            serverLevel.addFreshEntity(new ItemEntity(serverLevel, blockPos.getX(), blockPos.getY(), blockPos.getZ(), grime));
            serverLevel.setBlock(blockPos, blockState.setValue(HATCH, this.getHatchLevel(blockState) + 1), 2);
        } else {
            serverLevel.playSound(null, blockPos, SoundEvents.SNIFFER_EGG_HATCH, SoundSource.BLOCKS, 0.7F, 0.9F + randomSource.nextFloat() * 0.2F);
            if (serverLevel.random.nextFloat() > 0.5f) {
                serverLevel.destroyBlock(blockPos, false);
            } else {
                serverLevel.setBlock(blockPos, DDBlocks.SCULK_GRIME.get().defaultBlockState(), 3);
            }
            SculkCentipede centipede = (SculkCentipede) DDEntities.SCULK_CENTIPEDE.get().create(serverLevel);
            if (centipede != null) {
                Vec3 vec3 = blockPos.getCenter();
                centipede.setBaby(true);
                ((CentipedeHelper) centipede).deeperdarker_ex$setAge(-24000);
                centipede.moveTo(vec3.x(), vec3.y(), vec3.z(), Mth.wrapDegrees(serverLevel.random.nextFloat() * 360.0F), 0.0F);
                serverLevel.addFreshEntity(centipede);
                ItemStack epitoke = new ItemStack(EXItems.SLIGHT_EPITOKE.get());
                int epitokeCount = serverLevel.random.nextInt(1, 3);
                for (int i = 0; i < epitokeCount; i++) {
                    serverLevel.addFreshEntity(new ItemEntity(serverLevel, blockPos.getX(), blockPos.getY(), blockPos.getZ(), epitoke));
                }
            }
        }
    }

    @Override
    public void onPlace(BlockState blockState, Level level, BlockPos blockPos, BlockState blockState2, boolean bl) {
        boolean bl2 = hatchBoost(level, blockPos);
        if (!level.isClientSide() && bl2) {
            level.levelEvent(3009, blockPos, 0);
        }

        int i = bl2 ? 8000 : 12000;
        int j = i / 3;
        level.gameEvent(GameEvent.BLOCK_PLACE, blockPos, GameEvent.Context.of(blockState));
        level.scheduleTick(blockPos, this, j + level.random.nextInt(300));
    }

    @Override
    public boolean isPathfindable(BlockState blockState, BlockGetter blockGetter, BlockPos blockPos, PathComputationType pathComputationType) {
        return false;
    }

    public static boolean hatchBoost(BlockGetter blockGetter, BlockPos blockPos) {
        return blockGetter.getBlockState(blockPos.below()).is(DDTags.Blocks.SCULK_REPLACEABLES);
    }
}
