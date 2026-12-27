package com.robomod;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.item.*;
import java.util.function.Function;

public class RoboMod implements ModInitializer {
    public static final String ID = "robomod";

    public static final EntityType<LaserBot> LASER_BOT = entity("laser_bot", LaserBot::new, 0.7f, 1.9f);
    public static final EntityType<BomberBot> BOMBER_BOT = entity("bomber_bot", BomberBot::new, 0.8f, 1.4f);
    public static final EntityType<RayBot> RAY_BOT = entity("ray_bot", RayBot::new, 0.7f, 1.9f);
    public static final EntityType<TitanBot> TITAN_BOT = entity("titan_bot", TitanBot::new, 2.0f, 4.2f);

    public static Item SCRAP, TITAN_CORE, LASER_BLASTER, RAY_STAFF, TITAN_BLADE, TITAN_BEACON;

    public static Identifier id(String path) {
        return Identifier.fromNamespaceAndPath(ID, path);
    }

    private static <T extends net.minecraft.world.entity.Entity> EntityType<T> entity(String name, EntityType.EntityFactory<T> factory, float w, float h) {
        ResourceKey<EntityType<?>> key = ResourceKey.create(Registries.ENTITY_TYPE, id(name));
        return Registry.register(BuiltInRegistries.ENTITY_TYPE, key,
                EntityType.Builder.of(factory, MobCategory.MONSTER).sized(w, h).clientTrackingRange(10).build(key));
    }

    private static Item item(String name, Function<Item.Properties, Item> factory, Item.Properties props) {
        ResourceKey<Item> key = ResourceKey.create(Registries.ITEM, id(name));
        return Registry.register(BuiltInRegistries.ITEM, key, factory.apply(props.setId(key)));
    }

    @Override
    public void onInitialize() {
        FabricDefaultAttributeRegistry.register(LASER_BOT, RobotEntity.stats(24, 0.25, 4));
        FabricDefaultAttributeRegistry.register(BOMBER_BOT, RobotEntity.stats(16, 0.34, 2));
        FabricDefaultAttributeRegistry.register(RAY_BOT, RobotEntity.stats(30, 0.22, 4));
        FabricDefaultAttributeRegistry.register(TITAN_BOT, RobotEntity.stats(500, 0.26, 14));

        SCRAP = item("scrap", Item::new, new Item.Properties());
        TITAN_CORE = item("titan_core", Item::new, new Item.Properties().rarity(Rarity.EPIC).fireResistant());
        LASER_BLASTER = item("laser_blaster", p -> new BeamItem(p, false), new Item.Properties().stacksTo(1).rarity(Rarity.RARE));
        RAY_STAFF = item("ray_staff", p -> new BeamItem(p, true), new Item.Properties().stacksTo(1).rarity(Rarity.RARE));
        TITAN_BLADE = item("titan_blade", TitanBladeItem::new,
                new Item.Properties().sword(ToolMaterial.NETHERITE, 6.0f, -2.4f).rarity(Rarity.EPIC).fireResistant());
        TITAN_BEACON = item("titan_beacon", TitanBeaconItem::new, new Item.Properties().stacksTo(1).rarity(Rarity.EPIC));

        Item[] eggs = {
                item("laser_bot_spawn_egg", SpawnEggItem::new, new Item.Properties().spawnEgg(LASER_BOT)),
                item("bomber_bot_spawn_egg", SpawnEggItem::new, new Item.Properties().spawnEgg(BOMBER_BOT)),
                item("ray_bot_spawn_egg", SpawnEggItem::new, new Item.Properties().spawnEgg(RAY_BOT)),
                item("titan_bot_spawn_egg", SpawnEggItem::new, new Item.Properties().spawnEgg(TITAN_BOT))
        };

        Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, id("tab"), FabricItemGroup.builder()
                .title(Component.translatable("itemGroup.robomod"))
                .icon(() -> new ItemStack(TITAN_CORE))
                .displayItems((params, out) -> {
                    for (Item i : new Item[]{SCRAP, TITAN_CORE, LASER_BLASTER, RAY_STAFF, TITAN_BLADE, TITAN_BEACON}) out.accept(i);
                    for (Item egg : eggs) out.accept(egg);
                }).build());
    }
}
