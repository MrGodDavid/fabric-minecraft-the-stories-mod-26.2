package net.mrgoddavid.minecraftthestoriesmod.world.worldgen.structure;

import net.minecraft.core.HolderGetter;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.BiomeTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.levelgen.GenerationStep;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.VerticalAnchor;
import net.minecraft.world.level.levelgen.heightproviders.ConstantHeight;
import net.minecraft.world.level.levelgen.heightproviders.HeightProvider;
import net.minecraft.world.level.levelgen.heightproviders.UniformHeight;
import net.minecraft.world.level.levelgen.structure.Structure;
import net.minecraft.world.level.levelgen.structure.TerrainAdjustment;
import net.minecraft.world.level.levelgen.structure.pools.DimensionPadding;
import net.minecraft.world.level.levelgen.structure.pools.StructureTemplatePool;
import net.minecraft.world.level.levelgen.structure.structures.JigsawStructure;
import net.mrgoddavid.minecraftthestoriesmod.utils.log.ErrorMessageBuilder;
import net.mrgoddavid.minecraftthestoriesmod.utils.log.ThrowReason;
import org.jspecify.annotations.NonNull;

import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.function.Supplier;

/**
 * @author Mr. GodDavid
 * @since 11/16/2026
 */
public final class MtsStructures {

    public static void bootstrap(BootstrapContext<Structure> context) {

        registerStructure(context, MtsStructureKeys.ABANDONED_HAY_WAGON, abandonedHayWagon(context));
        registerStructure(context, MtsStructureKeys.TEST_BEACONS, testBeacons(context));
        registerStructure(context, MtsStructureKeys.HEROBRINE_GREAT_DUNGEON, herobrineGreatDungeon(context));
    }

    private static Supplier<JigsawStructure> herobrineGreatDungeon(BootstrapContext<Structure> context) {
        return () -> builder(context)
                .biomesCanSpawn(BiomeTags.IS_OVERWORLD)
                .generationStep(GenerationStep.Decoration.UNDERGROUND_STRUCTURES)
                .terrainAdjustment(TerrainAdjustment.BURY)
                .startPool(MtsTemplatePoolKeys.HEROBRINE_GREAT_DUNGEON_START_POOL)
                .jigsawBlockGenDepth(16)
                .floorHeight(-40, -20)
                .maxDistanceFromCenter(80)
                .dontUseExpansionHack()
                .heightmap(Heightmap.Types.WORLD_SURFACE_WG)
                .build();
    }

    private static @NonNull Supplier<JigsawStructure> testBeacons(BootstrapContext<Structure> context) {
        return () -> builder(context)
                .biomesCanSpawn(BiomeTags.IS_OVERWORLD)
                .generationStep(GenerationStep.Decoration.SURFACE_STRUCTURES)
                .terrainAdjustment(TerrainAdjustment.BEARD_THIN)
                .startPool(MtsTemplatePoolKeys.TEST_BEACONS_START_POOL)
                .jigsawBlockGenDepth(2)
                .floorHeight()
                .dontUseExpansionHack()
                .heightmap(Heightmap.Types.WORLD_SURFACE_WG)
                .build();
    }

    private static @NonNull Supplier<JigsawStructure> abandonedHayWagon(BootstrapContext<Structure> context) {
        return () -> builder(context)
                .biomesCanSpawn(BiomeTags.IS_OVERWORLD)
                .generationStep(GenerationStep.Decoration.SURFACE_STRUCTURES)
                .terrainAdjustment(TerrainAdjustment.BEARD_THIN)
                .startPool(MtsTemplatePoolKeys.ABANDONED_HAY_WAGON)
                .jigsawBlockGenDepth(2)
                .floorHeight()
                .dontUseExpansionHack()
                .heightmap(Heightmap.Types.WORLD_SURFACE_WG)
                .build();
    }

    private static void registerStructure(
            final BootstrapContext<Structure> context,
            final ResourceKey<Structure> structureKey,
            final Supplier<JigsawStructure> jigsawStructureFactory) {
        context.register(structureKey, jigsawStructureFactory.get());
    }

    private static MtsStructureBuilder builder(BootstrapContext<Structure> context) {
        return new MtsStructureBuilder(context);
    }

    /**
     * @author Mr. GodDavid
     * @since 12/29/2026
     */
    private static class MtsStructureBuilder {

        private final HolderGetter<Biome> biomes;
        private final HolderGetter<StructureTemplatePool> pools;
        private TagKey<Biome> biomesCanSpawn;
        private GenerationStep.Decoration generationStep;
        private TerrainAdjustment terrainAdjustment;
        private ResourceKey<StructureTemplatePool> startPool;
        private int maxDepth;
        private int floorHeight;
        private boolean useExpansionHack;
        private Heightmap.Types heightmap;
        private int maxDistanceFromCenter;
        private boolean isConstantHeight;
        private int inclusiveMin, inclusiveMax;

