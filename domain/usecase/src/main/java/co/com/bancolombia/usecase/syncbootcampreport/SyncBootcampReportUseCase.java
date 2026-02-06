package co.com.bancolombia.usecase.syncbootcampreport;

import co.com.bancolombia.model.bootcampreport.BootcampReport;
import co.com.bancolombia.model.bootcampreport.gateways.BootcampReportRepository;
import co.com.bancolombia.model.enums.DomainErrorCode;
import co.com.bancolombia.model.exception.BusinessException;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

@RequiredArgsConstructor
public class SyncBootcampReportUseCase {

    private final BootcampReportRepository bootcampReportRepository;

    public Mono<BootcampReport> execute(BootcampReport report) {
        return Mono.just(report)
            .filter(r -> r.getBootcampId() != null)
            .switchIfEmpty(Mono.error(new BusinessException(DomainErrorCode.BOOTCAMP_ID_REQUIRED)))
            .filter(r -> r.getBootcampId() > 0)
            .switchIfEmpty(Mono.error(new BusinessException(DomainErrorCode.INVALID_BOOTCAMP_ID)))
            .filter(this::hasAtLeastOneField)
            .switchIfEmpty(Mono.error(new BusinessException(DomainErrorCode.AT_LEAST_ONE_FIELD_REQUIRED)))
            .flatMap(bootcampReportRepository::upsert);
    }

    private boolean hasAtLeastOneField(BootcampReport report) {
        return report.getCapacityCount() != null
            || report.getTechnologyCount() != null
            || report.getRegisteredPeople() != null;
    }
}
