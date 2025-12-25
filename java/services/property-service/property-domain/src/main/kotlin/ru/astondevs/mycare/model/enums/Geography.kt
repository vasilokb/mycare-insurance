package ru.astondevs.mycare.model.enums

/**
 * Географическое расположение
 *
 * @author Vladislav Averin
 */
enum class Geography(val description: String) {
    CITY_CENTER("Центр города"),
    SUBURB("Пригород"),
    OUTSKIRTS("Окраина города"),
    REMOTE_AREA("Удаленные районы");
}
