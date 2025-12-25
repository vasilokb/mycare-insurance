package ru.astondevs.mycare.model.enums

/**
 * Покрываемые страховым полисом риски
 *
 * @author Vladislav Averin
 */
enum class Risks(val description: String) {
    FIRE("Пожар"),
    FLOODING("Затопление"),
    THEFT("Кража"),
    NATURAL_DISASTERS("Стихийные бедствия");
}
