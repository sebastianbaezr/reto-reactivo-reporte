package co.com.bancolombia.api.dto.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder(toBuilder = true)
public class BootcampReportResponse {

    @JsonProperty("bootcamp_id")
    private Long bootcampId;

    @JsonProperty("capacity_count")
    private Integer capacityCount;

    @JsonProperty("technology_count")
    private Integer technologyCount;

    @JsonProperty("registered_people")
    private Integer registeredPeople;

    @JsonProperty("created_at")
    private LocalDateTime createdAt;

    @JsonProperty("updated_at")
    private LocalDateTime updatedAt;
}
