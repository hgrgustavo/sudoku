package br.com.dio.service;

import java.util.*;

import static br.com.dio.service.Event.CLEAR_SPACE;

public class Notifier {
    private final Map<Event, List<EventListener>> listeners = new HashMap<>(){{
        put(CLEAR_SPACE, new ArrayList<>());
    }};

    public void subscribe(final Event eventType, EventListener listener) {
        var selectedListeners = listeners.get(eventType);
        selectedListeners.add(listener);
    }

    public void notify(final Event eventType) {
        listeners.get(eventType)
                 .forEach(l -> l.update(eventType));
    }
}