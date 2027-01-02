package net.mrgoddavid.minecraftthestoriesmod.world.worldgen.structure;

import com.mojang.datafixers.types.Func;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.levelgen.structure.Structure;
import net.minecraft.world.level.levelgen.structure.StructureSet;
import net.minecraft.world.level.levelgen.structure.placement.RandomSpreadStructurePlacement;
import net.minecraft.world.level.levelgen.structure.placement.RandomSpreadType;
import net.mrgoddavid.minecraftthestoriesmod.utils.log.ErrorMessageBuilder;
import net.mrgoddavid.minecraftthestoriesmod.utils.log.ThrowReason;

import java.util.Objects;
import java.util.function.Function;

/**
 * @author Mr. GodDavid
 * @since 11/16/2026
 */
public final class MtsStructureSets {

    public static void bootstrap(BootstrapContext<StructureSet> context) {
        register(context, MtsStructureSetKeys.ABANDONED_HAY_KEY, MtsStructureKeys.ABANDONED_HAY_WAGON, abandonedHayWagon(context));
        register(context, MtsStructureSetKeys.TEST_BEACONS, MtsStructureKeys.TEST_BEACONS, testBeacons(context));
        register(context, MtsStructureSetKeys.HEROBRINE_GREAT_DUNGEON, MtsStructureKeys.HEROBRINE_GREAT_DUNGEON, herobrineGreatDungeon(context));
    }

    private static Function<ResourceKey<Structure>, StructureSet> herobrineGreatDungeon(BootstrapContext<StructureSet> context) {
        return structureKey -> new MtsStructureSetBuilder(context)
                .structureKey(structureKey)
                .spacing(32)
                .separation(16)
                .randomSpreadType(RandomSpreadType.LINEAR)
                .salt(123445)
                .build();
    }

    private static Function<ResourceKey<Structure>, StructureSet> testBeacons(BootstrapContext<StructureSet> context) {
        return structureKey -> new MtsStructureSetBuilder(context)
                .structureKey(structureKey)
                .spacing(12)
                .separation(3)
                .randomSpreadType(RandomSpreadType.LINEAR)
                .salt(927374)
                .build();
    }

    private static Function<ResourceKey<Structure>, StructureSet> abandonedHayWagon(BootstrapContext<StructureSet> context) {
        return structureKey -> new MtsStructureSetBuilder(context)
                .structureKey(structureKey)
                .spacing(16)
                .separation(4)
                .randomSpreadType(RandomSpreadType.LINEAR)
                .salt(137421)
                .build();
    }

    private static void register(
            final BootstrapContext<StructureSet> context,
            final ResourceKey<StructureSet> structureSetKey,
            final ResourceKey<Structure> structureKey,
            final Function<ResourceKey<Structure>, StructureSet> structureSetFactory
    ) {
        context.register(structureSetKey, structureSetFactory.apply(structureKey));
    }

    /**
     * @author Mr. GodDavid
     * @since 12/30/2026
     */
    private static class MtsStructureSetBuilder {

        private final BootstrapContext<StructureSet> context;
        private ResourceKey<Structure> structureKey;
        private int spacing;
        private int separation;
        private RandomSpreadType randomSpreadType;
        private int salt;

        public MtsStructureSetBuilder(BootstrapContext<StructureSet> context) {
            this.context = context;
        }

        public MtsStructureSetBuilder structureKey(ResourceKey<Structure> structureKey) {
            this.structureKey = structureKey;
            return this;
        }

        public MtsStructureSetBuilder spacing(int spacing) {
            this.spacing = spacing;
            return this;
        }

        public MtsStructureSetBuilder separation(int separation) {
            this.separation = separation;
            return this;
        }

        public MtsStructureSetBuilder randomSpreadType(RandomSpreadType randomSpreadType) {
            this.randomSpreadType = randomSpreadType;
            return this;
        }

        public MtsStructureSetBuilder salt(int salt) {
            this.salt = salt;
            return this;
        }

        public StructureSet build() {
            Objects.requireNonNull(this.structureKey, "Default structure key cannot be null.");
            Objects.requireNonNull(this.randomSpreadType, "Structure placement random type cannot be null.");

            return new StructureSet(
                    this.context.lookup(Registries.STRUCTURE).getOrThrow(this.structureKey),
                    new RandomSpreadStructurePlacement(this.spacing, this.separation, this.randomSpreadType, this.salt)
            );
        }
    }

    private MtsStructureSets() {
        ErrorMessageBuilder.infoAndThrow(this.getClass(), ThrowReason.INSTANTIATE_UTIL_CLASS);
    }
}
