//? if fabric && >=26.1 {
package com.yori3o.yo_bombs.fabric;

import com.yori3o.yo_bombs.common.init.EntityRegistry;
import net.fabricmc.api.ClientModInitializer;
//? if <26.4 {
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
//? }
import net.minecraft.client.renderer.entity.ThrownItemRenderer;

public final class YoBombsFabricClient implements ClientModInitializer {
    private static <T extends net.minecraft.world.entity.Entity> void register(
            net.minecraft.world.entity.EntityType<T> type,
            net.minecraft.client.renderer.entity.EntityRendererProvider<T> factory) {
        //? if >=26.4 {
        /*net.minecraft.core.Registry.register(
            net.minecraft.client.core.registries.BuiltInClientRegistries.ENTITY_RENDERER,
            net.minecraft.core.registries.BuiltInRegistries.ENTITY_TYPE.getKey(type), factory);
        *///? } else {
        EntityRendererRegistry.register(type, factory);
        //? }
    }

    @Override
    public void onInitializeClient() {
        register(EntityRegistry.BOMB.get(), ThrownItemRenderer::new);
        register(EntityRegistry.GRENADE.get(), ThrownItemRenderer::new);
        register(EntityRegistry.DYNAMITE.get(), ThrownItemRenderer::new);
        register(EntityRegistry.STICKY_BOMB.get(), ThrownItemRenderer::new);
        register(EntityRegistry.STICKY_GRENADE.get(), ThrownItemRenderer::new);
        register(EntityRegistry.STICKY_DYNAMITE.get(), ThrownItemRenderer::new);
    }
}

//? } else if fabric {
//package com.yori3o.yo_bombs.fabric;
//
//import com.yori3o.yo_bombs.common.init.EntityRegistry;
//import net.fabricmc.api.ClientModInitializer;
//import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
//import net.minecraft.client.renderer.entity.ThrownItemRenderer;
//
//public final class YoBombsFabricClient implements ClientModInitializer {
//    @Override
//    public void onInitializeClient() {
//        EntityRendererRegistry.register(EntityRegistry.BOMB.get(), ThrownItemRenderer::new);
//        EntityRendererRegistry.register(EntityRegistry.GRENADE.get(), ThrownItemRenderer::new);
//        EntityRendererRegistry.register(EntityRegistry.DYNAMITE.get(), ThrownItemRenderer::new);
//        EntityRendererRegistry.register(EntityRegistry.STICKY_BOMB.get(), ThrownItemRenderer::new);
//        EntityRendererRegistry.register(EntityRegistry.STICKY_GRENADE.get(), ThrownItemRenderer::new);
//        EntityRendererRegistry.register(EntityRegistry.STICKY_DYNAMITE.get(), ThrownItemRenderer::new);
//    }
//}
//? }
