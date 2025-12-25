package ru.astondevs.mycare.service.chain.claim.create;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import ru.astondevs.mycare.dto.request.TravelClaimDocumentRequest;
import ru.astondevs.mycare.dto.request.TravelClaimRequest;
import ru.astondevs.mycare.mapper.TravelClaimDocumentMapper;
import ru.astondevs.mycare.model.entity.TravelClaim;
import ru.astondevs.mycare.model.entity.TravelClaimDocument;
import ru.astondevs.mycare.repository.TravelClaimDocumentRepository;
import ru.astondevs.mycare.service.chain.claim.impl.create.TravelClaimDocumentChainPart;
import ru.astondevs.mycare.service.chain.dto.ClaimCreateProcessDto;

/**
 * Тесты для третьей части цепочки создания заявления на страховую выплату {@link TravelClaimDocumentChainPart}.
 * <p>
 * Этот класс содержит юнит-тесты для метода обработки данных, который сохраняет
 * документы заявления на страховую выплату в репозитории.
 * </p>
 */
public class TravelClaimDocumentChainPartTest {

    @Mock
    private TravelClaimDocumentRepository repository;

    @Mock
    private TravelClaimDocumentMapper claimDocumentMapper;

    @Mock
    private TravelClaim travelClaim;

    @Mock
    private TravelClaimDocumentRequest travelClaimDocumentRequest;

    @InjectMocks
    private TravelClaimDocumentChainPart travelClaimDocumentChainPart;

    private ClaimCreateProcessDto claimCreateProcessDto;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        claimCreateProcessDto = new ClaimCreateProcessDto();
        claimCreateProcessDto.setTravelClaim(travelClaim);

        List<TravelClaimDocumentRequest> documents = new ArrayList<>();
        documents.add(travelClaimDocumentRequest);
        claimCreateProcessDto.setTravelClaimRequest(new TravelClaimRequest(
            UUID.randomUUID(),
            BigDecimal.valueOf(20000),
            "Описание повреждений",
            LocalDate.now(),
            documents
        ));
    }

    /**
     * Тестирует метод {@link TravelClaimDocumentChainPart#process(ClaimCreateProcessDto)}.
     * <p>
     * Этот тест проверяет, что метод корректно сохраняет документы заявления на страховую выплату.
     * </p>
     */
    @Test
    void process_ShouldSaveDocumentsAndUpdateDto() {
        List<TravelClaimDocument> documentEntities = new ArrayList<>();
        TravelClaimDocument mockDocument = new TravelClaimDocument();
        documentEntities.add(mockDocument);

        when(claimDocumentMapper.toEntityList(anyList())).thenReturn(documentEntities);
        when(repository.saveAll(anyList())).thenReturn(documentEntities);

        ClaimCreateProcessDto result = travelClaimDocumentChainPart.process(claimCreateProcessDto);

        assertNotNull(result);
        verify(claimDocumentMapper, times(1)).toEntityList(anyList());
        verify(repository, times(1)).saveAll(documentEntities);
    }
}
