package icu.suc.kkw557.realinvisibilitysulfurcube.fabric;

import icu.suc.kkw557.realinvisibility.common.Setting;
import icu.suc.kkw557.realinvisibility.fabric.RealInvisibilityEvents;
import net.fabricmc.api.ModInitializer;
import net.minecraft.world.entity.EntityTypes;

public final class Main implements ModInitializer {
    @Override
    public void onInitialize() {
        RealInvisibilityEvents.ALLOW.register((player, entityId, setting) -> {
            if (setting != Setting.BODY) return true;
            var entity = player.level().getEntity(entityId);
            if (entity == null) return true;
            return !entity.is(EntityTypes.SULFUR_CUBE);
        });
    }
}
