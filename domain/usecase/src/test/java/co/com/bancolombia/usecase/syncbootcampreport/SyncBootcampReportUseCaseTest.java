package co.com.bancolombia.usecase.syncbootcampreport;

import co.com.bancolombia.model.bootcampreport.BootcampReport;
import co.com.bancolombia.model.bootcampreport.gateways.BootcampReportRepository;
import co.com.bancolombia.model.enums.DomainErrorCode;
import co.com.bancolombia.model.exception.BusinessException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
@DisplayName("SyncBootcampReportUseCase Tests")
class SyncBootcampReportUseCaseTest {

    @Mock
    private BootcampReportRepository bootcampReportRepository;

    private SyncBootcampReportUseCase syncBootcampReportUseCase;

    @BeforeEach
    void setUp() {
        syncBootcampReportUseCase = new SyncBootcampReportUseCase(bootcampReportRepository);
    }

    @Test
    @DisplayName("Should sync bootcamp report successfully with capacity count")
    void testExecute_SuccessWithCapacityCount() {
        BootcampReport report = BootcampReport.builder()
            .bootcampId(1L)
            .capacityCount(50)
            .build();

        when(bootcampReportRepository.upsert(any(BootcampReport.class)))
            .thenReturn(Mono.just(report));

        StepVerifier.create(syncBootcampReportUseCase.execute(report))
            .expectNext(report)
            .verifyComplete();

        verify(bootcampReportRepository).upsert(any(BootcampReport.class));
    }

    @Test
    @DisplayName("Should sync bootcamp report successfully with technology count")
    void testExecute_SuccessWithTechnologyCount() {
        BootcampReport report = BootcampReport.builder()
            .bootcampId(1L)
            .technologyCount(10)
            .build();

        when(bootcampReportRepository.upsert(any(BootcampReport.class)))
            .thenReturn(Mono.just(report));

        StepVerifier.create(syncBootcampReportUseCase.execute(report))
            .expectNext(report)
            .verifyComplete();

        verify(bootcampReportRepository).upsert(any(BootcampReport.class));
    }

    @Test
    @DisplayName("Should sync bootcamp report successfully with registered people")
    void testExecute_SuccessWithRegisteredPeople() {
        BootcampReport report = BootcampReport.builder()
            .bootcampId(1L)
            .registeredPeople(25)
            .build();

        when(bootcampReportRepository.upsert(any(BootcampReport.class)))
            .thenReturn(Mono.just(report));

        StepVerifier.create(syncBootcampReportUseCase.execute(report))
            .expectNext(report)
            .verifyComplete();

        verify(bootcampReportRepository).upsert(any(BootcampReport.class));
    }

    @Test
    @DisplayName("Should sync bootcamp report successfully with all fields")
    void testExecute_SuccessWithAllFields() {
        BootcampReport report = BootcampReport.builder()
            .bootcampId(1L)
            .capacityCount(50)
            .technologyCount(10)
            .registeredPeople(25)
            .build();

        when(bootcampReportRepository.upsert(any(BootcampReport.class)))
            .thenReturn(Mono.just(report));

        StepVerifier.create(syncBootcampReportUseCase.execute(report))
            .expectNext(report)
            .verifyComplete();

        verify(bootcampReportRepository).upsert(any(BootcampReport.class));
    }

    @Test
    @DisplayName("Should throw BusinessException when bootcamp ID is null")
    void testExecute_NullBootcampId() {
        BootcampReport report = BootcampReport.builder()
            .capacityCount(50)
            .build();

        StepVerifier.create(syncBootcampReportUseCase.execute(report))
            .expectErrorMatches(error -> error instanceof BusinessException &&
                ((BusinessException) error).getCode().equals(DomainErrorCode.BOOTCAMP_ID_REQUIRED.getCode()))
            .verify();
    }

    @Test
    @DisplayName("Should throw BusinessException when bootcamp ID is zero")
    void testExecute_ZeroBootcampId() {
        BootcampReport report = BootcampReport.builder()
            .bootcampId(0L)
            .capacityCount(50)
            .build();

        StepVerifier.create(syncBootcampReportUseCase.execute(report))
            .expectErrorMatches(error -> error instanceof BusinessException &&
                ((BusinessException) error).getCode().equals(DomainErrorCode.INVALID_BOOTCAMP_ID.getCode()))
            .verify();
    }

    @Test
    @DisplayName("Should throw BusinessException when bootcamp ID is negative")
    void testExecute_NegativeBootcampId() {
        BootcampReport report = BootcampReport.builder()
            .bootcampId(-1L)
            .capacityCount(50)
            .build();

        StepVerifier.create(syncBootcampReportUseCase.execute(report))
            .expectErrorMatches(error -> error instanceof BusinessException &&
                ((BusinessException) error).getCode().equals(DomainErrorCode.INVALID_BOOTCAMP_ID.getCode()))
            .verify();
    }

    @Test
    @DisplayName("Should throw BusinessException when no fields are provided")
    void testExecute_NoFieldsProvided() {
        BootcampReport report = BootcampReport.builder()
            .bootcampId(1L)
            .build();

        StepVerifier.create(syncBootcampReportUseCase.execute(report))
            .expectErrorMatches(error -> error instanceof BusinessException &&
                ((BusinessException) error).getCode().equals(DomainErrorCode.AT_LEAST_ONE_FIELD_REQUIRED.getCode()))
            .verify();
    }
}
