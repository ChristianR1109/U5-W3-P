package christian_ragonese.U5_W3_P.controllers;

import christian_ragonese.U5_W3_P.services.EventsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/events")
public class EventsController {

    @Autowired
    private EventsService eventsService;


}
