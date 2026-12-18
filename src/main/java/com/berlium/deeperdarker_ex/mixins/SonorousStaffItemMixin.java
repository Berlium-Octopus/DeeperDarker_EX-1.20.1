package com.berlium.deeperdarker_ex.mixins;

import com.kyanite.deeperdarker.content.DDBlocks;
import com.kyanite.deeperdarker.content.items.SonorousStaffItem;
import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(SonorousStaffItem.class)
public abstract class SonorousStaffItemMixin {

    @Inject(method = "releaseUsing", at = @At("TAIL"))
    public void deeperdarker_ex$releaseUsing(ItemStack pStack, Level pLevel, LivingEntity pLivingEntity, int pTimeCharged, CallbackInfo ci) {
        if (!(pLivingEntity instanceof Player player)) return;
        if (pLevel.isClientSide()) return;

        int timeUsed = ((SonorousStaffItem)(Object)this).getUseDuration(pStack) - pTimeCharged;
        int range = (int) Math.min(40, Math.round(3 * Math.log(timeUsed + 1)));

        Vec3 eyePos = player.getEyePosition();
        Vec3 facing = player.getForward();

        BlockHitResult hitResult = pLevel.clip(new ClipContext(
                eyePos,
                eyePos.add(facing.scale(range)),
                ClipContext.Block.COLLIDER,
                ClipContext.Fluid.NONE,
                player
        ));
        BlockPos targetPos = hitResult.getBlockPos();
        BlockState targetState = pLevel.getBlockState(targetPos);
        if (targetState.is(Blocks.REINFORCED_DEEPSLATE)) {
            BlockPos portalPos = targetPos.relative(hitResult.getDirection());
            if (DDBlocks.OTHERSIDE_PORTAL.get().spawnPortal(pLevel, portalPos)) {
                pLevel.playSound(null, portalPos, SoundEvents.FIRE_EXTINGUISH, SoundSource.BLOCKS, 4.0F, 0.6F);
            }
        }
    }
}