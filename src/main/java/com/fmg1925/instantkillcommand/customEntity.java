package com.fmg1925.instantkillcommand;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;

public class customEntity {
    public static void kill(Entity entity, ServerLevel _level) {
        entity.remove(Entity.RemovalReason.KILLED);
        //this.gameEvent(GameEvent.ENTITY_DIE);
    }
}
