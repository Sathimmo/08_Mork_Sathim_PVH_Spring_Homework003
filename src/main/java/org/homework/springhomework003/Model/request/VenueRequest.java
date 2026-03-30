package org.homework.springhomework003.Model.request;

import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class VenueRequest {
    private String venueName;
    @NonNull
    @NotBlank
    private String location;
}
