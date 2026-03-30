package org.homework.springhomework003.Controller;

import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import org.apache.ibatis.javassist.NotFoundException;
import org.homework.springhomework003.Model.entity.Event;
import org.homework.springhomework003.Model.entity.Venue;
import org.homework.springhomework003.Model.request.VenueRequest;
import org.homework.springhomework003.Model.response.ApiResponse;
import org.homework.springhomework003.Service.EventService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.List;

@RestController
@RequestMapping("api/v1/events")
@RequiredArgsConstructor
public class EventController {
    private final EventService eventService;
    @GetMapping()
    @Operation(summary = "Get all events")
    public ResponseEntity<ApiResponse<List<Event>>> getAllEvent(@RequestParam(defaultValue = "1") Integer page, @RequestParam(defaultValue = "10") Integer size ) {
        List<Event> event = null;
        try {
            event = eventService.getAllEvent(page,size);
            if (event == null) {
                throw new NotFoundException("Not found venue");
            }
            System.out.println(event);
            ApiResponse<List<Event>> response = ApiResponse.<List<Event>>builder().success(true).status(HttpStatus.OK).message("Get all venue succesful").payload(event).timestamp(Instant.now()).build();
            return ResponseEntity.ok(response);
        } catch (NotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ApiResponse.<List<Event>>builder().success(false).status(HttpStatus.NOT_FOUND).message(e.getMessage()).payload(null).timestamp(Instant.now()).build());
        }
    }

    @GetMapping("/{event-id}")
    @Operation(summary = "Get event by Id")
    public ResponseEntity<ApiResponse<Event>> getEventById(@PathVariable("event-id") Long eventId){
        try {
            Event event = eventService.getEventById(eventId);
            if (event == null){
                throw new NotFoundException("Not found venue");
            }
            ApiResponse<Event> response = ApiResponse.<Event>builder().success(true).status(HttpStatus.OK).message("Get event by id succesful").payload(event).timestamp(Instant.now()).build();
            return ResponseEntity.ok(response);
        } catch (NotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ApiResponse.<Event>builder().success(false).status(HttpStatus.NOT_FOUND).message(e.getMessage()).payload(null).timestamp(Instant.now()).build());
        }
    }

//    @PostMapping
//    @Operation(summary = "Add new event")
//    public ResponseEntity<ApiResponse<Event>> addNewEvent(@RequestBody VenueRequest request){
//        try {
//            Venue venue = venueService.addNewVenue(request);
//            if (venue == null){
//                throw new NotFoundException("Not found venue");
//            }
//            ApiResponse<Venue> response = ApiResponse.<Venue>builder().success(true).status(HttpStatus.OK).message("Get all venue succesful").payload(venue).timestamp(Instant.now()).build();
//            return ResponseEntity.ok(response);
//        } catch (NotFoundException e) {
//            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ApiResponse.<Venue>builder().success(false).status(HttpStatus.NOT_FOUND).message(e.getMessage()).payload(null).timestamp(Instant.now()).build());
//        }
//    }

}
