package com.bewitchment.block;

import net.minecraft.world.InteractionResult;
import java.util.function.BooleanSupplier;

/** Server mutation must succeed before inventory payment or rewards. */
public final class BlockInteractionCommit {
    public static InteractionResult apply(boolean eligible, boolean client, BooleanSupplier change, Runnable complete) {
        if (!eligible) return InteractionResult.PASS;
        if (client) return InteractionResult.SUCCESS;
        if (!change.getAsBoolean()) return InteractionResult.FAIL;
        complete.run();
        return InteractionResult.CONSUME;
    }
    private BlockInteractionCommit() {}
}
