package co.com.bancolombia.api.mapper;

import co.com.bancolombia.api.dto.request.SyncBootcampReportRequest;
import co.com.bancolombia.api.dto.response.BootcampReportResponse;
import co.com.bancolombia.model.bootcampreport.BootcampReport;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface BootcampReportMapper {

    @Mapping(target = "bootcampId", source = "bootcampId")
    BootcampReport toDomain(Long bootcampId, SyncBootcampReportRequest request);

    BootcampReportResponse toResponse(BootcampReport entity);
}
