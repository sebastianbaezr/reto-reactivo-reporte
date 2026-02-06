package co.com.bancolombia.usecase.registerperson;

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

import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
@DisplayName("RegisterPersonUseCase Tests")
class RegisterPersonUseCaseTest {

    @Mock
    private BootcampReportRepository bootcampReportRepository;

    private RegisterPersonUseCase registerPersonUseCase;

    @BeforeEach
    void setUp() {
        registerPersonUseCase = new RegisterPersonUseCase(bootcampReportRepository);
    }

    @Test
    @DisplayName("Should increment registered people successfully when bootcamp ID is valid")
    void testExecute_Success() {
        Long bootcampId = 1L;
        BootcampReport report = BootcampReport.builder()
            .bootcampId(bootcampId)
            .registeredPeople(1)
            .build();

        when(bootcampReportRepository.incrementRegisteredPeople(bootcampId))
            .thenReturn(Mono.just(report));

        StepVerifier.create(registerPersonUseCase.execute(bootcampId))
            .expectNext(report)
            .verifyComplete();

        verify(bootcampReportRepository).incrementRegisteredPeople(bootcampId);
    }

    @Test
    @DisplayName("Should throw BusinessException when bootcamp ID is zero")
    void testExecute_ZeroBootcampId() {
        StepVerifier.create(registerPersonUseCase.execute(0L))
            .expectErrorMatches(error -> error instanceof BusinessException &&
                ((BusinessException) error).getCode().equals(DomainErrorCode.INVALID_BOOTCAMP_ID.getCode()))
            .verify();
    }

    @Test
    @DisplayName("Should throw BusinessException when bootcamp ID is negative")
    void testExecute_NegativeBootcampId() {
        StepVerifier.create(registerPersonUseCase.execute(-1L))
            .expectErrorMatches(error -> error instanceof BusinessException &&
                ((BusinessException) error).getCode().equals(DomainErrorCode.INVALID_BOOTCAMP_ID.getCode()))
            .verify();
    }
}
