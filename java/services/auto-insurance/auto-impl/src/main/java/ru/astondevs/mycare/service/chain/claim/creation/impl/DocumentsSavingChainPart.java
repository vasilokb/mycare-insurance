package ru.astondevs.mycare.service.chain.claim.creation.impl;

import java.util.List;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Service;
import ru.astondevs.mycare.mapper.AutoClaimDocumentMapper;
import ru.astondevs.mycare.model.entity.AutoClaimDocument;
import ru.astondevs.mycare.repository.AutoClaimDocumentRepository;
import ru.astondevs.mycare.service.chain.claim.creation.ClaimCreationChainPart;
import ru.astondevs.mycare.service.chain.claim.creation.dto.AutoClaimCreationChainDto;
import ru.astondevs.mycare.service.client.MongoDbFeignClient;

/**
 * Третья часть цепочки процессов {@linkplain ClaimCreationChainPart}: сохранение документов,
 * подтверждающих наступление страхового случая
 *
 * @author Mikhail Snikhovskii
 */
@Service
@Order(3)
@Slf4j
@RequiredArgsConstructor
public class DocumentsSavingChainPart implements ClaimCreationChainPart {

    private final AutoClaimDocumentRepository documentRepository;
    private final AutoClaimDocumentMapper documentMapper;
    private final MongoDbFeignClient mongoDbFeignClient;

    /**
     * Сохраняет список документов
     * <p>
     * Обходит список документов, дополняя каждый из них ссылкой на заявление и id сохранённого
     * файла в Mongo, вызвав метод из другого микросервиса. В случае ошибки с сохранением
     * документов, сохранённые файлы в Mongo будут удалены
     *
     * @param processDto DTO для передачи данных по цепочке процессов
     * @return {@link AutoClaimCreationChainDto} DTO с обновленными данными для следующего процесса
     */
    @Override
    public AutoClaimCreationChainDto process(AutoClaimCreationChainDto processDto) {
        List<AutoClaimDocument> documents = processDto.getRequestDto().documentList()
            .stream()
            .map(documentMapper::toEntity)
            .peek(doc -> doc.setClaim(processDto.getClaim()))
            .toList();

        List<String> fileIdList = mongoDbFeignClient.uploadFileList(
            processDto.getDocumentFileList());
        for (int i = 0; i < documents.size(); i++) {
            documents.get(i).setDocumentUrl(fileIdList.get(i));
        }
        try {
            documentRepository.saveAll(documents);
        } catch (Exception ex) {
            mongoDbFeignClient.deleteFileList(fileIdList);
        }
        processDto.setClaimDocumentList(documents);
        return processDto;
    }
}
