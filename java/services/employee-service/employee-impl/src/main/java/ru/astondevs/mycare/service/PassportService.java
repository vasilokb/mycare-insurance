package ru.astondevs.mycare.service;

import java.util.UUID;
import ru.astondevs.mycare.dto.passport.request.PassportRequestDto;
import ru.astondevs.mycare.dto.passport.request.PassportUpdateRequestDto;
import ru.astondevs.mycare.dto.passport.response.PassportResponseDto;
import ru.astondevs.mycare.exception.general.EmployeeNotFoundException;

/**
 * Сервис для управления паспортными данными сотрудников. Предоставляет операции по созданию и
 * привязке паспорта к сотруднику.
 */
public interface PassportService {

    /**
     * Добавляет паспорт к указанному сотруднику.
     *
     * @param employeeId уникальный идентификатор сотрудника, к которому необходимо привязать
     *                   паспорт
     * @param request    данные паспорта для сохранения
     * @return DTO с информацией о сохранённом паспорте
     * @throws EmployeeNotFoundException если сотрудник с указанным идентификатором не найден
     */
    PassportResponseDto addPassportToEmployee(UUID employeeId, PassportRequestDto request);

    /**
     * Обновляет паспорт сотрудника.
     *
     * <p>Метод ищет существующий паспорт по идентификатору сотрудника, обновляет его
     * данными из {@link PassportUpdateRequestDto} и возвращает актуальные данные в виде
     * {@link PassportResponseDto}.</p>
     *
     * @param requestDto DTO с данными для обновления паспорта и идентификатором сотрудника
     * @return {@link PassportResponseDto} с обновлённой информацией о паспорте
     * @throws EmployeeNotFoundException если паспорт сотрудника с указанным идентификатором не
     *                                   найден
     */
    PassportResponseDto updatePassportToEmployee(PassportUpdateRequestDto requestDto);
}
