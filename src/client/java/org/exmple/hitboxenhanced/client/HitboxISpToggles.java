package org.exmple.hitboxenhanced.client;

import com.mojang.logging.LogUtils;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.EntityType;
import org.slf4j.Logger;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Properties;

public final class HitboxISpToggles {
    private static final Logger LOGGER = LogUtils.getLogger();
    private static final Path CONFIG_PATH = FabricLoader.getInstance().getConfigDir().resolve("hitboxenhanced-whitelist.properties");

    // ISP means Improved Sensory Perception (not ESP wallhack behavior).
    public static boolean HitboxISP = true;

    // GlobalISP forces every Entity.isInvisible() check to behave as visible.
    public static boolean GlobalISP = true;

    // Whitelist mode: only entity types set to true can use ISP logic.
    private static final Map<EntityType<?>, Boolean> ENTITY_ISP_WHITELIST = createEntityWhitelist();

    private static Map<EntityType<?>, Boolean> createEntityWhitelist() {
        Map<EntityType<?>, Boolean> whitelist = new LinkedHashMap<>();

        whitelist.put(EntityType.ACACIA_BOAT, false);
        whitelist.put(EntityType.ACACIA_CHEST_BOAT, false);
        whitelist.put(EntityType.ALLAY, false);
        whitelist.put(EntityType.AREA_EFFECT_CLOUD, false);
        whitelist.put(EntityType.ARMADILLO, false);
        whitelist.put(EntityType.ARMOR_STAND, false);
        whitelist.put(EntityType.ARROW, false);
        whitelist.put(EntityType.AXOLOTL, false);
        whitelist.put(EntityType.BAMBOO_CHEST_RAFT, false);
        whitelist.put(EntityType.BAMBOO_RAFT, false);
        whitelist.put(EntityType.BAT, false);
        whitelist.put(EntityType.BEE, false);
        whitelist.put(EntityType.BIRCH_BOAT, false);
        whitelist.put(EntityType.BIRCH_CHEST_BOAT, false);
        whitelist.put(EntityType.BLAZE, false);
        whitelist.put(EntityType.BLOCK_DISPLAY, false);
        whitelist.put(EntityType.BOGGED, false);
        whitelist.put(EntityType.BREEZE, false);
        whitelist.put(EntityType.BREEZE_WIND_CHARGE, false);
        whitelist.put(EntityType.CAMEL, false);
        whitelist.put(EntityType.CAMEL_HUSK, false);
        whitelist.put(EntityType.CAT, false);
        whitelist.put(EntityType.CAVE_SPIDER, false);
        whitelist.put(EntityType.CHERRY_BOAT, false);
        whitelist.put(EntityType.CHERRY_CHEST_BOAT, false);
        whitelist.put(EntityType.CHEST_MINECART, false);
        whitelist.put(EntityType.CHICKEN, false);
        whitelist.put(EntityType.COD, false);
        whitelist.put(EntityType.COPPER_GOLEM, false);
        whitelist.put(EntityType.COMMAND_BLOCK_MINECART, false);
        whitelist.put(EntityType.COW, false);
        whitelist.put(EntityType.CREAKING, false);
        whitelist.put(EntityType.CREEPER, false);
        whitelist.put(EntityType.DARK_OAK_BOAT, false);
        whitelist.put(EntityType.DARK_OAK_CHEST_BOAT, false);
        whitelist.put(EntityType.DOLPHIN, false);
        whitelist.put(EntityType.DONKEY, false);
        whitelist.put(EntityType.DRAGON_FIREBALL, false);
        whitelist.put(EntityType.DROWNED, false);
        whitelist.put(EntityType.EGG, false);
        whitelist.put(EntityType.ELDER_GUARDIAN, false);
        whitelist.put(EntityType.ENDERMAN, false);
        whitelist.put(EntityType.ENDERMITE, false);
        whitelist.put(EntityType.ENDER_DRAGON, false);
        whitelist.put(EntityType.ENDER_PEARL, false);
        whitelist.put(EntityType.END_CRYSTAL, false);
        whitelist.put(EntityType.EVOKER, false);
        whitelist.put(EntityType.EVOKER_FANGS, false);
        whitelist.put(EntityType.EXPERIENCE_BOTTLE, false);
        whitelist.put(EntityType.EXPERIENCE_ORB, false);
        whitelist.put(EntityType.EYE_OF_ENDER, false);
        whitelist.put(EntityType.FALLING_BLOCK, false);
        whitelist.put(EntityType.FIREBALL, false);
        whitelist.put(EntityType.FIREWORK_ROCKET, false);
        whitelist.put(EntityType.FOX, false);
        whitelist.put(EntityType.FROG, false);
        whitelist.put(EntityType.FURNACE_MINECART, false);
        whitelist.put(EntityType.GHAST, false);
        whitelist.put(EntityType.HAPPY_GHAST, false);
        whitelist.put(EntityType.GIANT, false);
        whitelist.put(EntityType.GLOW_ITEM_FRAME, false);
        whitelist.put(EntityType.GLOW_SQUID, false);
        whitelist.put(EntityType.GOAT, false);
        whitelist.put(EntityType.GUARDIAN, false);
        whitelist.put(EntityType.HOGLIN, false);
        whitelist.put(EntityType.HOPPER_MINECART, false);
        whitelist.put(EntityType.HORSE, false);
        whitelist.put(EntityType.HUSK, false);
        whitelist.put(EntityType.ILLUSIONER, false);
        whitelist.put(EntityType.INTERACTION, false);
        whitelist.put(EntityType.IRON_GOLEM, false);
        whitelist.put(EntityType.ITEM, false);
        whitelist.put(EntityType.ITEM_DISPLAY, false);
        whitelist.put(EntityType.ITEM_FRAME, false);
        whitelist.put(EntityType.JUNGLE_BOAT, false);
        whitelist.put(EntityType.JUNGLE_CHEST_BOAT, false);
        whitelist.put(EntityType.LEASH_KNOT, false);
        whitelist.put(EntityType.LIGHTNING_BOLT, false);
        whitelist.put(EntityType.LLAMA, false);
        whitelist.put(EntityType.LLAMA_SPIT, false);
        whitelist.put(EntityType.MAGMA_CUBE, false);
        whitelist.put(EntityType.MANGROVE_BOAT, false);
        whitelist.put(EntityType.MANGROVE_CHEST_BOAT, false);
        whitelist.put(EntityType.MANNEQUIN, false);
        whitelist.put(EntityType.MARKER, false);
        whitelist.put(EntityType.MINECART, false);
        whitelist.put(EntityType.MOOSHROOM, false);
        whitelist.put(EntityType.MULE, false);
        whitelist.put(EntityType.NAUTILUS, false);
        whitelist.put(EntityType.OAK_BOAT, false);
        whitelist.put(EntityType.OAK_CHEST_BOAT, false);
        whitelist.put(EntityType.OCELOT, false);
        whitelist.put(EntityType.OMINOUS_ITEM_SPAWNER, false);
        whitelist.put(EntityType.PAINTING, false);
        whitelist.put(EntityType.PALE_OAK_BOAT, false);
        whitelist.put(EntityType.PALE_OAK_CHEST_BOAT, false);
        whitelist.put(EntityType.PANDA, false);
        whitelist.put(EntityType.PARCHED, false);
        whitelist.put(EntityType.PARROT, false);
        whitelist.put(EntityType.PHANTOM, false);
        whitelist.put(EntityType.PIG, false);
        whitelist.put(EntityType.PIGLIN, false);
        whitelist.put(EntityType.PIGLIN_BRUTE, false);
        whitelist.put(EntityType.PILLAGER, false);
        whitelist.put(EntityType.POLAR_BEAR, false);
        whitelist.put(EntityType.SPLASH_POTION, false);
        whitelist.put(EntityType.LINGERING_POTION, false);
        whitelist.put(EntityType.PUFFERFISH, false);
        whitelist.put(EntityType.RABBIT, false);
        whitelist.put(EntityType.RAVAGER, false);
        whitelist.put(EntityType.SALMON, false);
        whitelist.put(EntityType.SHEEP, false);
        whitelist.put(EntityType.SHULKER, false);
        whitelist.put(EntityType.SHULKER_BULLET, false);
        whitelist.put(EntityType.SILVERFISH, false);
        whitelist.put(EntityType.SKELETON, false);
        whitelist.put(EntityType.SKELETON_HORSE, false);
        whitelist.put(EntityType.SLIME, false);
        whitelist.put(EntityType.SMALL_FIREBALL, false);
        whitelist.put(EntityType.SNIFFER, false);
        whitelist.put(EntityType.SNOWBALL, false);
        whitelist.put(EntityType.SNOW_GOLEM, false);
        whitelist.put(EntityType.SPAWNER_MINECART, false);
        whitelist.put(EntityType.SPECTRAL_ARROW, false);
        whitelist.put(EntityType.SPIDER, false);
        whitelist.put(EntityType.SPRUCE_BOAT, false);
        whitelist.put(EntityType.SPRUCE_CHEST_BOAT, false);
        whitelist.put(EntityType.SQUID, false);
        whitelist.put(EntityType.STRAY, false);
        whitelist.put(EntityType.STRIDER, false);
        whitelist.put(EntityType.TADPOLE, false);
        whitelist.put(EntityType.TEXT_DISPLAY, false);
        whitelist.put(EntityType.TNT, false);
        whitelist.put(EntityType.TNT_MINECART, false);
        whitelist.put(EntityType.TRADER_LLAMA, false);
        whitelist.put(EntityType.TRIDENT, false);
        whitelist.put(EntityType.TROPICAL_FISH, false);
        whitelist.put(EntityType.TURTLE, false);
        whitelist.put(EntityType.VEX, false);
        whitelist.put(EntityType.VILLAGER, false);
        whitelist.put(EntityType.VINDICATOR, false);
        whitelist.put(EntityType.WANDERING_TRADER, false);
        whitelist.put(EntityType.WARDEN, false);
        whitelist.put(EntityType.WIND_CHARGE, false);
        whitelist.put(EntityType.WITCH, false);
        whitelist.put(EntityType.WITHER, false);
        whitelist.put(EntityType.WITHER_SKELETON, false);
        whitelist.put(EntityType.WITHER_SKULL, false);
        whitelist.put(EntityType.WOLF, false);
        whitelist.put(EntityType.ZOGLIN, false);
        whitelist.put(EntityType.ZOMBIE, false);
        whitelist.put(EntityType.ZOMBIE_HORSE, false);
        whitelist.put(EntityType.ZOMBIE_NAUTILUS, false);
        whitelist.put(EntityType.ZOMBIE_VILLAGER, false);
        whitelist.put(EntityType.ZOMBIFIED_PIGLIN, false);
        whitelist.put(EntityType.PLAYER, true);
        whitelist.put(EntityType.FISHING_BOBBER, false);

        return whitelist;
    }

