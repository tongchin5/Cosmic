package net.server.extension;

import client.Character;
import dev.maple.extension.api.HostEvent;
import dev.maple.extension.api.HostRuntime;
import dev.maple.extension.api.ServerExtension;
import dev.maple.extension.api.event.ServerReadyEvent;
import dev.maple.extension.api.event.ServerShutdownEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.net.URL;
import java.net.URLClassLoader;
import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.ServiceLoader;
import java.util.concurrent.atomic.AtomicBoolean;

/**
 * Discovers {@link ServerExtension} implementations from the classpath and
 * {@code plugins/*.jar}, then drives their lifecycle.
 */
public final class ExtensionLoader {

    private static final Logger log = LoggerFactory.getLogger(ExtensionLoader.class);
    private static final ExtensionLoader INSTANCE = new ExtensionLoader();

    private final List<ServerExtension> extensions = new ArrayList<>();
    private final List<URLClassLoader> pluginLoaders = new ArrayList<>();
    private final AtomicBoolean loaded = new AtomicBoolean(false);

    private HostRuntime runtime;

    private ExtensionLoader() {
    }

    public static ExtensionLoader getInstance() {
        return INSTANCE;
    }

    public HostRuntime getRuntime() {
        return runtime;
    }

    public synchronized void load(HostRuntime runtime, Path pluginsDir) {
        if (!loaded.compareAndSet(false, true)) {
            log.warn("ExtensionLoader already loaded");
            return;
        }
        this.runtime = runtime;

        List<ServerExtension> discovered = new ArrayList<>();
        discovered.addAll(loadFromClassLoader(ServerExtension.class.getClassLoader(), "classpath"));
        discovered.addAll(loadFromPluginDirectory(pluginsDir));

        for (ServerExtension ext : discovered) {
            try {
                log.info("Loading extension id={} version={}", ext.id(), ext.version());
                ext.onLoad(runtime);
                extensions.add(ext);
                log.info("Loaded extension id={}", ext.id());
            } catch (Exception e) {
                log.error("Extension onLoad failed id={}", ext.id(), e);
            }
        }

        log.info("Loaded {} extension(s)", extensions.size());
    }

    public synchronized void notifyServerReady() {
        if (runtime != null) {
            runtime.events().publish(new ServerReadyEvent(System.currentTimeMillis()));
        }
        for (ServerExtension ext : extensions) {
            try {
                ext.onServerReady();
                log.info("Extension ready id={}", ext.id());
            } catch (Exception e) {
                log.error("Extension onServerReady failed id={}", ext.id(), e);
            }
        }
    }

    public synchronized void unloadAll() {
        if (runtime != null) {
            runtime.events().publish(new ServerShutdownEvent(System.currentTimeMillis()));
        }
        for (ServerExtension ext : List.copyOf(extensions)) {
            try {
                ext.onUnload();
            } catch (Exception e) {
                log.error("Extension onUnload failed id={}", ext.id(), e);
            }
        }
        extensions.clear();
        for (URLClassLoader loader : pluginLoaders) {
            try {
                loader.close();
            } catch (IOException e) {
                log.warn("Failed to close plugin classloader", e);
            }
        }
        pluginLoaders.clear();
        runtime = null;
        loaded.set(false);
    }

    public static boolean isArtificial(Character chr) {
        return chr != null && isArtificial(chr.getId());
    }

    public static boolean isArtificial(int characterId) {
        HostRuntime rt = INSTANCE.runtime;
        return rt != null && rt.isArtificialCharacter(characterId);
    }

    public static void publish(HostEvent event) {
        HostRuntime rt = INSTANCE.runtime;
        if (rt != null && event != null) {
            rt.events().publish(event);
        }
    }

    private List<ServerExtension> loadFromClassLoader(ClassLoader classLoader, String source) {
        List<ServerExtension> result = new ArrayList<>();
        try {
            ServiceLoader<ServerExtension> loader = ServiceLoader.load(ServerExtension.class, classLoader);
            for (ServerExtension ext : loader) {
                log.info("Discovered extension id={} from {}", ext.id(), source);
                result.add(ext);
            }
        } catch (Exception e) {
            log.error("Failed to discover extensions from {}", source, e);
        }
        return result;
    }

    private List<ServerExtension> loadFromPluginDirectory(Path pluginsDir) {
        List<ServerExtension> result = new ArrayList<>();
        if (pluginsDir == null) {
            return result;
        }
        try {
            Files.createDirectories(pluginsDir);
        } catch (IOException e) {
            log.error("Failed to create plugins dir {}", pluginsDir, e);
            return result;
        }

        try (DirectoryStream<Path> stream = Files.newDirectoryStream(pluginsDir, "*.jar")) {
            for (Path jar : stream) {
                try {
                    URLClassLoader pluginCl = new URLClassLoader(
                            new URL[]{jar.toUri().toURL()},
                            ServerExtension.class.getClassLoader());
                    pluginLoaders.add(pluginCl);
                    log.info("Plugin jar {}", jar.getFileName());
                    result.addAll(loadFromClassLoader(pluginCl, jar.getFileName().toString()));
                } catch (Exception e) {
                    log.error("Failed to load plugin jar {}", jar, e);
                }
            }
        } catch (IOException e) {
            log.error("Failed to scan plugins dir {}", pluginsDir, e);
        }
        return result;
    }
}
