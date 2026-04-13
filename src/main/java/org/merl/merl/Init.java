package org.merl.merl;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.*;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.levelgen.Heightmap;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Init implements ModInitializer {
    public static final String MOD_ID = "merl";
    // This logger is used to write text to the console and the log file.
    // It is considered best practice to use your mod id as the logger's name.
    // That way, it's clear which mod wrote info, warnings, and errors.
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);
    static ResourceKey<@NotNull EntityType<?>> MERL_KEY = ResourceKey.create(Registries.ENTITY_TYPE, Identifier.fromNamespaceAndPath(MOD_ID, "merl"));
    public static final EntityType<@NotNull Merl> MERL = Registry.register(
            BuiltInRegistries.ENTITY_TYPE,
            Identifier.fromNamespaceAndPath(MOD_ID, "merl"),
            EntityType.Builder.of(
                            Merl::new, MobCategory.MONSTER
                    ).sized(0.9f, 1.9f)
                    .build(MERL_KEY)
    );

    @Override
    public void onInitialize() {
        Merl.in();
        FabricDefaultAttributeRegistry.register(MERL, Merl.createMonsterAttributes().build());

        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.COMBAT)
                .register((itemGroup) -> itemGroup.accept(Merl.MERL_GUN));

        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.SPAWN_EGGS)
                .register((itemGroup) -> itemGroup.accept(Merl.MERL_SPAWN_EGG));
        // This code runs as soon a
        // s Minecraft is in a mod-load-ready state.
        // However, some things (like resources) may still be uninitialized.
        // Proceed with mild caution.

        this.addMerlSpawns();

        LOGGER.info("Hello Fabric world!");
    }
    private void addMerlSpawns() {
        BiomeModifications.addSpawn(BiomeSelectors.all(),
                MobCategory.AMBIENT, Init.MERL, 25, 1, 1);
        SpawnPlacements.register(Init.MERL, SpawnPlacementTypes.ON_GROUND,
                Heightmap.Types.WORLD_SURFACE, (EntityType<@NotNull Merl> ignored, ServerLevelAccessor ignored2, EntitySpawnReason ignored3, BlockPos ignored4, RandomSource ignored5) -> true);
    }
}