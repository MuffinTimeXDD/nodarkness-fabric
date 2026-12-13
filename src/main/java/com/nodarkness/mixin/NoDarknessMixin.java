package com.nodarkness.mixin;

import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(LivingEntity.class)
public abstract class NoDarknessMixin {
    // server side: wardens and sculk shriekers give darkness through addEffect
    @Inject(method = "addEffect(Lnet/minecraft/world/effect/MobEffectInstance;Lnet/minecraft/world/entity/Entity;)Z", at = @At("HEAD"), cancellable = true)
    private void nodarkness$add(MobEffectInstance effect, Entity source, CallbackInfoReturnable<Boolean> cir) {
        if ((Object) this instanceof Player && effect.is(MobEffects.DARKNESS)) cir.setReturnValue(false);
    }

    // client side: lets the mod work on servers that don't have it installed
    @Inject(method = "forceAddEffect", at = @At("HEAD"), cancellable = true)
    private void nodarkness$force(MobEffectInstance effect, Entity source, CallbackInfo ci) {
        if ((Object) this instanceof Player && effect.is(MobEffects.DARKNESS)) ci.cancel();
    }
}
