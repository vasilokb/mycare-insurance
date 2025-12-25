package ru.astondevs.mycare.service.impl;

import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ru.astondevs.mycare.dto.response.DocumentResponse;
import ru.astondevs.mycare.exception.notfound.DocumentNotFoundException;
import ru.astondevs.mycare.mapper.ClaimDocumentMapper;
import ru.astondevs.mycare.model.entity.ClaimDocument;
import ru.astondevs.mycare.repository.ClaimDocumentRepository;
import ru.astondevs.mycare.service.DocumentService;
import ru.astondevs.mycare.starterexceptionhandler.exception.NotFoundException;
import ru.astondevs.mycare.util.ConstantsUtil;

/**
 * Реализация сервиса для работы с {@linkplain ClaimDocument}
 *
 * @author Pavel Zhykhar
 */
@Service
@RequiredArgsConstructor
public class DocumentServiceImpl implements DocumentService {

    private final ClaimDocumentRepository repository;
    private final ClaimDocumentMapper claimDocumentMapper;

    /**
     * Возвращает документ по его уникальному идентификатору.
     *
     * @param id уникальный идентификатор документа в формате UUID
     * @return {@link DocumentResponse} объект с данными найденного документа
     * @throws NotFoundException если документ с указанным идентификатором не найден
     */
    @Override
    public DocumentResponse getDocumentById(UUID id) {
        return repository.findById(id).map(claimDocumentMapper::mapToDocument)
            .orElseThrow(() -> new DocumentNotFoundException(ConstantsUtil.DOCUMENT_NOT_FOUND));
    }
}