        public MtsStructureBuilder(BootstrapContext<Structure> context) {
            this.biomes = context.lookup(Registries.BIOME);
            this.pools = context.lookup(Registries.TEMPLATE_POOL);
            this.maxDistanceFromCenter = 80;
            this.isConstantHeight = true;
        }

        public JigsawStructure build() {
            Objects.requireNonNull(this.biomesCanSpawn, "Biome tag key \"biomesCanSpawn\" cannot be null!");
            Objects.requireNonNull(this.generationStep, "GenerationStep's Decoration cannot be null!");
            Objects.requireNonNull(this.terrainAdjustment, "\"terrainAdjustment\" cannot be null!");
            Objects.requireNonNull(this.startPool, "\"startPool\" of custom jigsaw structure cannot be null!");
            Objects.requireNonNull(this.heightmap, "\"heightmap\" of generation of custom jigsaw structure cannot be null!");

            return new JigsawStructure(
                    new Structure.StructureSettings.Builder(
                            this.biomes.getOrThrow(this.biomesCanSpawn))
                            .generationStep(this.generationStep)
                            .terrainAdapation(this.terrainAdjustment)
                            .build(),
                    this.pools.getOrThrow(this.startPool),
                    Optional.empty(),
                    this.maxDepth,
                    this.isConstantHeight
                            ? ConstantHeight.of(VerticalAnchor.absolute(this.floorHeight))
                            : UniformHeight.of(VerticalAnchor.absolute(this.inclusiveMin), VerticalAnchor.absolute(this.inclusiveMax)),
                    this.useExpansionHack,
                    Optional.of(this.heightmap),
                    new JigsawStructure.MaxDistance(this.maxDistanceFromCenter),
                    List.of(),
                    JigsawStructure.DEFAULT_DIMENSION_PADDING,
                    JigsawStructure.DEFAULT_LIQUID_SETTINGS
            );
        }

        public MtsStructureBuilder maxDistanceFromCenter(int distance) {
            if (distance < 1) {
                ErrorMessageBuilder.infoAndThrow(this.getClass(), "Maximum distance from center must be greater than 0.");
            }

            this.maxDistanceFromCenter = distance;
            return this;
        }

        public MtsStructureBuilder biomesCanSpawn(TagKey<Biome> biomesCanSpawn) {
            this.biomesCanSpawn = biomesCanSpawn;
            return this;
        }

        public MtsStructureBuilder generationStep(GenerationStep.Decoration generationStep) {
            this.generationStep = generationStep;
            return this;
        }

        public MtsStructureBuilder terrainAdjustment(TerrainAdjustment terrainAdjustment) {
            this.terrainAdjustment = terrainAdjustment;
            return this;
        }

        public MtsStructureBuilder startPool(ResourceKey<StructureTemplatePool> startPool) {
            this.startPool = startPool;
            return this;
        }

        public MtsStructureBuilder jigsawBlockGenDepth() {
            this.maxDepth = 1;
            return this;
        }

        public MtsStructureBuilder jigsawBlockGenDepth(int depth) {
            if (depth < 1) {
                ErrorMessageBuilder.infoAndThrow(this.getClass(), "Max depth of jigsaw block structures must be greater than 1.");
            }
            this.maxDepth = depth;
            return this;
        }

        public MtsStructureBuilder floorHeight() {
            this.floorHeight = -1;
            this.isConstantHeight = true;
            return this;
        }

        public MtsStructureBuilder floorHeight(int floorHeight) {
            this.floorHeight = floorHeight;
            this.isConstantHeight = true;
            return this;
        }

        public MtsStructureBuilder floorHeight(int inclusiveMin, int inclusiveMax) {
            this.inclusiveMin = inclusiveMin;
            this.inclusiveMax = inclusiveMax;
            this.isConstantHeight = false;
            return this;
        }

        public MtsStructureBuilder dontUseExpansionHack() {
            this.useExpansionHack = false;
            return this;
        }

        public MtsStructureBuilder UseExpansionHack() {
            this.useExpansionHack = true;
            return this;
        }

        public MtsStructureBuilder heightmap(Heightmap.Types heightmap) {
            this.heightmap = heightmap;
            return this;
        }
    }

    private MtsStructures() {
        ErrorMessageBuilder.infoAndThrow(this.getClass(), ThrowReason.INSTANTIATE_UTIL_CLASS);
    }
}
