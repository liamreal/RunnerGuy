package com.liamreal.systems;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import com.liamreal.ecs.Event;

public class EventSystem {
    private final List<Event> events;

    public EventSystem() {
        this.events = new ArrayList<>();
    }

    public void add(Event event) {
        this.events.add(event);
    }

    // run each event and remove it from the list
    public void runAll() {
        Iterator<Event> eventsIt = events.iterator();
        while(eventsIt.hasNext()) {
            Event e = eventsIt.next();
            e.run();
            eventsIt.remove();
        }
    }
}
