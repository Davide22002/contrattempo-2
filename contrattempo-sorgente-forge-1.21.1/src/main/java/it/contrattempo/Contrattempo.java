package it.contrattempo;

import it.contrattempo.entity.Orologiaio;
import it.contrattempo.entity.Tarlo;
import it.contrattempo.item.ClessidraItem;
import it.contrattempo.item.LancettaItem;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.item.*;
import net.minecraftforge.common.ForgeSpawnEggItem;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

@Mod(Contrattempo.MODID)
public class Contrattempo {
    public static final String MODID = "contrattempo";

    static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, MODID);
    static final DeferredRegister<EntityType<?>> ENTITIES = DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, MODID);
    static final DeferredRegister<CreativeModeTab> TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, MODID);

    public static final RegistryObject<EntityType<Orologiaio>> OROLOGIAIO = ENTITIES.register("orologiaio",
            () -> EntityType.Builder.of(Orologiaio::new, MobCategory.MONSTER).sized(1.0F, 3.0F).build("orologiaio"));
    public static final RegistryObject<EntityType<Tarlo>> TARLO = ENTITIES.register("tarlo",
            () -> EntityType.Builder.of(Tarlo::new, MobCategory.MONSTER).sized(0.9F, 0.6F).build("tarlo"));

    public static final RegistryObject<Item> CLESSIDRA = ITEMS.register("clessidra",
            () -> new ClessidraItem(new Item.Properties().stacksTo(1)));
    public static final RegistryObject<Item> INGRANAGGIO = ITEMS.register("ingranaggio",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> LANCETTA = ITEMS.register("lancetta",
            () -> new LancettaItem(new Item.Properties().attributes(SwordItem.createAttributes(Tiers.NETHERITE, 3, -2.4F))));
    public static final RegistryObject<Item> UOVO_OROLOGIAIO = ITEMS.register("uovo_orologiaio",
            () -> new ForgeSpawnEggItem(OROLOGIAIO, 0x3E1E2C, 0xC4963C, new Item.Properties()));
    public static final RegistryObject<Item> UOVO_TARLO = ITEMS.register("uovo_tarlo",
            () -> new ForgeSpawnEggItem(TARLO, 0x8250BE, 0xD2BE96, new Item.Properties()));

    public static final RegistryObject<CreativeModeTab> TAB = TABS.register("tab", () -> CreativeModeTab.builder()
            .title(Component.translatable("itemGroup.contrattempo"))
            .icon(() -> new ItemStack(CLESSIDRA.get()))
            .displayItems((params, out) -> ITEMS.getEntries().forEach(o -> out.accept(o.get())))
            .build());

    public Contrattempo() {
        IEventBus bus = FMLJavaModLoadingContext.get().getModEventBus();
        ENTITIES.register(bus);
        ITEMS.register(bus);
        TABS.register(bus);
        bus.addListener(this::attributi);
    }

    private void attributi(EntityAttributeCreationEvent event) {
        event.put(OROLOGIAIO.get(), Orologiaio.attributi().build());
        event.put(TARLO.get(), Tarlo.attributi().build());
    }

    public static ResourceLocation id(String path) {
        return ResourceLocation.fromNamespaceAndPath(MODID, path);
    }
}
