package ru.astondevs.mycare.service.impl;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import java.util.UUID;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.SpringBootTest.WebEnvironment;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.springframework.test.context.jdbc.Sql;
import org.springframework.transaction.annotation.Transactional;
import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;
import ru.astondevs.mycare.dto.request.TravelClaimRequest;
import ru.astondevs.mycare.dto.response.CreateClaimResponse;
import ru.astondevs.mycare.dto.response.TravelClaimResponseDto;
import ru.astondevs.mycare.exception.ClaimNotFoundException;
import ru.astondevs.mycare.repository.TravelClaimRepository;
import ru.astondevs.mycare.util.ConstantUtil;
import ru.astondevs.mycare.util.constants.ExceptionMessage;
import ru.astondevs.mycare.util.dto.request.TravelClaimRequestUtil;

@SpringBootTest(webEnvironment = WebEnvironment.RANDOM_PORT)
@Testcontainers
@DirtiesContext
@ActiveProfiles("test")
@Sql(scripts = "/test.sql")
class TravelClaimServiceImplIntegrationTest {

    @Container
    static final PostgreSQLContainer<?> POSTGRESQL_CONTAINER =
        new PostgreSQLContainer<>("postgres:16.3-alpine")
            .withDatabaseName("travel")
            .withUsername(ConstantUtil.TEST_CREDENTIALS)
            .withPassword(ConstantUtil.TEST_CREDENTIALS)
            .withInitScript("init.sql");

    @DynamicPropertySource
    static void registerPgProperties(DynamicPropertyRegistry registry) {
        registry.add(ConstantUtil.SPRING_DATASOURCE + ".url", POSTGRESQL_CONTAINER::getJdbcUrl);
        registry.add(ConstantUtil.SPRING_DATASOURCE + ".username",
            POSTGRESQL_CONTAINER::getUsername);
        registry.add(ConstantUtil.SPRING_DATASOURCE + ".password",
            POSTGRESQL_CONTAINER::getPassword);
        registry.add(ConstantUtil.SPRING_DATASOURCE + ".driver-class-name",
            POSTGRESQL_CONTAINER::getDriverClassName);
    }

    @Autowired
    private TravelClaimServiceImpl service;

    @Autowired
    private TravelClaimRepository repository;

    @Test
    @Transactional
    @DisplayName("Создание новой заявки сохраняет её в реальной PostgreSQL (Testcontainers)")
    void createClaimIntegration() {
        TravelClaimRequest request = TravelClaimRequestUtil.getValidDto();

        CreateClaimResponse response = service.create(request);

        assertThat(response).isNotNull();
        assertThat(response.travelClaimId()).isNotNull();

        var claimOpt = repository.findById(response.travelClaimId());
        assertThat(claimOpt).isPresent();
        assertThat(claimOpt.get().getTravelAgreement().getTravelAgreementId())
            .isEqualTo(ConstantUtil.AGREEMENT_ID);
    }

    @Test
    @DisplayName("Сервис getAllClaimsById возвращает список заявок по существующему individualId")
    void getAllClaimsById_shouldReturnClaims() {
        UUID individualId = ConstantUtil.INDIVIDUAL_ID;

        List<TravelClaimResponseDto> claims = service.getAllClaimsById(individualId);

        assertThat(claims).isNotEmpty();
        assertThat(claims.get(0).travelClaimId()).isNotNull();
    }

    @Test
    @Transactional
    @DisplayName("Сервис getAllClaimsById выбрасывает ClaimNotFoundException, если заявок нет")
    void getAllClaimsById_whenNoClaims_shouldThrow() {
        UUID individualId = UUID.randomUUID();

        assertThatThrownBy(() -> service.getAllClaimsById(individualId))
            .isInstanceOf(ClaimNotFoundException.class)
            .hasMessageContaining(
                ExceptionMessage.CLAIMS_NOT_FOUND_BY_INDIVIDUAL_ID.getDescription()
                    .formatted(individualId));
    }
}
