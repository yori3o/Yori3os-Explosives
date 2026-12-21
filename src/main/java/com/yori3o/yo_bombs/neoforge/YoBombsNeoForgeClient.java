//? if neoforge && >=26.4 {
/*package com.yori3o.yo_bombs.neoforge;

import com.yori3o.yo_bombs.common.YoBombs;
import com.yori3o.yo_bombs.common.init.EntityRegistry;
import net.minecraft.client.renderer.entity.ThrownItemRenderer;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;

@Mod(value = YoBombs.MOD_ID, dist = Dist.CLIENT)
public final class YoBombsNeoForgeClient {
    public YoBombsNeoForgeClient(IEventBus bus, ModContainer container) {
        container.registerExtensionPoint(IConfigScreenFactory.class,
                (mod, parent) -> com.yori3o.yo_bombs.common.config.ConfigScreenFactory.create(parent));
        bus.addListener(YoBombsNeoForgeClient::registerRenderers);
    }

    private static void registerRenderers(net.neoforged.neoforge.registries.RegisterEvent event) {
        if (!event.getRegistryKey().equals(net.minecraft.client.core.registries.ClientRegistries.ENTITY_RENDERER)) return;
        register(event, EntityRegistry.BOMB.get(), ThrownItemRenderer::new);
        register(event, EntityRegistry.GRENADE.get(), ThrownItemRenderer::new);
        register(event, EntityRegistry.DYNAMITE.get(), ThrownItemRenderer::new);
        register(event, EntityRegistry.STICKY_BOMB.get(), ThrownItemRenderer::new);
        register(event, EntityRegistry.STICKY_GRENADE.get(), ThrownItemRenderer::new);
        register(event, EntityRegistry.STICKY_DYNAMITE.get(), ThrownItemRenderer::new);
    }

    private static <T extends net.minecraft.world.entity.Entity> void register(
            net.neoforged.neoforge.registries.RegisterEvent event,
            net.minecraft.world.entity.EntityType<T> type,
            net.minecraft.client.renderer.entity.EntityRendererProvider<T> factory) {
        event.register(net.minecraft.client.core.registries.ClientRegistries.ENTITY_RENDERER,
            net.minecraft.core.registries.BuiltInRegistries.ENTITY_TYPE.getKey(type), () -> factory);
    }
}
*///? } else if neoforge {
/*package com.yori3o.yo_bombs.neoforge;

import com.yori3o.yo_bombs.common.YoBombs;
import com.yori3o.yo_bombs.common.init.EntityRegistry;
import net.minecraft.client.renderer.entity.ThrownItemRenderer;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;

@Mod(value = YoBombs.MOD_ID, dist = Dist.CLIENT)
public final class YoBombsNeoForgeClient {
    public YoBombsNeoForgeClient(IEventBus bus, ModContainer container) {
        container.registerExtensionPoint(IConfigScreenFactory.class,
                (mod, parent) -> com.yori3o.yo_bombs.common.config.ConfigScreenFactory.create(parent));
        bus.addListener(YoBombsNeoForgeClient::registerRenderers);
    }

    private static void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(EntityRegistry.BOMB.get(), ThrownItemRenderer::new);
        event.registerEntityRenderer(EntityRegistry.GRENADE.get(), ThrownItemRenderer::new);
        event.registerEntityRenderer(EntityRegistry.DYNAMITE.get(), ThrownItemRenderer::new);
        event.registerEntityRenderer(EntityRegistry.STICKY_BOMB.get(), ThrownItemRenderer::new);
        event.registerEntityRenderer(EntityRegistry.STICKY_GRENADE.get(), ThrownItemRenderer::new);
        event.registerEntityRenderer(EntityRegistry.STICKY_DYNAMITE.get(), ThrownItemRenderer::new);
    }
}

*///? }
