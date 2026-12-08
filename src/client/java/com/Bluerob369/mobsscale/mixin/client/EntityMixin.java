package com.Bluerob369.mobsscale.mixin.client;

import com.Bluerob369.mobsscale.client.EntityScaleManager;
import com.Bluerob369.mobsscale.client.MobsScaleConfig;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.boss.enderdragon.EnderDragon;
import net.minecraft.world.entity.boss.wither.WitherBoss;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Entity.class)
public abstract class EntityMixin {

    @Inject(method = "tick", at = @At("HEAD"), cancellable = true)
    private void mobsscale_skipAnimation(CallbackInfo ci) {
        if (!MobsScaleConfig.enabled) return;

        Entity self = (Entity) (Object) this;

        // Only affect the client world, never the integrated server
        if (!self.level().isClientSide()) return;

        // Never skip players
        if (self instanceof Player) return;

        // Boss exemptions
        if (MobsScaleConfig.exemptEnderDragon && self instanceof EnderDragon) return;
        if (MobsScaleConfig.exemptSingleWither && self instanceof WitherBoss) {
            int withers = self.level()
                    .getEntitiesOfClass(WitherBoss.class, self.getBoundingBox().inflate(128.0))
                    .size();
            if (withers <= 1) return;
        }

        // Full detail when a player is close
        if (self.level().getNearestPlayer(self, MobsScaleConfig.fullDetailDistance) != null) return;

        if (!EntityScaleManager.INSTANCE.shouldAnimate()) {
            ci.cancel();
        }
    }
}
