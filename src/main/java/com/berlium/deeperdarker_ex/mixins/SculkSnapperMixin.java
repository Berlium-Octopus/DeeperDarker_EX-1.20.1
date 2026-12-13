package com.berlium.deeperdarker_ex.mixins;

import com.berlium.deeperdarker_ex.content.EXItems;
import com.kyanite.deeperdarker.content.DDItems;
import com.kyanite.deeperdarker.content.DDSounds;
import com.kyanite.deeperdarker.content.entities.SculkSnapper;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.TamableAnimal;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.EnchantedBookItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentInstance;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.SculkSpreader;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraftforge.registries.ForgeRegistries;
import org.jetbrains.annotations.NotNull;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.ArrayList;
import java.util.List;

@Mixin(SculkSnapper.class)
public abstract class SculkSnapperMixin extends TamableAnimal {
    @Unique
    private int deeperdarker_ex$digesttime;
    @Unique
    private int deeperdarker_ex$enchantboost;

    @Unique
    private SculkSpreader deeperdarker_ex$spreader = SculkSpreader.createLevelSpreader();

    @Override
    public void readAdditionalSaveData(@NotNull CompoundTag compoundTag) {
        super.readAdditionalSaveData(compoundTag);
        this.deeperdarker_ex$digesttime = compoundTag.getInt("DigestTime");
        this.deeperdarker_ex$enchantboost = compoundTag.getInt("EnchantBoost");
    }

    @Override
    public void addAdditionalSaveData(@NotNull CompoundTag compoundTag) {
        super.addAdditionalSaveData(compoundTag);
        compoundTag.putInt("DigestTime", this.deeperdarker_ex$digesttime);
        compoundTag.putInt("EnchantBoost", this.deeperdarker_ex$enchantboost);
    }

    protected SculkSnapperMixin(EntityType<? extends TamableAnimal> p_21803_, Level p_21804_) {
        super(p_21803_, p_21804_);
    }

    // IDK Man
    @ModifyReturnValue(method = "isFood", at = @At("RETURN"))
    private boolean deeperdarker_ex$isFood(boolean original, ItemStack pStack) {
        Item item = pStack.getItem();
        if (!item.isEdible()) return false;
        //noinspection deprecation
        return item.getFoodProperties().isMeat();
    }

    @Unique
    @ModifyExpressionValue(method = "tick", at = @At(value = "INVOKE", target = "Lnet/minecraft/util/RandomSource;nextFloat()F", ordinal = 0))
    private float deeperdarker_ex$DDBookAnnihilator(float original) {
        return 1.0F;
    }

    // AMI uses Tail... soo
    @Inject(method = "tick", at = @At("TAIL"))
    private void deeperdarker_ex$tick(CallbackInfo ci) {
        if (this.level().isClientSide) return;
        ServerLevel server = (ServerLevel) this.level();

        for (int i = 0; i < 4 * Math.max(1, this.deeperdarker_ex$enchantboost); i++) {
            this.deeperdarker_ex$spreader.updateCursors(server, this.blockPosition(), this.random, true);
        }

        if (this.deeperdarker_ex$digesttime <= 0) return;

        server.sendParticles(ParticleTypes.SCULK_SOUL, this.getX(), this.getY(0.5), this.getZ(), 2, 0.25, 0.25, 0.25, 0.05);

        if (--this.deeperdarker_ex$digesttime > 0) return;

        List<Enchantment> enchantments = new ArrayList<>();
        boolean treasureValidator = this.deeperdarker_ex$enchantboost == 3;
        ForgeRegistries.ENCHANTMENTS.forEach(enchant -> {
            if (enchant.isTreasureOnly() && !treasureValidator) return;
            enchantments.add(enchant);
        });

        if (enchantments.isEmpty()) return;

        this.playSound(SoundEvents.ARROW_HIT_PLAYER, 0.8F, 1.0F);
        Enchantment enchantment = enchantments.get(this.random.nextInt(enchantments.size()));
        int levelLimit = Math.max(2, (enchantment.getMaxLevel() - 2) + this.deeperdarker_ex$enchantboost);
        int level = this.random.nextInt(1, levelLimit);
        ItemStack book = EnchantedBookItem.createForEnchantment(new EnchantmentInstance(enchantment, level));
        this.level().addFreshEntity(new ItemEntity(this.level(), this.blockPosition().getX(), this.blockPosition().getY(), this.blockPosition().getZ(), book));
        server.sendParticles(ParticleTypes.ENCHANT, this.getX(), this.getY(0.5), this.getZ(), 30, 0.25, 0.25, 0.25, 1.0);
        this.deeperdarker_ex$enchantboost = Math.max(0, this.deeperdarker_ex$enchantboost - 1);
    }

