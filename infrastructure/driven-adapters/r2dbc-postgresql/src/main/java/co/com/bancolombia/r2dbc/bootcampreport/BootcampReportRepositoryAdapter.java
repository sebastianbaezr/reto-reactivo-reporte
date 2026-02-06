package co.com.bancolombia.r2dbc.bootcampreport;

import co.com.bancolombia.model.bootcampreport.BootcampReport;
import co.com.bancolombia.model.bootcampreport.gateways.BootcampReportRepository;
import co.com.bancolombia.r2dbc.helper.ReactiveAdapterOperations;
import org.reactivecommons.utils.ObjectMapper;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Mono;

@Repository
public class BootcampReportRepositoryAdapter
        extends ReactiveAdapterOperations<BootcampReport, BootcampReportData, Long, BootcampReportR2dbcRepository>
        implements BootcampReportRepository {

    public BootcampReportRepositoryAdapter(BootcampReportR2dbcRepository repository, ObjectMapper mapper) {
        super(repository, mapper, data -> mapper.map(data, BootcampReport.class));
    }

    @Override
    public Mono<BootcampReport> upsert(BootcampReport report) {
        BootcampReportData data = toData(report);
        return repository.upsert(data)
            .then(repository.findById(report.getBootcampId()))
            .map(this::toEntity);
    }

    @Override
    public Mono<BootcampReport> incrementRegisteredPeople(Long bootcampId) {
        return repository.incrementRegisteredPeople(bootcampId)
            .then(repository.findById(bootcampId))
            .map(this::toEntity);
    }

    @Override
    public Mono<Integer> incrementRegisteredPeopleByIds(Long[] bootcampIds) {
        return repository.incrementRegisteredPeopleByIds(bootcampIds);
    }
}
