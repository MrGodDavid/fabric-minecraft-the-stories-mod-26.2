package net.mrgoddavid.minecraftthestoriesmod.utils.log;

import net.mrgoddavid.minecraftthestoriesmod.MinecraftTheStoriesMod;
import org.jspecify.annotations.NonNull;

/**
 * @author Mr. GodDavid
 * @since 9/7/2026
 */
public final class MtsLogger {

    public static void header() {
        MinecraftTheStoriesMod.LOGGER.info("============= [BEGIN REGISTRATION] =============");
    }

    public static void tailer() {
        MinecraftTheStoriesMod.LOGGER.info("============= [FINISH REGISTRATION] =============");
    }

    public static void info(@NonNull final String name) {
        MinecraftTheStoriesMod.LOGGER.info("Registering {} for: \"" + MinecraftTheStoriesMod.MOD_ID + "\"", name);
    }

    public static void init(@NonNull final String msg) {
        MinecraftTheStoriesMod.LOGGER.info("[INITIALIZATION] {} for: \"" + MinecraftTheStoriesMod.MOD_ID + "\"", msg);
    }

    public static void warn(@NonNull String warning) {
        MinecraftTheStoriesMod.LOGGER.warn(warning);
    }

    public static void warn(String format, Object arg) {
        MinecraftTheStoriesMod.LOGGER.warn(format, arg);
    }

    public static void error(@NonNull String errorMsg) {
        MinecraftTheStoriesMod.LOGGER.error(errorMsg);
    }

    private MtsLogger() {
        ErrorMessageBuilder.infoAndThrow(this.getClass(), ThrowReason.INSTANTIATE_UTIL_CLASS);
    }
}