    // Taken From Wolves Awoooooo
    @SuppressWarnings("deprecation")
    @Inject(method = "mobInteract", at = @At("HEAD"), cancellable = true)
    private void deeperdarker_ex$mobInteract(Player pPlayer, InteractionHand pHand, CallbackInfoReturnable<InteractionResult> cir) {
        ItemStack stack = pPlayer.getItemInHand(pHand);
        boolean client = this.level().isClientSide;

        if (stack.is(EXItems.SLIGHT_EPITOKE.get()) && !this.isTame()) {
            if (!pPlayer.getAbilities().instabuild) {
                stack.shrink(1);
            }
            if (!client) {
                if (this.random.nextInt(4) == 0) {
                    this.tame(pPlayer);
                    this.navigation.stop();
                    this.setTarget(null);
                    this.setOrderedToSit(true);
                    this.level().broadcastEntityEvent(this, (byte) 7);
                } else {
                    this.level().broadcastEntityEvent(this, (byte) 6);
                }
            }
            cir.setReturnValue(InteractionResult.sidedSuccess(client));
            return;
        }

        if (!this.isTame() || pPlayer.isShiftKeyDown()) return;

        boolean food = this.isFood(stack) && this.getHealth() < this.getMaxHealth();
        boolean crystal = stack.is(DDItems.SOUL_CRYSTAL.get());
        boolean book = stack.is(Items.ENCHANTED_BOOK);
        if (!food && !crystal && !book) return;

        cir.setReturnValue(InteractionResult.sidedSuccess(client));
        if (client) return;
        ServerLevel server = (ServerLevel) this.level();

        if (food) {
            int nutrition = stack.getItem().getFoodProperties().getNutrition();
            this.usePlayerItem(pPlayer, pHand, stack);
            this.heal(nutrition);
            this.playSound(SoundEvents.GENERIC_EAT, 0.4F, 0.9F);
            this.gameEvent(GameEvent.EAT, this);
            return;
        }

        if (crystal) {
            if (this.deeperdarker_ex$enchantboost >= 3) return;
            if (!pPlayer.getAbilities().instabuild) {
                stack.shrink(1);
            }
            this.deeperdarker_ex$enchantboost++;
            this.playSound(DDSounds.PORTAL_GROAN.get(), 0.8F, 1.0F);
            server.sendParticles(ParticleTypes.SOUL_FIRE_FLAME, this.getX(), this.getY(0.5), this.getZ(), 15, 0.25, 0.25, 0.25, 0.1);
            return;
        }

        if (this.deeperdarker_ex$digesttime > 0) return;

        if (!pPlayer.getAbilities().instabuild) {
            stack.shrink(1);
        }
        server.sendParticles(ParticleTypes.HAPPY_VILLAGER, this.getX(), this.getY(0.5), this.getZ(), 8, 0.4, 0.4, 0.4, 0.1);
        this.playSound(SoundEvents.GENERIC_EAT, 1.0F, 1.0F);
        this.deeperdarker_ex$digesttime = 600 / Math.max(1, this.deeperdarker_ex$enchantboost);

        if (this.deeperdarker_ex$enchantboost > 0) {
            this.playSound(SoundEvents.SCULK_CATALYST_BLOOM, 0.8F, 1.0F);
            server.sendParticles(ParticleTypes.SCULK_CHARGE_POP, this.getX(), this.getY(0.5), this.getZ(), 2, 0.25, 0.25, 0.25, 0.1);

            // Attempt to make it spawn sculk everywhere?
            if (this.deeperdarker_ex$spreader.getCursors().isEmpty()) {
                this.deeperdarker_ex$spreader = SculkSpreader.createLevelSpreader();
            }
            BlockPos blockpos = this.blockPosition();
            for (int i = 0; i < 2 * this.deeperdarker_ex$enchantboost; i++) {
                this.deeperdarker_ex$spreader.addCursors(blockpos, 4);
            }
        }
    }
}
