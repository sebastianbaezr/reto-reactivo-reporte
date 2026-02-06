package co.com.bancolombia.r2dbc.bootcampreport;

import co.com.bancolombia.r2dbc.common.AuditableModelData;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder(toBuilder = true)
@EqualsAndHashCode(callSuper = true)
@Table("bootcamp_reports")
public class BootcampReportData extends AuditableModelData {
    @Id
    private Long bootcampId;
    private Integer capacityCount;
    private Integer technologyCount;
    private Integer registeredPeople;
}
