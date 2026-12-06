package com.Bluerob369.mobsscale.mixin.client;

import com.Bluerob369.mobsscale.client.EntityScaleManager;
import net.minecraft.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Entity.class)
public class EntityMixin {

    @Inject(method = "tick", at = @At("HEAD"), cancellable = true)
    private void mobsscale_skipAnimation(CallbackInfo ci) {
        Entity self = (Entity) (Object) this;
        // Don't skip the player or nearby entities
        if (self.isPlayer()) return;
        double dist = self.squaredDistanceTo(self.level().player);
        if (dist < 256.0) return; // within 16 blocks = full detail

        if (!EntityScaleManager.INSTANCE.shouldAnimate()) {
            ci.cancel();
        }
    }
}   