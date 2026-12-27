package net.server.extension;

import config.YamlConfig;
import dev.maple.extension.api.HostConfig;

/**
 * Maps contract config keys onto Cosmic {@code config.yaml} / {@link YamlConfig}.
 */
public final class CosmicHostConfig implements HostConfig {

    @Override
    public boolean getBool(String key, boolean defaultValue) {
        if (key == null) {
            return defaultValue;
        }
        return switch (key) {
            case "extension.plugins-enabled", "solomapling.plugins-enabled" ->
                    YamlConfig.config.server.EXTENSION_PLUGINS_ENABLED;
            case "solomapling.spawn-bots-on-startup" ->
                    YamlConfig.config.server.SOLOMAPLING_SPAWN_BOTS_ON_STARTUP;
            case "solomapling.companions.enabled" ->
                    YamlConfig.config.server.SOLOMAPLING_COMPANIONS_ENABLED;
            case "solomapling.llm.enabled" ->
                    YamlConfig.config.server.SOLOMAPLING_LLM_ENABLED;
            case "solomapling.llm.fallback-to-yaml" ->
                    YamlConfig.config.server.SOLOMAPLING_LLM_FALLBACK_TO_YAML;
            default -> defaultValue;
        };
    }

    @Override
    public int getInt(String key, int defaultValue) {
        if (key == null) {
            return defaultValue;
        }
        return switch (key) {
            case "solomapling.llm.max-tokens" -> YamlConfig.config.server.SOLOMAPLING_LLM_MAX_TOKENS;
            case "solomapling.llm.timeout-ms" -> YamlConfig.config.server.SOLOMAPLING_LLM_TIMEOUT_MS;
            case "solomapling.llm.history-turns" -> YamlConfig.config.server.SOLOMAPLING_LLM_HISTORY_TURNS;
            default -> defaultValue;
        };
    }

    @Override
    public String getString(String key, String defaultValue) {
        if (key == null) {
            return defaultValue;
        }
        return switch (key) {
            case "extension.plugins-dir", "solomapling.plugins-dir" ->
                    YamlConfig.config.server.EXTENSION_PLUGINS_DIR;
            case "solomapling.language", "gms.service.language" -> {
                String language = YamlConfig.config.server.SOLOMAPLING_LANGUAGE;
                yield language == null || language.isBlank() ? defaultValue : language;
            }
            case "solomapling.population-config" ->
                    YamlConfig.config.server.SOLOMAPLING_POPULATION_CONFIG;
            case "solomapling.llm.api-key" ->
                    YamlConfig.config.server.SOLOMAPLING_LLM_API_KEY;
            case "solomapling.llm.model" ->
                    YamlConfig.config.server.SOLOMAPLING_LLM_MODEL;
            default -> defaultValue;
        };
    }
}
