package net.server.extension;

import dev.maple.extension.api.CharacterClassifier;
import dev.maple.extension.api.HostCommandRegistry;
import dev.maple.extension.api.HostConfig;
import dev.maple.extension.api.HostEventBus;
import dev.maple.extension.api.HostItemActions;
import dev.maple.extension.api.HostMonsterDrops;
import dev.maple.extension.api.HostRuntime;
import dev.maple.extension.api.HostCharacterProvisioner;
import dev.maple.extension.api.TradeParticipantRegistry;

import java.util.List;
import java.util.Optional;
import java.util.concurrent.CopyOnWriteArrayList;

public final class CosmicHostRuntime implements HostRuntime {

    private final HostConfig config;
    private final HostEventBus events;
    private final HostCommandRegistry commands;
    private final HostCharacterProvisioner characterProvisioner;
    private final HostItemActions itemActions;
    private final HostMonsterDrops monsterDrops;
    private final TradeParticipantRegistry tradeParticipants;
    private final CopyOnWriteArrayList<CharacterClassifier> classifiers = new CopyOnWriteArrayList<>();

    public CosmicHostRuntime(
            HostConfig config,
            HostEventBus events,
            HostCommandRegistry commands,
            HostCharacterProvisioner characterProvisioner,
            HostItemActions itemActions,
            HostMonsterDrops monsterDrops,
            TradeParticipantRegistry tradeParticipants
    ) {
        this.config = config;
        this.events = events;
        this.commands = commands;
        this.characterProvisioner = characterProvisioner;
        this.itemActions = itemActions;
        this.monsterDrops = monsterDrops;
        this.tradeParticipants = tradeParticipants;
    }

    @Override
    public HostConfig config() {
        return config;
    }

    @Override
    public HostEventBus events() {
        return events;
    }

    @Override
    public HostCommandRegistry commands() {
        return commands;
    }

    @Override
    public String hostId() {
        return "cosmic";
    }

    @Override
    public void addCharacterClassifier(CharacterClassifier classifier) {
        if (classifier != null) {
            classifiers.addIfAbsent(classifier);
        }
    }

    @Override
    public void removeCharacterClassifier(CharacterClassifier classifier) {
        classifiers.remove(classifier);
    }

    @Override
    public boolean isArtificialCharacter(int characterId) {
        for (CharacterClassifier classifier : classifiers) {
            if (classifier.test(characterId)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public Optional<HostCharacterProvisioner> characterProvisioner() {
        return Optional.ofNullable(characterProvisioner);
    }

    @Override
    public Optional<HostItemActions> itemActions() {
        return Optional.ofNullable(itemActions);
    }

    @Override
    public Optional<HostMonsterDrops> monsterDrops() {
        return Optional.ofNullable(monsterDrops);
    }

    @Override
    public Optional<TradeParticipantRegistry> tradeParticipants() {
        return Optional.ofNullable(tradeParticipants);
    }
}
