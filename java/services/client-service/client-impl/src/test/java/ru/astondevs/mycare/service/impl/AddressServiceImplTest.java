package ru.astondevs.mycare.service.impl;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.UUID;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import ru.astondevs.mycare.dto.address.request.AddressRequestDto;
import ru.astondevs.mycare.dto.address.response.AddressResponseDto;
import ru.astondevs.mycare.exception.ApplicationException;
import ru.astondevs.mycare.mapper.AddressMapper;
import ru.astondevs.mycare.model.entity.Address;
import ru.astondevs.mycare.repository.AddressRepository;
import ru.astondevs.mycare.utils.ConstUtil;
import ru.astondevs.mycare.utils.dto.models.AddressUtil;
import ru.astondevs.mycare.utils.dto.request.AddressRequestDtoUtil;
import ru.astondevs.mycare.utils.dto.response.AddressResponseDtoUtil;

@ExtendWith(MockitoExtension.class)
@DisplayName("Тестирование AddressServiceImpl")
class AddressServiceImplTest {

    @InjectMocks
    private AddressServiceImpl addressService;

    @Mock
    private AddressMapper addressMapper;

    @Mock
    private AddressRepository addressRepository;

    @Nested
    @DisplayName("Удаление адреса")
    class DeleteAddressTests {

        @Test
        @DisplayName("Успешное удаление адреса")
        void deletePassport_shouldDeletePassport() {
            UUID addressId = ConstUtil.ADDRESS_ID;

            addressService.deleteAddress(addressId);

            verify(addressRepository, times(1)).deleteById(addressId);
        }

        @Test
        @DisplayName("Ошибка, если id не валиден")
        void deletePassport_whenIdIsNull_shouldThrowException() {
            ApplicationException applicationException = assertThrows(ApplicationException.class,
                () ->
                    addressService.deleteAddress(null));

            assertEquals(ConstUtil.ADDRESS_ID_ERROR, applicationException.getMessage());
            assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, applicationException.getStatus());

            verify(addressRepository, never()).deleteById(any());
        }

        @Test
        @DisplayName("Попытка удаления несуществующего адреса")
        void deleteAddress_whenAddressNotExists_shouldNotThrowException() {
            UUID nonExistentId = ConstUtil.ADDRESS_ID;

            doNothing().when(addressRepository).deleteById(nonExistentId);

            assertDoesNotThrow(() -> addressService.deleteAddress(nonExistentId));
            verify(addressRepository, times(1)).deleteById(nonExistentId);
        }
    }

    @Nested
    @DisplayName("Добавление адреса")
    class AddAddressTests {

        @Test
        @DisplayName("Успешное добавление адреса")
        void addPassport_shouldAddPassport() {
            AddressRequestDto requestDto = AddressRequestDtoUtil.getValidAddress();
            Address address = AddressUtil.getValidAddress();

            when(addressMapper.toEntity(requestDto)).thenReturn(address);
            when(addressMapper.toDto(any())).thenReturn(AddressResponseDtoUtil.getValidAddress());

            AddressResponseDto responseDto = addressService.addAddress(requestDto);

            assertNotNull(responseDto);
            assertEquals(requestDto.roomNumber(), responseDto.roomNumber());
            assertEquals(requestDto.city(), responseDto.city());

            verify(addressRepository, times(1)).save(address);
        }

        @Test
        @DisplayName("Проверка корректности маппинга")
        void shouldMapAddressCorrectly() {
            AddressRequestDto requestDto = AddressRequestDtoUtil.getValidAddress();
            Address address = AddressUtil.getValidAddress();
            AddressResponseDto expectedResponse = AddressResponseDtoUtil.getValidAddress();

            when(addressMapper.toEntity(requestDto)).thenReturn(address);
            when(addressMapper.toDto(address)).thenReturn(expectedResponse);
            when(addressRepository.save(address)).thenReturn(address);

            AddressResponseDto response = addressService.addAddress(requestDto);

            assertEquals(expectedResponse, response);
            verify(addressMapper, times(1)).toEntity(requestDto);
            verify(addressMapper, times(1)).toDto(address);
        }
    }
}
