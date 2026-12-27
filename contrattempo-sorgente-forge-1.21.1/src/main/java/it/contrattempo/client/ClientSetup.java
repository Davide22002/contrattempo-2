package it.contrattempo.client;

import it.contrattempo.Contrattempo;
import it.contrattempo.entity.Orologiaio;
import it.contrattempo.entity.Tarlo;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = Contrattempo.MODID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class ClientSetup {
    static final ModelLayerLocation OROLOGIAIO = new ModelLayerLocation(Contrattempo.id("orologiaio"), "main");
    static final ModelLayerLocation TARLO = new ModelLayerLocation(Contrattempo.id("tarlo"), "main");

    @SubscribeEvent
    public static void layers(EntityRenderersEvent.RegisterLayerDefinitions event) {
        event.registerLayerDefinition(OROLOGIAIO, OrologiaioModel::layer);
        event.registerLayerDefinition(TARLO, TarloModel::layer);
    }

    @SubscribeEvent
    public static void renderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(Contrattempo.OROLOGIAIO.get(), ctx -> new MobRenderer<Orologiaio, OrologiaioModel>(ctx, new OrologiaioModel(ctx.bakeLayer(OROLOGIAIO)), 0.5F) {
            @Override
            public ResourceLocation getTextureLocation(Orologiaio e) { return Contrattempo.id("textures/entity/orologiaio.png"); }
        });
        event.registerEntityRenderer(Contrattempo.TARLO.get(), ctx -> new MobRenderer<Tarlo, TarloModel>(ctx, new TarloModel(ctx.bakeLayer(TARLO)), 0.5F) {
            @Override
            public ResourceLocation getTextureLocation(Tarlo e) { return Contrattempo.id("textures/entity/tarlo.png"); }
        });
    }
}
