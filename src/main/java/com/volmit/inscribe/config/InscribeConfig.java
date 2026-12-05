package com.volmit.inscribe.config;

import art.arcane.volmlib.util.config.ConfigDescription;
import art.arcane.volmlib.util.config.ConfigDoc;
import java.util.List;
import java.util.TreeMap;
import java.util.Map;

@ConfigDescription("Inscribe enchantment extraction, application, and pricing.")
public final class InscribeConfig {
    @ConfigDoc("Master switch, language, and update notices.")
    public General general = new General();
    @ConfigDoc("Anonymous bStats usage statistics.")
    public Metrics metrics = new Metrics();
    @ConfigDoc("Startup output.")
    public Presentation presentation = new Presentation();
    @ConfigDoc("Apply file edits without a restart.")
    public HotReload hotReload = new HotReload();
    @ConfigDoc("Diagnostic reports.")
    public Debug debug = new Debug();
    @ConfigDoc("Who can transfer, which items qualify, and how levels combine.")
    public Transfers transfers = new Transfers();
    @ConfigDoc("Default prices and currency.")
    public Pricing pricing = new Pricing();
    @ConfigDoc(value = "Rules per enchantment ID. Unlisted enchantments use the pricing defaults.", compactEntries = true)
    public Map<String, EnchantmentPolicy> enchantments = new TreeMap<>(Map.of(
            "minecraft:binding_curse", new EnchantmentPolicy(false, 100, false, Currency.EXPERIENCE),
            "minecraft:vanishing_curse", new EnchantmentPolicy(false, 100, false, Currency.EXPERIENCE)));

    public static final class General {
        @ConfigDoc("Enable extraction and application.")
        public boolean enabled = true;
        @ConfigDoc("Server language: en_US, a repository locale, or a languages/<id>.toml name.")
        public String language = "en_US";
        @ConfigDoc("Tell players with inscribe.update about new releases.")
        public boolean updateNotifications = true;
    }

    public static final class Metrics {
        @ConfigDoc("Send anonymous usage statistics to bStats.")
        public boolean enabled = true;
    }

    public static final class Presentation {
        @ConfigDoc("Show the startup banner.")
        public boolean splashScreen = true;
    }

    public static final class HotReload {
        @ConfigDoc("Reload inscribe.toml and language files when they change.")
        public boolean enabled = true;
        @ConfigDoc("Milliseconds between file checks, 250 to 60000.")
        public long pollIntervalMillis = 1_000L;
        @ConfigDoc("Milliseconds a changed file must sit unchanged before it reloads, 250 to 60000.")
        public long cooldownMillis = 1_500L;
        @ConfigDoc("Show reload results in the action bar to players with inscribe.config.")
        public boolean notifyOperators = true;
    }

    public static final class Debug {
        @ConfigDoc("Allow /inscribe debug dump to upload reports. Use upload=false to save a report locally.")
        public boolean uploadEnabled = true;
    }

    public static final class Transfers {
        @ConfigDoc("Allow transfers in creative mode.")
        public boolean allowCreative = false;
        @ConfigDoc("Allow levels above the vanilla maximum.")
        public boolean allowUnsafe = false;
        @ConfigDoc("Combine equal levels into the next level, as an anvil does.")
        public boolean mergeEqualLevels = true;
        @ConfigDoc("Raise the item's repair cost on application, as an anvil does.")
        public boolean increaseRepairCost = true;
        @ConfigDoc("Items that allow extraction. Empty allows all.")
        public List<String> extractionMaterials = List.of();
        @ConfigDoc("Items that allow application. Empty allows all.")
        public List<String> applicationMaterials = List.of();
        @ConfigDoc("Extracted book name, with MiniMessage and %player%. Empty keeps the vanilla name.")
        public String bookName = "";
        @ConfigDoc("Extracted book lore, up to 20 lines, with MiniMessage and %player%. Empty adds none.")
        public List<String> bookLore = List.of();
    }

    public static final class Pricing {
        @ConfigDoc("EXPERIENCE (raw points, not levels) or MONEY (Vault).")
        public Currency currency = Currency.EXPERIENCE;
        @ConfigDoc("Fee per extracted enchantment, 0 to 1000000.")
        public int extractionCost = 100;
        @ConfigDoc("Multiply the extraction fee by the enchantment level.")
        public boolean extractionCostPerLevel = false;
        @ConfigDoc("Fee per application, 0 to 1000000.")
        public int applicationCost = 0;
        @ConfigDoc("Multiply the application fee by the total applied levels.")
        public boolean applicationCostPerLevel = false;
        @ConfigDoc("Allow Vault payments on Folia. Enable only if your economy plugin supports Folia.")
        public boolean allowEconomyOnFolia = false;
    }
}
