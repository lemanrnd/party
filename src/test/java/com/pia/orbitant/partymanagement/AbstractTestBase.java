package com.pia.orbitant.partymanagement;

import com.pia.orbitant.partymanagement.databuilder.util.ConfigUtil;
import io.zonky.test.db.AutoConfigureEmbeddedDatabase;
import org.junit.jupiter.api.TestInstance;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.kafka.test.context.EmbeddedKafka;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import static io.zonky.test.db.AutoConfigureEmbeddedDatabase.DatabaseProvider.ZONKY;

/**
 * Base class to provide needed common attributes/methods for tests.
 */
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
@SpringBootTest(
        webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT,
        classes = Application.class)
@AutoConfigureMockMvc
@AutoConfigureEmbeddedDatabase(provider = ZONKY)
@EmbeddedKafka(
        partitions = 1,
        brokerProperties = {ConfigUtil.EMBEDDED_KAFKA_LISTENER,
                ConfigUtil.EMBEDDED_KAFKA_LISTENER_PORT})
@ActiveProfiles("junit")
@DirtiesContext
public abstract class AbstractTestBase {

    @Autowired
    protected MockMvc mvc;

}
