package ru.astondevs.mycare.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.RequiredArgsConstructor;

/**
 * Дто для хранения данных о документе из MongoDb
 *
 * @author Artyom Karpuk
 */
@Data
@AllArgsConstructor
@RequiredArgsConstructor
public class DownloadFileDto {

    private String fileName;
    private String fileContentType;
    private byte[] data;
}
