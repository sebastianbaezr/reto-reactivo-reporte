package co.com.bancolombia.api;

import co.com.bancolombia.api.dto.request.SyncBootcampReportRequest;
import co.com.bancolombia.api.dto.response.RegisterPersonResponse;
import co.com.bancolombia.api.mapper.BootcampReportMapper;
import co.com.bancolombia.model.enums.DomainErrorCode;
import co.com.bancolombia.model.exception.BusinessException;
import co.com.bancolombia.usecase.registerperson.RegisterPersonToBootcampsUseCase;
import co.com.bancolombia.usecase.syncbootcampreport.SyncBootcampReportUseCase;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Mono;
import java.util.Arrays;

@Slf4j
@Component
@RequiredArgsConstructor
public class BootcampReportHandler {

    private final SyncBootcampReportUseCase syncBootcampReportUseCase;
    private final RegisterPersonToBootcampsUseCase registerPersonToBootcampsUseCase;
    private final BootcampReportMapper bootcampReportMapper;

    public Mono<ServerResponse> syncBootcampReport(ServerRequest request) {
        Long bootcampId = Long.valueOf(request.pathVariable("bootcampId"));
        return request.bodyToMono(SyncBootcampReportRequest.class)
            .map(req -> bootcampReportMapper.toDomain(bootcampId, req))
            .flatMap(syncBootcampReportUseCase::execute)
            .map(bootcampReportMapper::toResponse)
            .flatMap(response -> ServerResponse.ok().bodyValue(response))
            .doOnSuccess(v -> log.info("Bootcamp report synced successfully for bootcampId: {}", bootcampId))
            .doOnError(e -> log.error("Error syncing bootcamp report for bootcampId: {}", bootcampId, e));
    }

    public Mono<ServerResponse> registerPerson(ServerRequest request) {
        return extractBootcampIds(request)
            .flatMap(registerPersonToBootcampsUseCase::execute)
            .map(this::buildRegisterPersonResponse)
            .flatMap(response -> ServerResponse.ok().bodyValue(response))
            .doOnSuccess(v -> log.info("Person registered successfully"))
            .doOnError(e -> log.error("Error registering person", e));
    }

    private Mono<Long[]> extractBootcampIds(ServerRequest request) {
        String idsParam = request.queryParam("ids").orElse("");
        return Mono.just(idsParam)
            .filter(ids -> !ids.isBlank())
            .switchIfEmpty(Mono.error(new BusinessException(DomainErrorCode.BOOTCAMP_ID_REQUIRED)))
            .map(ids -> Arrays.stream(ids.split(","))
                .map(String::trim)
                .map(Long::parseLong)
                .toArray(Long[]::new));
    }

    private RegisterPersonResponse buildRegisterPersonResponse(Integer rowsAffected) {
        return RegisterPersonResponse.builder()
            .message("Person registered successfully")
            .bootcampsUpdated(rowsAffected)
            .timestamp(System.currentTimeMillis())
            .build();
    }
}
