package com.cpan228.World.Cup.Event.Hub.controllers;

import com.cpan228.World.Cup.Event.Hub.model.Match;
import com.cpan228.World.Cup.Event.Hub.model.WatchEvent;
import com.cpan228.World.Cup.Event.Hub.service.MatchService;
import com.cpan228.World.Cup.Event.Hub.service.WatchEventService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class WatchEventController {
    // Fields
    private final WatchEventService watchEventService;
    private final MatchService matchService;

    // Constructor
    public WatchEventController(WatchEventService watchEventService, MatchService matchService) {
        this.watchEventService = watchEventService;
        this.matchService = matchService;
    }

    // a GET Mapping for displaying the form
    @GetMapping("/create-event")
    public String showCreateEventForm(Model model) {
        model.addAttribute("watchEvent", new WatchEvent());
        model.addAttribute("matches", matchService.getMatchList()); 
        return "create-event";
    }

    // a POST Mapping for processing the form submission
    @PostMapping("/create-event")
    public String processCreateEvent(@ModelAttribute("watchEvent") WatchEvent watchEvent, @RequestParam("matchId") int matchId) {
        // Finding the match using match Id from the form
        Match selectedMatch = matchService.getMatchList().stream()
            .filter(m -> m.getId().equals(matchId))
            .findFirst()
            .orElse(null);

        // set the watch event's associated match object to the the selected match
        watchEvent.setMatch(selectedMatch);
        // Save to in memory list
        watchEventService.addEvent(watchEvent);
        // Redirect to events
        return "redirect:/events";
    }

    // a GET Mapping for listing all events
    @GetMapping("/events")
    public String showEventsList(Model model) {
        model.addAttribute("events", watchEventService.getAllEvents());
        return "events";
    }
}