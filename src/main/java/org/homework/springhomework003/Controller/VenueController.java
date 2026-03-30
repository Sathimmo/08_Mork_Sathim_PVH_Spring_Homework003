package org.homework.springhomework003.Controller;

import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import org.apache.ibatis.javassist.NotFoundException;
import org.homework.springhomework003.Model.entity.Venue;
import org.homework.springhomework003.Model.request.VenueRequest;
import org.homework.springhomework003.Model.response.ApiResponse;
import org.homework.springhomework003.Service.VenueService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.ErrorResponse;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.List;


@RestController
@RequestMapping("api/v1/venues")
@RequiredArgsConstructor
public class VenueController {
    private final VenueService venueService;

    @GetMapping()
    @Operation(summary = "Get all venues")
    public ResponseEntity<ApiResponse<List<Venue>>> getAllVenue(@RequestParam(defaultValue = "1") Integer page, @RequestParam(defaultValue = "10") Integer size ) {
        List<Venue> venue = null;
        try {
            venue = venueService.getAllVenue(page,size);
            if (venue == null) {
                throw new NotFoundException("Not found venue");
            }
            System.out.println(venue);
            ApiResponse<List<Venue>> response = ApiResponse.<List<Venue>>builder().success(true).status(HttpStatus.OK).message("Get all venue succesful").payload(venue).timestamp(Instant.now()).build();
            return ResponseEntity.ok(response);
        } catch (NotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ApiResponse.<List<Venue>>builder().success(false).status(HttpStatus.NOT_FOUND).message(e.getMessage()).payload(venue).timestamp(Instant.now()).build());
        }
    }

    @GetMapping("/{venue-id}")
    @Operation(summary = "Get venue by id")
    public ResponseEntity<ApiResponse<Venue>> getVenueById(@PathVariable("venue-id") Long venueId){
        try {
            Venue venue = venueService.getVenueById(venueId);
            if (venue == null){
                throw new NotFoundException("Not found venue");
            }
            ApiResponse<Venue> response = ApiResponse.<Venue>builder().success(true).status(HttpStatus.OK).message("Get all venue succesful").payload(venue).timestamp(Instant.now()).build();
            return ResponseEntity.ok(response);
        } catch (NotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ApiResponse.<Venue>builder().success(false).status(HttpStatus.NOT_FOUND).message(e.getMessage()).payload(null).timestamp(Instant.now()).build());
        }
    }

    @PostMapping
    @Operation(summary = "Add new venue")
    public ResponseEntity<ApiResponse<Venue>> addNewVenue(@RequestBody VenueRequest request){
        try {
            Venue venue = venueService.addNewVenue(request);
            if (venue == null){
                throw new NotFoundException("Not found venue");
            }
            ApiResponse<Venue> response = ApiResponse.<Venue>builder().success(true).status(HttpStatus.OK).message("Get all venue succesful").payload(venue).timestamp(Instant.now()).build();
            return ResponseEntity.ok(response);
        } catch (NotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ApiResponse.<Venue>builder().success(false).status(HttpStatus.NOT_FOUND).message(e.getMessage()).payload(null).timestamp(Instant.now()).build());
        }
    }

    @PutMapping("/{venue-id}")
    @Operation(summary = "Update venue by id")
    public ResponseEntity<ApiResponse<Venue>> updateVenueById(@PathVariable("venue-id") Long venueId, @RequestBody VenueRequest request){
        try {
            Venue venue = venueService.updateVenueById(venueId, request);
            if (venue == null){
                throw new NotFoundException("Not found venue");
            }
            ApiResponse<Venue> response = ApiResponse.<Venue>builder().success(true).status(HttpStatus.OK).message("Get all venue succesful").payload(venue).timestamp(Instant.now()).build();
            return ResponseEntity.ok(response);
        } catch (NotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ApiResponse.<Venue>builder().success(false).status(HttpStatus.NOT_FOUND).message(e.getMessage()).payload(null).timestamp(Instant.now()).build());
        }
    }

    @DeleteMapping("/{venue-id}")
    @Operation(summary = "Delet venue by ID")
    public ResponseEntity<ApiResponse<Venue>> deleteVenueById(@PathVariable("venue-id") Long venueId){
        try {
            Venue venue = venueService.deleteVenueById(venueId);
            if (venue == null){
                throw new NotFoundException("Not found venue");
            }
            ApiResponse<Venue> response = ApiResponse.<Venue>builder().success(true).status(HttpStatus.OK).message("Get all venue succesful").payload(venue).timestamp(Instant.now()).build();
            return ResponseEntity.ok(response);
        } catch (NotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ApiResponse.<Venue>builder().success(false).status(HttpStatus.NOT_FOUND).message(e.getMessage()).payload(null).timestamp(Instant.now()).build());
        }
    }
}
