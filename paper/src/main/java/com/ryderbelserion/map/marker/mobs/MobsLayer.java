package com.ryderbelserion.map.marker.mobs;

import com.ryderbelserion.map.Pl3xMapExtras;
import com.ryderbelserion.map.api.Pl3xMapPaper;
import com.ryderbelserion.map.config.MobConfig;
import net.kyori.adventure.key.Key;
import net.pl3x.map.core.markers.layer.WorldLayer;
import net.pl3x.map.core.markers.marker.Marker;
import org.jetbrains.annotations.NotNull;

import java.util.Collection;
import java.util.Collections;

public class MobsLayer extends WorldLayer {

    private @NotNull final Pl3xMapPaper platform = Pl3xMapExtras.getPlugin().getPlatform();

    public static final String KEY = "pl3xmap_mobs";

    private final MobConfig config;

    public MobsLayer(@NotNull final MobConfig config) {
        super(KEY, config.getWorld(), () -> config.LAYER_LABEL);

        this.config = config;

        setShowControls(config.LAYER_SHOW_CONTROLS);
        setDefaultHidden(config.LAYER_DEFAULT_HIDDEN);
        setUpdateInterval(config.LAYER_UPDATE_INTERVAL);
        setPriority(config.LAYER_PRIORITY);
        setZIndex(config.LAYER_ZINDEX);
    }

    @Override
    public @NotNull Collection<Marker<?>> getMarkers() {
        final Key worldKey = this.config.getWorldKey();

        return this.platform.getMobsManager()
                .map(mobs -> mobs.getActiveMarkers(worldKey))
                .orElseGet(Collections::emptySet);
    }
}