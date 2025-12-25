package ru.astondevs.mycare.service;

import java.util.UUID;
import ru.astondevs.mycare.dto.address.request.UpdateAddressesForEmployeeRequestDto;
import ru.astondevs.mycare.dto.address.response.UpdateAddressesForEmployeeResponseDto;

/**
 * Сервис для управления адресами сотрудников.
 * Предоставляет операции по добавлению и обновлению адресов сотрудников.
 */
public interface EmployeeAddressService {

    /**
     * Добавляет новый адрес сотруднику или обновляет существующие адреса.
     *
     * @param employeeId UUID сотрудника, для которого добавляется адрес
     * @param request объект {@link UpdateAddressesForEmployeeRequestDto}, содержащий данные адреса
     * @return объект {@link UpdateAddressesForEmployeeResponseDto} с результатами добавления/обновления адресов
     */
    UpdateAddressesForEmployeeResponseDto addAddressToEmployee(UUID employeeId,
        UpdateAddressesForEmployeeRequestDto request);
}
