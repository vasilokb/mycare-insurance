package ru.astondevs.mycare.controller.impl;

import static net.logstash.logback.argument.StructuredArguments.keyValue;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import ru.astondevs.mycare.controller.InfoDocumentController;
import ru.astondevs.mycare.dto.response.GetInfoDocumentByNameResponseDto;
import ru.astondevs.mycare.service.InfoDocumentService;

@RestController
@RequiredArgsConstructor
@Slf4j
public class InfoDocumentControllerImpl implements InfoDocumentController {

    private final InfoDocumentService infoDocumentService;

    @Override
    public GetInfoDocumentByNameResponseDto getInfoDocumentByName(
        @PathVariable String name) {
        log.info("запрос для получения документа по имени.",
            keyValue("name", name));
        return infoDocumentService.findInfoDocumentByName(name);
    }
}
