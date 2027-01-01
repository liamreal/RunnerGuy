package com.liamreal.systems;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import com.liamreal.ecs.EntityManager;
import com.liamreal.events.Event;

public class EventSystem {
    private final List<Event> events;

    public EventSystem() {
        this.events = new ArrayList<>();
    }

    public void add(Event event) {
        if (event == null) { throw new IllegalArgumentException("Event is null!"); }
        this.events.add(event);
    }

    public void clear() {
        this.events.clear();
    }

    // run each event and remove it from the list
    public void run(EntityManager entityManager) {
        Iterator<Event> eventsIt = events.iterator();
        while(eventsIt.hasNext()) {
            Event e = eventsIt.next();
            // only run if not complete
            if (!e.isComplete()) { e.run(entityManager); }
            // if complete remove
            if (e.isComplete()) { eventsIt.remove(); }
        }
    }
}
