package net.mrgoddavid.minecraftthestoriesmod.utils.list;

import com.google.common.collect.Lists;
import net.mrgoddavid.minecraftthestoriesmod.utils.log.ErrorMessageBuilder;
import net.mrgoddavid.minecraftthestoriesmod.utils.log.ThrowReason;

import java.util.List;
import java.util.function.Function;
import java.util.stream.Stream;

/**
 * @author Mr. GodDavid
 * @since 11/25/2026
 */
public final class ListsOperator {

    public static <T> List<T> addition(List<T> list1, List<T> list2) {
        List<T> sum = Lists.newArrayList(list1);
        sum.addAll(list2);
        return sum;
    }

    public static List<MtsElementSets.Pair<Double, Double>> operationMap(
            Stream<MtsElementSets.Pair<Double, Double>> list,
            Function<Double, Double> mappingFunctionX,
            Function<Double, Double> mappingFunctionZ
    ) {
        return list.map(point -> {
            double scaledX = mappingFunctionX.apply(point.first());
            double scaledZ = mappingFunctionZ.apply(point.second());
            return new MtsElementSets.Pair<>(scaledX, scaledZ);
        }).toList();
    }

    private ListsOperator() {
        ErrorMessageBuilder.infoAndThrow(this.getClass(), ThrowReason.INSTANTIATE_UTIL_CLASS);
    }
}
