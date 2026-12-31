package net.mrgoddavid.minecraftthestoriesmod.world.worldgen.structure;

import com.google.common.collect.ImmutableList;
import com.mojang.datafixers.util.Pair;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.data.worldgen.Pools;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.levelgen.structure.Structure;
import net.minecraft.world.level.levelgen.structure.pools.SinglePoolElement;
import net.minecraft.world.level.levelgen.structure.pools.StructurePoolElement;
import net.minecraft.world.level.levelgen.structure.pools.StructureTemplatePool;
import net.mrgoddavid.minecraftthestoriesmod.utils.log.ErrorMessageBuilder;
import net.mrgoddavid.minecraftthestoriesmod.utils.log.ThrowReason;
import net.mrgoddavid.minecraftthestoriesmod.utils.mod.Constants;
import oshi.util.platform.unix.openbsd.FstatUtil;

import java.util.List;
import java.util.Objects;
import java.util.function.Function;
import java.util.function.Supplier;

/**
 * @author Mr. GodDavid
 * @since 11/16/2026
 */
public final class MtsTemplatePools {

    public static void bootstrap(BootstrapContext<StructureTemplatePool> context) {
        register(context, MtsTemplatePoolKeys.ABANDONED_HAY_WAGON, MtsTemplatePools.abandonedHayWagon(context));
        register(context, MtsTemplatePoolKeys.TEST_BEACONS_START_POOL, MtsTemplatePools.testBeaconsStartPool(context));
        register(context, MtsTemplatePoolKeys.TEST_BEACONS_SIDE_POOL, MtsTemplatePools.testBeaconsSidePool(context));
    }

    private static Supplier<StructureTemplatePool> testBeaconsStartPool(BootstrapContext<StructureTemplatePool> context) {
        return () -> builder(context)
                .addSinglePoolStructure("test_beacon_anchor", 1)
                .structureProjection(StructureTemplatePool.Projection.RIGID)
                .build();
    }

    private static Supplier<StructureTemplatePool> testBeaconsSidePool(BootstrapContext<StructureTemplatePool> context) {
        return () -> builder(context)
                .addSinglePoolStructure("test_beacons1", 1)
                .addSinglePoolStructure("test_beacons2", 4)
                .addSinglePoolStructure("test_beacons3", 5)
                .structureProjection(StructureTemplatePool.Projection.RIGID)
                .build();
    }

    private static Supplier<StructureTemplatePool> abandonedHayWagon(BootstrapContext<StructureTemplatePool> context) {
        return () -> builder(context)
                .addSinglePoolStructure("abandoned_hay_wagon", 1)
                .structureProjection(StructureTemplatePool.Projection.RIGID)
                .build();
    }

    private static void register(
            final BootstrapContext<StructureTemplatePool> context,
            final ResourceKey<StructureTemplatePool> poolKey,
            final Supplier<StructureTemplatePool> templatePoolFactory) {
        context.register(poolKey, templatePoolFactory.get());
    }

    private static MtsTemplatePools.Builder builder(BootstrapContext<StructureTemplatePool> context) {
        return new MtsTemplatePools.Builder(context);
    }

    /**
     * @author Mr. GodDavid
     * @since 12/31/2026
     */
    private static class Builder {

        private final Holder<StructureTemplatePool> emptyPool;
        private final ImmutableList.Builder<Pair<Function<StructureTemplatePool.Projection, ? extends StructurePoolElement>, Integer>> builder;
        private StructureTemplatePool.Projection projection;

        private Builder(BootstrapContext<StructureTemplatePool> context) {
            this.emptyPool = context.lookup(Registries.TEMPLATE_POOL).getOrThrow(Pools.EMPTY);
            this.builder = ImmutableList.builder();
        }

        public MtsTemplatePools.Builder addSinglePoolStructure(final String name, final int weight) {
            this.builder.add(Pair.of(StructurePoolElement.single(Constants.modId(name).toString()), weight));
            return this;
        }

        public MtsTemplatePools.Builder structureProjection(final StructureTemplatePool.Projection projection) {
            this.projection = projection;
            return this;
        }

        public StructureTemplatePool build() {
            Objects.requireNonNull(this.projection, "StructureTemplatePool.Projection cannot be null");

            return new StructureTemplatePool(this.emptyPool, this.builder.build().stream().toList(), this.projection);
        }
    }

    private MtsTemplatePools() {
        ErrorMessageBuilder.infoAndThrow(this.getClass(), ThrowReason.INSTANTIATE_UTIL_CLASS);
    }
}
