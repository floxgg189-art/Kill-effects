package de.bauloo.killfx.mixin;
import de.bauloo.killfx.FxParticles;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.damage.DamageSource;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
@Mixin(LivingEntity.class)
abstract class LivingEntityMixin {
    @Inject(method="onDeath",at=@At("TAIL"))
    private void bauloo$onDeath(DamageSource source,CallbackInfo ci) { MinecraftClient client=MinecraftClient.getInstance(); if(client.player==null||client.world==null||source.getAttacker()!=client.player)return; LivingEntity victim=(LivingEntity)(Object)this; FxParticles.spawn(client,victim.getX(),victim.getY(),victim.getZ()); }
}
