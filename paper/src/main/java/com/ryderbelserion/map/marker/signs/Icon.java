package com.ryderbelserion.map.marker.signs;

import java.io.File;
import java.io.IOException;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import javax.imageio.ImageIO;

import com.ryderbelserion.fusion.core.api.enums.Level;
import com.ryderbelserion.fusion.paper.FusionPaper;
import com.ryderbelserion.map.Pl3xMapExtras;
import net.pl3x.map.core.Pl3xMap;
import net.pl3x.map.core.image.IconImage;
import net.pl3x.map.core.registry.IconRegistry;
import org.bukkit.block.Sign;
import org.jetbrains.annotations.NotNull;

public enum Icon {
    ACACIA, BAMBOO, BIRCH, CHERRY, CRIMSON, DARK_OAK, JUNGLE, MANGROVE, OAK, SPRUCE, WARPED;

    private final String name;
    private final String key;

    Icon() {
        this.name = name().toLowerCase(Locale.ROOT);
        this.key = String.format("pl3xmap_%s_sign", this.name);
    }

    public @NotNull final String getKey() {
        return this.key;
    }

    private static @NotNull final Pl3xMapExtras plugin = Pl3xMapExtras.getPlugin();

    private static @NotNull final Path path = plugin.getDataPath();

    private static @NotNull final FusionPaper fusion = plugin.getPlatform().getFusion();

    private static final Map<String, Icon> BY_NAME = new HashMap<>();
    private static final String[] SIGN_SUFFIXES = {
            "_WALL_HANGING_SIGN",
            "_HANGING_SIGN",
            "_WALL_SIGN",
            "_SIGN"
    };

    static {
        Arrays.stream(values()).forEach(icon -> BY_NAME.put(icon.name, icon));
    }

    public static @NotNull Icon get(@NotNull final Sign sign) {
        final String materialName = sign.getType().name();

        for (final String suffix : SIGN_SUFFIXES) {
            if (materialName.endsWith(suffix)) {
                final String woodName = materialName.substring(0, materialName.length() - suffix.length());
                return BY_NAME.getOrDefault(woodName.toLowerCase(Locale.ROOT), OAK);
            }
        }

        return OAK;
    }

    public static void register() {
        @NotNull final Path iconFolder = path.resolve("signs");

        @NotNull final IconRegistry registry = Pl3xMap.api().getIconRegistry();

        for (final Icon icon : values()) {
            final String signFilename = String.format("icons%s%s_sign.png", File.separator, icon.name);

            final String tooltipKey = String.format("pl3xmap_%s_sign_tooltip", icon.name);
            final String tooltipFilename = String.format("icons%s%s_tooltip.png", File.separator, icon.name);

            try {
                registry.register(new IconImage(icon.key, ImageIO.read(iconFolder.resolve(signFilename).toFile()), "png"));
                registry.register(new IconImage(tooltipKey, ImageIO.read(iconFolder.resolve(tooltipFilename).toFile()), "png"));
            } catch (IOException exception) {
                fusion.log(Level.WARNING, "Failed to register icon (%s) %s", exception, icon.name, signFilename);
            }
        }
    }
}