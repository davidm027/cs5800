package model.task;

import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;

public class StatusUpdate {

    private final String updateMessage;
    private final Instant timestamp;

    public StatusUpdate(String updateMessage) {
        this.timestamp = Instant.now();
        this.updateMessage = updateMessage;
    }

    public StatusUpdate(Instant timestamp, String updateMessage) {
        this.timestamp = timestamp;
        this.updateMessage = updateMessage;
    }

    public Instant getTimestamp() {
        return this.timestamp;
    }

    public String getUpdateMessage() {
        return this.updateMessage;
    }

    public String printTimestamp() {
        String format = "EEEE, MMMM d, u 'at' h:mma";
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern(format)
            .withZone(ZoneId.systemDefault());
        return formatter.format(this.getTimestamp());
    }

    public String toString() {
        return "UPDATE: " + this.getUpdateMessage() + "\n" +
            "    TIME: " + this.printTimestamp();
    }

}
