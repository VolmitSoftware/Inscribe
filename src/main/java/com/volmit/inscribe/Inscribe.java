package com.volmit.inscribe;

import art.arcane.volmlib.integration.ReloadAware;
import io.github.slimjar.app.builder.SpigotApplicationBuilder;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionStage;
import java.util.logging.Level;

public final class Inscribe extends JavaPlugin implements ReloadAware {
    private final InscribeLifecycle lifecycle;

    public Inscribe() {
        getLogger().info("Loading libraries...");
        try {
            new SpigotApplicationBuilder(this).build();
        } catch (RuntimeException exception) {
            getLogger().log(Level.SEVERE, "Inscribe could not load its runtime libraries. The first start downloads them from "
                    + "https://repo.maven.apache.org, so the server needs outbound HTTPS access to that host.", exception);
            throw exception;
        }
        getLogger().info("Libraries loaded.");
        lifecycle = new InscribeLifecycle(this);
    }

    @Override
    public void onEnable() {
        lifecycle.enable();
    }

    @Override
    public void onDisable() {
        lifecycle.stop();
    }

    @Override
    public CompletionStage<Void> commitReload(PreUnloadReason reason) {
        lifecycle.stop();
        return CompletableFuture.completedFuture(null);
    }
}
