package com.berlium.deeperdarker_ex.content.item;

import com.berlium.deeperdarker_ex.content.entity.projectile.ThrownEpitoke;
import com.kyanite.deeperdarker.content.DDSounds;
import net.minecraft.sounds.SoundSource;
import net.minecraft.stats.Stats;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.NotNull;

public class EpitokeItem extends Item {
    public EpitokeItem(Properties properties) {
        super(properties);
    }

    @Override
    public @NotNull InteractionResultHolder<ItemStack> use(Level level, Player player, @NotNull InteractionHand interactionHand) {
        ItemStack itemStack = player.getItemInHand(interactionHand);

        if (!player.isShiftKeyDown()) {
            return InteractionResultHolder.pass(itemStack);
        }
        level.playSound(
                null,
                player.getX(),
                player.getY(),
                player.getZ(),
                DDSounds.LEECH_HURT.get(),
                SoundSource.PLAYERS,
                0.3F,
                0.8F / (level.getRandom().nextFloat() * 1F + 0.8F)
        );

        level.playSound(
                null,
                player.getX(),
                player.getY(),
                player.getZ(),
                DDSounds.VASE_HIT.get(),
                SoundSource.PLAYERS,
                2F,
                1.8F / (level.getRandom().nextFloat() * 2F + 0.8F)
        );
        if (!level.isClientSide) {
            ThrownEpitoke thrownEpitoke = new ThrownEpitoke(level, player);
            thrownEpitoke.setItem(itemStack);
            thrownEpitoke.shootFromRotation(player, player.getXRot(), player.getYRot(), 0.0F, 1.5F, 1.0F);
            level.addFreshEntity(thrownEpitoke);
        }

        player.awardStat(Stats.ITEM_USED.get(this));
        if (!player.getAbilities().instabuild) {
            itemStack.shrink(1);
        }

        return InteractionResultHolder.sidedSuccess(itemStack, level.isClientSide());
    }
}
