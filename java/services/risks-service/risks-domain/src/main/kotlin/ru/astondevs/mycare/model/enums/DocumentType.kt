package ru.astondevs.mycare.model.enums

/**
 * Тип документа
 *
 * @author Aleksandr Bratchin
 */
enum class DocumentType(val description: String) {

    PHOTOGRAPH("Фотография"),
    INSPECTION_REPORT("Акт осмотра"),
    OTHER ("Другое"),
}
