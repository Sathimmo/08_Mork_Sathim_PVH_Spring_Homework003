package org.homework.springhomework003.Model.request;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.homework.springhomework003.Model.entity.Venue;

import java.time.LocalDate;
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class EventRequest {
    private String eventName;
    private LocalDate eventDate;
    private Venue venue;
}
