package co.com.bancolombia.model.bootcampreport.gateways;

import co.com.bancolombia.model.bootcampreport.BootcampReport;
import reactor.core.publisher.Mono;

public interface BootcampReportRepository {
    Mono<BootcampReport> save(BootcampReport report);

    Mono<BootcampReport> findById(Long bootcampId);

    Mono<BootcampReport> upsert(BootcampReport report);

    Mono<BootcampReport> incrementRegisteredPeople(Long bootcampId);

    Mono<Integer> incrementRegisteredPeopleByIds(Long[] bootcampIds);
}
