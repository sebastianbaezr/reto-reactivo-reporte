package co.com.bancolombia.model.bootcampreport;

import co.com.bancolombia.model.common.AuditableModel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder(toBuilder = true)
@EqualsAndHashCode(callSuper = true)
public class BootcampReport extends AuditableModel {
    private Long bootcampId;
    private Integer capacityCount;
    private Integer technologyCount;
    private Integer registeredPeople;
}
