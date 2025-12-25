package ru.astondevs.mycare.service.impl;

import static ru.astondevs.mycare.util.ExceptionMessage.EXCEPTION_MESSAGE_PATTERN;

import java.text.MessageFormat;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.astondevs.mycare.dto.response.GetInfoDocumentByNameResponseDto;
import ru.astondevs.mycare.exception.DocumentNotFoundException;
import ru.astondevs.mycare.mapper.InfoDocumentMapper;
import ru.astondevs.mycare.model.entity.InfoDocument;
import ru.astondevs.mycare.repository.InfoDocumentRepository;
import ru.astondevs.mycare.service.InfoDocumentService;
import ru.astondevs.mycare.util.ExceptionMessage;

/**
 * Реализация сервиса для {@linkplain InfoDocument }
 *
 * @author Ruslan Radevich
 */

@Service
@RequiredArgsConstructor
public class InfoDocumentServiceImpl implements InfoDocumentService {

    private final InfoDocumentRepository infoDocumentRepository;
    private final InfoDocumentMapper infoDocumentMapper;

    @Override
    @Transactional(readOnly = true)
    public GetInfoDocumentByNameResponseDto findInfoDocumentByName(
        String name) {
        return infoDocumentRepository.findInfoDocumentByName(name)
            .map(infoDocumentMapper::toResponseDto)
            .orElseThrow(() -> new DocumentNotFoundException(
                MessageFormat.format(EXCEPTION_MESSAGE_PATTERN, ExceptionMessage.DOCUMENT_NOT_FOUND,
                    name)));
    }
}

