package com.fmg1925.instantkillcommand.mixin;

import com.fmg1925.instantkillcommand.customEntity;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.server.commands.KillCommand;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(KillCommand.class)
public class KillCommandMixin {
	@WrapOperation(method = "kill", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/Entity;kill(Lnet/minecraft/server/level/ServerLevel;)V"
	)
	)
	private static void customKill(Entity entity, ServerLevel level, Operation<Void> original) {
		customEntity.kill(entity, level);
	}
}