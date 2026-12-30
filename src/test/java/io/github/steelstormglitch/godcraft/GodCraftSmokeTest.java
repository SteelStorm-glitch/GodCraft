package io.github.steelstormglitch.godcraft;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.jar.JarFile;

import com.electronwill.nightconfig.core.UnmodifiableConfig;
import com.electronwill.nightconfig.toml.TomlParser;
import net.neoforged.fml.common.Mod;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

class GodCraftSmokeTest {
    @Test
    void commonEntryPointStartsWithoutGameOrCredentials() {
        assertEquals("godcraft", GodCraft.class.getAnnotation(Mod.class).value());
        new GodCraft();
    }

    @Test
    void jarContainsEntryPointAndResolvedMetadata() throws IOException {
        try (var jar = new JarFile(System.getProperty("godcraft.jar"))) {
            assertNotNull(jar.getEntry(GodCraft.class.getName().replace('.', '/') + ".class"));
            var metadata = jar.getEntry("META-INF/neoforge.mods.toml");
            assertNotNull(metadata);
            try (var input = jar.getInputStream(metadata)) {
                var toml = new TomlParser().parse(input);
                assertEquals("javafml", toml.get("modLoader"));
                List<UnmodifiableConfig> mods = toml.get("mods");
                assertEquals(1, mods.size());
                assertEquals(GodCraft.MOD_ID, mods.getFirst().get("modId"));
                assertEquals(System.getProperty("godcraft.version"), mods.getFirst().get("version"));

                List<UnmodifiableConfig> dependencies = toml.get("dependencies." + GodCraft.MOD_ID);
                Map<String, String> versions = new HashMap<>();
                for (var dependency : dependencies) {
                    assertEquals("required", dependency.get("type"));
                    assertEquals("BOTH", dependency.get("side"));
                    versions.put(dependency.get("modId"), dependency.get("versionRange"));
                }
                assertEquals(Map.of("minecraft", "[1.21.1]", "neoforge", "[21.1.269]"), versions);
            }
        }
    }
}
