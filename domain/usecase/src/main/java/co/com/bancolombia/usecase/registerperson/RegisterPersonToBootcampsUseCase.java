package co.com.bancolombia.usecase.registerperson;

import co.com.bancolombia.model.bootcampreport.gateways.BootcampReportRepository;
import co.com.bancolombia.model.enums.DomainErrorCode;
import co.com.bancolombia.model.exception.BusinessException;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

@RequiredArgsConstructor
public class RegisterPersonToBootcampsUseCase {

    private final BootcampReportRepository bootcampReportRepository;

    public Mono<Integer> execute(Long[] bootcampIds) {
        return Mono.just(bootcampIds)
            .filter(ids -> ids.length > 0)
            .switchIfEmpty(Mono.error(new BusinessException(DomainErrorCode.BOOTCAMP_ID_REQUIRED)))
            .filter(this::areAllValid)
            .switchIfEmpty(Mono.error(new BusinessException(DomainErrorCode.INVALID_BOOTCAMP_ID)))
            .flatMap(bootcampReportRepository::incrementRegisteredPeopleByIds);
    }

    private boolean areAllValid(Long[] bootcampIds) {
        for (Long id : bootcampIds) {
            if (id == null || id <= 0) {
                return false;
            }
        }
        return true;
    }
}
