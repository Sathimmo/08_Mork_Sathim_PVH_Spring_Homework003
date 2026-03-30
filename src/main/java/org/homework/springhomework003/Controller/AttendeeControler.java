package org.homework.springhomework003.Controller;

import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import org.apache.ibatis.javassist.NotFoundException;
import org.homework.springhomework003.Model.entity.Attendee;
import org.homework.springhomework003.Model.entity.Venue;
import org.homework.springhomework003.Model.request.AttendeeRequest;
import org.homework.springhomework003.Model.request.VenueRequest;
import org.homework.springhomework003.Model.response.ApiResponse;
import org.homework.springhomework003.Service.AttendeeService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.List;

@RestController
@RequestMapping("api/vi/attendees")
@RequiredArgsConstructor
public class AttendeeControler {
    private final AttendeeService attendeeService;

    @GetMapping()
    @Operation(summary = "Get all attendees")
    public ResponseEntity<ApiResponse<List<Attendee>>> getAllAttendees(@RequestParam(defaultValue = "1") Integer page, @RequestParam(defaultValue = "10") Integer size ) {
        List<Attendee> attendee = null;
        try {
            attendee = attendeeService.getAllAttendees(page,size);
            if (attendee == null) {
                throw new NotFoundException("Not found venue");
            }
            System.out.println(attendee);
            ApiResponse<List<Attendee>> response = ApiResponse.<List<Attendee>>builder().success(true).status(HttpStatus.OK).message("Get all attendees successful").payload(attendee).timestamp(Instant.now()).build();
            return ResponseEntity.ok(response);
        } catch (NotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ApiResponse.<List<Attendee>>builder().success(false).status(HttpStatus.NOT_FOUND).message(e.getMessage()).payload(null).timestamp(Instant.now()).build());
        }
    }

    @GetMapping("/{attendee-id}")
    @Operation(summary = "Get attendee by id")
    public ResponseEntity<ApiResponse<Attendee>> getAttendeeById(@PathVariable("attendee-id") Long attendeeId){
        try {
            Attendee attendee = attendeeService.getAttendeeById(attendeeId);
            if (attendee == null){
                throw new NotFoundException("Not found attendee");
            }
            ApiResponse<Attendee> response = ApiResponse.<Attendee>builder().success(true).status(HttpStatus.OK).message("Get all attendee successful").payload(attendee).timestamp(Instant.now()).build();
            return ResponseEntity.ok(response);
        } catch (NotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ApiResponse.<Attendee>builder().success(false).status(HttpStatus.NOT_FOUND).message(e.getMessage()).payload(null).timestamp(Instant.now()).build());
        }
    }

    @PostMapping
    @Operation(summary = "Add new attendee")
    public ResponseEntity<ApiResponse<Attendee>> addNewAttendee(@RequestBody AttendeeRequest request){
        try {
            Attendee attendee = attendeeService.addNewAttendee(request);
            if (attendee == null){
                throw new NotFoundException("Not found venue");
            }
            ApiResponse<Attendee> response = ApiResponse.<Attendee>builder().success(true).status(HttpStatus.CREATED).message("Add new attendee successful").payload(attendee).timestamp(Instant.now()).build();
            return ResponseEntity.ok(response);
        } catch (NotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ApiResponse.<Attendee>builder().success(false).status(HttpStatus.NOT_FOUND).message(e.getMessage()).payload(null).timestamp(Instant.now()).build());
        }
    }

    @PutMapping("/{attendee-id}")
    @Operation(summary = "Update attendee by id")
    public ResponseEntity<ApiResponse<Attendee>> updateAttendeeById(@PathVariable("attendee-id") Long attendeeId, @RequestBody AttendeeRequest request){
        try {
            Attendee attendee = attendeeService.updateAttendeeById(attendeeId, request);
            if (attendee == null){
                throw new NotFoundException("Not found venue");
            }
            ApiResponse<Attendee> response = ApiResponse.<Attendee>builder().success(true).status(HttpStatus.OK).message("Update attendee successful").payload(attendee).timestamp(Instant.now()).build();
            return ResponseEntity.ok(response);
        } catch (NotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ApiResponse.<Attendee>builder().success(false).status(HttpStatus.NOT_FOUND).message(e.getMessage()).payload(null).timestamp(Instant.now()).build());
        }
    }

    @DeleteMapping("/{attendee-id}")
    @Operation(summary = "Delet attendee by ID")
    public ResponseEntity<ApiResponse<Attendee>> deleteAttendeeById(@PathVariable("attendee-id") Long attendeeId){
        try {
            Attendee attendee = attendeeService.deleteAttendeeById(attendeeId);
            if (attendee == null){
                throw new NotFoundException("Not found attendee");
            }
            ApiResponse<Attendee> response = ApiResponse.<Attendee>builder().success(true).status(HttpStatus.OK).message("Get all venue succesful").payload(attendee).timestamp(Instant.now()).build();
            return ResponseEntity.ok(response);
        } catch (NotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ApiResponse.<Attendee>builder().success(false).status(HttpStatus.NOT_FOUND).message(e.getMessage()).payload(null).timestamp(Instant.now()).build());
        }
    }


}
