package com.berlium.deeperdarker_ex.util;

import com.kyanite.deeperdarker.content.entities.SculkCentipede;
import net.minecraft.server.level.ServerPlayer;

// Duck?? Duck?? Goose!!
public interface CentipedeHelper {
        int deeperdarker_ex$getAge();
        void deeperdarker_ex$setAge(int age);
        boolean deeperdarker_ex$isInLove();
        void deeperdarker_ex$resetLove();
        boolean deeperdarker_ex$canMate(SculkCentipede sculkcentipede);
        void deeperdarker_ex$beatUpBreeder();
        boolean deeperdarker_ex$hasEgg();
        void deeperdarker_ex$setHasEgg(boolean bl);
        ServerPlayer deeperdarker_ex$getLoveCause();
        void deeperdarker_ex$setLoveCause(ServerPlayer player);
    }

