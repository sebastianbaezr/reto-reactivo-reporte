package co.com.bancolombia.usecase.registerperson;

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
@DisplayName("RegisterPersonToBootcampsUseCase Tests")
class RegisterPersonToBootcampsUseCaseTest {

    @Mock
    private BootcampReportRepository bootcampReportRepository;

    private RegisterPersonToBootcampsUseCase registerPersonToBootcampsUseCase;

    @BeforeEach
    void setUp() {
        registerPersonToBootcampsUseCase = new RegisterPersonToBootcampsUseCase(bootcampReportRepository);
    }

    @Test
    @DisplayName("Should increment registered people for multiple bootcamps successfully")
    void testExecute_Success() {
        Long[] bootcampIds = {1L, 2L, 3L};
        Integer updatedCount = 3;

        when(bootcampReportRepository.incrementRegisteredPeopleByIds(bootcampIds))
            .thenReturn(Mono.just(updatedCount));

        StepVerifier.create(registerPersonToBootcampsUseCase.execute(bootcampIds))
            .expectNext(updatedCount)
            .verifyComplete();

        verify(bootcampReportRepository).incrementRegisteredPeopleByIds(bootcampIds);
    }

    @Test
    @DisplayName("Should throw BusinessException when bootcamp IDs array is empty")
    void testExecute_EmptyArray() {
        Long[] bootcampIds = {};

        StepVerifier.create(registerPersonToBootcampsUseCase.execute(bootcampIds))
            .expectErrorMatches(error -> error instanceof BusinessException &&
                ((BusinessException) error).getCode().equals(DomainErrorCode.BOOTCAMP_ID_REQUIRED.getCode()))
            .verify();
    }

    @Test
    @DisplayName("Should throw BusinessException when any bootcamp ID is null")
    void testExecute_NullId() {
        Long[] bootcampIds = {1L, null, 3L};

        StepVerifier.create(registerPersonToBootcampsUseCase.execute(bootcampIds))
            .expectErrorMatches(error -> error instanceof BusinessException &&
                ((BusinessException) error).getCode().equals(DomainErrorCode.INVALID_BOOTCAMP_ID.getCode()))
            .verify();
    }

    @Test
    @DisplayName("Should throw BusinessException when any bootcamp ID is zero")
    void testExecute_ZeroId() {
        Long[] bootcampIds = {1L, 0L, 3L};

        StepVerifier.create(registerPersonToBootcampsUseCase.execute(bootcampIds))
            .expectErrorMatches(error -> error instanceof BusinessException &&
                ((BusinessException) error).getCode().equals(DomainErrorCode.INVALID_BOOTCAMP_ID.getCode()))
            .verify();
    }

    @Test
    @DisplayName("Should throw BusinessException when any bootcamp ID is negative")
    void testExecute_NegativeId() {
        Long[] bootcampIds = {1L, -1L, 3L};

        StepVerifier.create(registerPersonToBootcampsUseCase.execute(bootcampIds))
            .expectErrorMatches(error -> error instanceof BusinessException &&
                ((BusinessException) error).getCode().equals(DomainErrorCode.INVALID_BOOTCAMP_ID.getCode()))
            .verify();
    }

    @Test
    @DisplayName("Should process single bootcamp ID successfully")
    void testExecute_SingleId() {
        Long[] bootcampIds = {1L};
        Integer updatedCount = 1;

        when(bootcampReportRepository.incrementRegisteredPeopleByIds(bootcampIds))
            .thenReturn(Mono.just(updatedCount));

        StepVerifier.create(registerPersonToBootcampsUseCase.execute(bootcampIds))
            .expectNext(updatedCount)
            .verifyComplete();

        verify(bootcampReportRepository).incrementRegisteredPeopleByIds(bootcampIds);
    }
}
