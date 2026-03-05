package com.pia.orbitant.partymanagement.handler;

import com.pia.orbitant.partymanagement.Application;
import io.zonky.test.db.AutoConfigureEmbeddedDatabase;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.system.CapturedOutput;
import org.springframework.boot.test.system.OutputCaptureExtension;
import org.springframework.test.context.ActiveProfiles;

import static io.zonky.test.db.AutoConfigureEmbeddedDatabase.DatabaseProvider.ZONKY;

@ExtendWith({OutputCaptureExtension.class})
@TestInstance(TestInstance.Lifecycle.PER_METHOD)
@SpringBootTest(classes = {Application.class}, webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@ActiveProfiles("junit")
@AutoConfigureEmbeddedDatabase(provider = ZONKY)
class BannerTest {

    private static final String[] BANNER = {
            " ____    _   _                 _",
            "|  _ \\  | \\ | |   ___  __  __ | |",
            "| | | | |  \\| |  / _ \\ \\ \\/ / | __|",
            "| |_| | | |\\  | |  __/  >  <  | |_",
            "|____/  |_| \\_|  \\___| /_/\\_\\  \\__|",
            "======================================================================"
    };

    static {
        System.setProperty("jasypt.encryptor.password", "pc");
    }

    @Test
    void givenOrbitantBanner_whenApplicationRuns_thenBannerIsPrintedToConsoleOutput(CapturedOutput output) {
        for (String bannerLine : BANNER) {
            Assertions.assertTrue(output.getOut().contains(bannerLine));
        }
        Assertions.assertTrue(output.getOut().contains("Implementation-Title"));
        Assertions.assertTrue(output.getOut().contains("Implementation-Version"));
        Assertions.assertTrue(output.getOut().contains("Spring-Boot"));
        Assertions.assertTrue(output.getOut().contains("Build-Jdk-Spec"));
    }
}
