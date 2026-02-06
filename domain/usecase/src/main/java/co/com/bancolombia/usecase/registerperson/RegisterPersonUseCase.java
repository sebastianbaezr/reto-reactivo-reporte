package co.com.bancolombia.usecase.registerperson;

import co.com.bancolombia.model.bootcampreport.BootcampReport;
import co.com.bancolombia.model.bootcampreport.gateways.BootcampReportRepository;
import co.com.bancolombia.model.enums.DomainErrorCode;
import co.com.bancolombia.model.exception.BusinessException;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

@RequiredArgsConstructor
public class RegisterPersonUseCase {

    private final BootcampReportRepository bootcampReportRepository;

    public Mono<BootcampReport> execute(Long bootcampId) {
        return Mono.just(bootcampId)
            .filter(id -> id != null)
            .switchIfEmpty(Mono.error(new BusinessException(DomainErrorCode.BOOTCAMP_ID_REQUIRED)))
            .filter(id -> id > 0)
            .switchIfEmpty(Mono.error(new BusinessException(DomainErrorCode.INVALID_BOOTCAMP_ID)))
            .flatMap(bootcampReportRepository::incrementRegisteredPeople);
    }
}
