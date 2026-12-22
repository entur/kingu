package org.entur.kingu.repository;

import jakarta.persistence.EntityManager;
import org.apache.camel.test.spring.junit5.CamelSpringBootTest;
import org.apache.camel.test.spring.junit5.UseAdviceWith;
import org.entur.kingu.TestApp;
import org.entur.kingu.model.StopPlace;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.springframework.transaction.support.TransactionTemplate;
import org.testcontainers.containers.PubSubEmulatorContainer;
import org.testcontainers.junit.jupiter.Testcontainers;
import org.testcontainers.utility.DockerImageName;

import java.time.LocalDateTime;
import java.time.ZoneId;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Tiamat stores Instant values in timestamp-without-time-zone columns as JVM-local time (it registers
 * Jsr310JpaConverters, and runs in Europe/Oslo). Kingu must read them the same way.
 */
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.NONE, classes = TestApp.class)
@CamelSpringBootTest
@UseAdviceWith
@ActiveProfiles({"test", "local-blobstore", "default", "google-pubsub-autocreate"})
@Testcontainers
class InstantColumnTimeZoneTest {

    private static PubSubEmulatorContainer pubSubEmulatorContainer;

    @Autowired
    private EntityManager entityManager;

    @Autowired
    private TransactionTemplate transactionTemplate;

    @BeforeAll
    static void init() {
        pubSubEmulatorContainer = new PubSubEmulatorContainer(
                DockerImageName.parse("gcr.io/google.com/cloudsdktool/cloud-sdk:emulators")
        );
        pubSubEmulatorContainer.start();
    }

    @AfterAll
    static void tearDown() {
        pubSubEmulatorContainer.stop();
    }

    @DynamicPropertySource
    static void pubSubProperties(DynamicPropertyRegistry registry) {
        registry.add("spring.cloud.gcp.pubsub.emulator-host", pubSubEmulatorContainer::getEmulatorEndpoint);
        registry.add("camel.component.google-pubsub.endpoint", pubSubEmulatorContainer::getEmulatorEndpoint);
    }

    @Test
    void readsTimestampColumnsAsJvmLocalTime() {
        transactionTemplate.executeWithoutResult(status -> entityManager.createNativeQuery(
                "insert into stop_place (id, netex_id, version, created, changed, from_date) " +
                        "values (nextval('stop_place_seq'), 'NSR:StopPlace:9001', 1, " +
                        "'2026-12-21 13:31:04.751', '2026-06-21 14:00:00', '2026-12-21 13:31:04.751')")
                .executeUpdate());

        StopPlace stopPlace = transactionTemplate.execute(status -> entityManager
                .createQuery("select s from StopPlace s where s.netexId = 'NSR:StopPlace:9001'", StopPlace.class)
                .getSingleResult());

        assertEquals(localTime("2026-12-21T13:31:04.751"), stopPlace.getCreated(), "winter value");
        assertEquals(localTime("2026-06-21T14:00:00"), stopPlace.getChanged(), "summer value");
        assertEquals(localTime("2026-12-21T13:31:04.751"), stopPlace.getValidBetween().getFromDate(), "embedded validity");
    }

    private static java.time.Instant localTime(String wallTime) {
        return LocalDateTime.parse(wallTime).atZone(ZoneId.systemDefault()).toInstant();
    }
}
