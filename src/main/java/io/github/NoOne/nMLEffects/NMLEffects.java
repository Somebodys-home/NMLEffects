package io.github.NoOne.nMLEffects;

import io.github.NoOne.nMLConfig.ConfigTemplate;
import io.github.NoOne.nMLEffects.commands.GiveEffectCommand;
import io.github.NoOne.nMLEffects.commands.RemoveEffectCommand;
import io.github.NoOne.nMLEffects.saveEffects.SaveEffectsListener;
import io.github.NoOne.nMLEffects.saveEffects.SavedEffectsManager;
import io.github.NoOne.nMLPlugin.NMLPlugin;

public final class NMLEffects extends NMLPlugin {
    private static NMLEffects instance;
    private ConfigTemplate savedEffectsConfig;
    private SavedEffectsManager savedEffectsManager;

    @Override
    public void onEnable() {
        instance = this;
        savedEffectsConfig = new ConfigTemplate(this, "effects");
        savedEffectsManager = new SavedEffectsManager(savedEffectsConfig);

        CustomEffectTracker.showEffectsTask();
        CustomEffectTracker.tickDownEffectsTask();
        CustomEffectTracker.repeatingEffectsTask();

        registerCommand("giveEffect", new GiveEffectCommand());
        registerCommand("removeEffect", new RemoveEffectCommand());
        registerListener(new SaveEffectsListener(this));
    }

    @Override
    public void onDisable() {
        savedEffectsManager.saveEffectsToConfig(CustomEffectTracker.getCustomEffects());
        savedEffectsConfig.saveConfig();
    }

    public static NMLEffects getInstance() {
        return instance;
    }

    public SavedEffectsManager getSavedEffectsManager() {
        return savedEffectsManager;
    }
}
