package model.task;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import java.time.Instant;
import org.junit.jupiter.api.Test;

class StatusUpdateTest {

    @Test
    void testNewStatusUpdate() {
        StatusUpdate update = new StatusUpdate("Initial draft created");

        assertEquals("Initial draft created", update.getUpdateMessage());
        assertNotNull(update.getTimestamp());
    }

    @Test
    void testNewStatusUpdateWithCustomInstant() {
        Instant when = Instant.parse("2025-12-13T21:49:00Z");
        StatusUpdate update = new StatusUpdate(when, "Rebased branch");
        assertEquals("Rebased branch", update.getUpdateMessage());
        assertEquals(when, update.getTimestamp());
    }

    @Test
    void testPrintTimestamp() {
        StatusUpdate update = new StatusUpdate("Initial draft created");
        String pretty = update.printTimestamp();
        assertNotNull(pretty);
        assertFalse(pretty.isBlank());
    }
}
