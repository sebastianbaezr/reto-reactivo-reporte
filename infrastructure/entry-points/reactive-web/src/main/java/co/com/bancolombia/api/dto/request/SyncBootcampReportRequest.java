package co.com.bancolombia.api.dto.request;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.Min;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder(toBuilder = true)
public class SyncBootcampReportRequest {

    @JsonProperty("capacity_count")
    @Min(value = 0, message = "Capacity count must be non-negative")
    private Integer capacityCount;

    @JsonProperty("technology_count")
    @Min(value = 0, message = "Technology count must be non-negative")
    private Integer technologyCount;

    @JsonProperty("registered_people")
    @Min(value = 0, message = "Registered people must be non-negative")
    private Integer registeredPeople;
}
