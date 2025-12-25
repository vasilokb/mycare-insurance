package ru.astondevs.mycare.service.chain.claim.impl;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyList;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.List;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import ru.astondevs.mycare.dto.request.AutoClaimCreationRequestDto.ClaimDocumentCreationRequestDto;
import ru.astondevs.mycare.mapper.AutoClaimDocumentMapper;
import ru.astondevs.mycare.model.entity.AutoClaimDocument;
import ru.astondevs.mycare.model.entity.AutoInsuranceClaim;
import ru.astondevs.mycare.repository.AutoClaimDocumentRepository;
import ru.astondevs.mycare.service.chain.claim.creation.dto.AutoClaimCreationChainDto;
import ru.astondevs.mycare.service.chain.claim.creation.impl.DocumentsSavingChainPart;
import ru.astondevs.mycare.service.client.MongoDbFeignClient;
import ru.astondevs.mycare.util.ConstantUtil;
import ru.astondevs.mycare.util.dto.chain.AutoClaimCreationProcessDtoUtil;
import ru.astondevs.mycare.util.model.AutoClaimDocumentUtil;

@ExtendWith(MockitoExtension.class)
class DocumentsSavingChainPartTest {

    @Mock
    private MongoDbFeignClient mongoDbFeignClient;

    @Mock
    private AutoClaimDocumentMapper mapper;

    @Mock
    private AutoClaimDocumentRepository repository;

    @InjectMocks
    private DocumentsSavingChainPart chainPart;

    private AutoClaimCreationChainDto processDto;
    private static List<AutoClaimDocument> savedDocuments;

    @BeforeAll
    static void init() {
        savedDocuments = List.of(AutoClaimDocumentUtil.getFullValid());
    }

    @BeforeEach
    void setUp() {
        // Arrange
        processDto = AutoClaimCreationProcessDtoUtil.getWithoutDocuments();
    }

    @Test
    @DisplayName("Сохраняет документы заявления и возвращает обновлённый DTO")
    void process_savesDocumentsAndReturnsUpdatedDto() {
        // Arrange
        int documentsCount = processDto.getRequestDto().documentList().size();
        AutoInsuranceClaim claim = processDto.getClaim();

        when(mapper.toEntity(any(ClaimDocumentCreationRequestDto.class)))
            .thenReturn(AutoClaimDocumentUtil.getEmpty());
        when(mongoDbFeignClient.uploadFileList(processDto.getDocumentFileList()))
            .thenReturn(ConstantUtil.FILE_ID_LIST);
        when(repository.saveAll(anyList()))
            .thenReturn(savedDocuments);

        // Act
        AutoClaimCreationChainDto updatedDto = chainPart.process(processDto);

        // Assert
        assertTrue(
            updatedDto.getClaimDocumentList().stream()
                .map(AutoClaimDocument::getClaim)
                .allMatch(claim::equals),
            "Все сохранённые документы должны быть связаны с правильным заявлением"
        );

        verify(mapper, times(documentsCount))
            .toEntity(any(ClaimDocumentCreationRequestDto.class));
        verify(repository).saveAll(anyList());
    }
}
