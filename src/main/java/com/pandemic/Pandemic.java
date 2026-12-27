package com.pandemic;

import java.util.EnumMap;
import java.util.Map;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;

public class Pandemic implements ModInitializer {
	public static final String ID = "pandemic";
	public static final Map<Kind, EntityType<PlagueEntity>> TYPES = new EnumMap<>(Kind.class);
	public static EntityType<MoonEntity> MOON;

	public static final SoundEvent GROAN = sound("groan");
	public static final SoundEvent SHRIEK = sound("shriek");
	public static final SoundEvent BITE = sound("bite");
	public static final SoundEvent DIE = sound("die");
	public static final SoundEvent SIREN = sound("siren");
	public static final SoundEvent BLOODNIGHT = sound("bloodnight");

	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(ID, path);
	}

	private static SoundEvent sound(String name) {
		return Registry.register(BuiltInRegistries.SOUND_EVENT, id(name), SoundEvent.createVariableRangeEvent(id(name)));
	}

	@Override
	public void onInitialize() {
		for (Kind kind : Kind.values()) {
			ResourceKey<EntityType<?>> key = ResourceKey.create(Registries.ENTITY_TYPE, id(kind.id));
			EntityType<PlagueEntity> type = EntityType.Builder
					.<PlagueEntity>of((t, level) -> new PlagueEntity(t, level, kind), MobCategory.MONSTER)
					.sized(0.6F, 1.95F)
					.clientTrackingRange(8)
					.build(key);
			Registry.register(BuiltInRegistries.ENTITY_TYPE, key, type);
			FabricDefaultAttributeRegistry.register(type, PlagueEntity.attributes(kind));
			TYPES.put(kind, type);
		}
		ResourceKey<EntityType<?>> moonKey = ResourceKey.create(Registries.ENTITY_TYPE, id("moon"));
		MOON = EntityType.Builder.<MoonEntity>of(MoonEntity::new, MobCategory.MISC)
				.sized(0.5F, 0.5F)
				.clientTrackingRange(16)
				.build(moonKey);
		Registry.register(BuiltInRegistries.ENTITY_TYPE, moonKey, MOON);
		FabricDefaultAttributeRegistry.register(MOON, MoonEntity.attributes());

		Outbreak outbreak = new Outbreak();
		ServerTickEvents.END_SERVER_TICK.register(outbreak::tick);
		ServerLifecycleEvents.SERVER_STOPPING.register(server -> Outbreak.clearAll());
	}
}
