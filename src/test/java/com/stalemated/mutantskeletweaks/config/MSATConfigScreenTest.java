package com.stalemated.mutantskeletweaks.config;

import com.stalemated.lib.compat.yacl.SLibTesting;
import com.stalemated.lib.config.InMemoryConfigManager;
import org.junit.jupiter.api.Test;

import java.nio.file.Path;

class MSATConfigScreenTest {
    @Test
    void theConfigScreenBuilds() throws Exception {
        SLibTesting.assertScreenBuilds(
                MSATConfigScreen.builder(null, new InMemoryConfigManager<>(new MSATConfig(), MSATConfig::new, null)),
                Path.of(MSATConfigScreenTest.class.getResource("/assets/mutant_skeleton_armor_tweaks/lang/en_us.json").toURI())
        );
    }
}