    public static boolean isEntityTypeIspEnabled(EntityType<?> entityType) {
        return Boolean.TRUE.equals(ENTITY_ISP_WHITELIST.get(entityType));
    }

    public static void setEntityTypeIspEnabled(EntityType<?> entityType, boolean enabled) {
        ENTITY_ISP_WHITELIST.put(entityType, enabled);
        saveWhitelistToDisk();
    }

    public static Map<EntityType<?>, Boolean> getEntityWhitelistSnapshot() {
        return Collections.unmodifiableMap(new LinkedHashMap<>(ENTITY_ISP_WHITELIST));
    }

    public static void loadWhitelistFromDisk() {
        if (!Files.isRegularFile(CONFIG_PATH)) {
            return;
        }

        Properties properties = new Properties();
        try (InputStream inputStream = Files.newInputStream(CONFIG_PATH)) {
            properties.load(inputStream);
        } catch (IOException exception) {
            LOGGER.warn("Failed to read whitelist config: {}", CONFIG_PATH, exception);
            return;
        }

        for (EntityType<?> entityType : ENTITY_ISP_WHITELIST.keySet()) {
            Identifier id = BuiltInRegistries.ENTITY_TYPE.getKey(entityType);
            String value = properties.getProperty(id.toString());
            if (value == null) {
                continue;
            }

            if ("true".equalsIgnoreCase(value) || "false".equalsIgnoreCase(value)) {
                ENTITY_ISP_WHITELIST.put(entityType, Boolean.parseBoolean(value));
            }
        }
    }

    public static void saveWhitelistToDisk() {
        Properties properties = new Properties();
        for (Map.Entry<EntityType<?>, Boolean> entry : ENTITY_ISP_WHITELIST.entrySet()) {
            Identifier id = BuiltInRegistries.ENTITY_TYPE.getKey(entry.getKey());
            properties.setProperty(id.toString(), Boolean.toString(entry.getValue()));
        }

        try {
            Files.createDirectories(CONFIG_PATH.getParent());
            try (OutputStream outputStream = Files.newOutputStream(CONFIG_PATH)) {
                properties.store(outputStream, "HitboxEnhanced whitelist");
            }
        } catch (IOException exception) {
            LOGGER.warn("Failed to write whitelist config: {}", CONFIG_PATH, exception);
        }
    }

    private HitboxISpToggles() {
    }
}

