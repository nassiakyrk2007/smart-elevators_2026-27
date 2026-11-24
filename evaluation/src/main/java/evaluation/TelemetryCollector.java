package evaluation;

import java.util.ArrayList;
import java.util.List;

public class TelemetryCollector {

    private final List<TelemetryEvent> events = new ArrayList<>();

    public synchronized void record(TelemetryEvent event) {
        if (event == null) {
            throw new IllegalArgumentException("Event must not be null.");
        }
        events.add(event);
    }

    public synchronized List<TelemetryEvent> getEvents() {
        return List.copyOf(events);
    }

    public synchronized int size() {
        return events.size();
    }

    public synchronized void clear() {
        events.clear();
    }
}

