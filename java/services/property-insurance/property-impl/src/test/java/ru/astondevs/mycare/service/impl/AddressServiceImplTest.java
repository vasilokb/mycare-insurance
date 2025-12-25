package ru.astondevs.mycare.service.impl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Optional;
import java.util.UUID;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import ru.astondevs.mycare.dto.AddressDto;
import ru.astondevs.mycare.exception.notfound.AddressNotFoundException;
import ru.astondevs.mycare.mapper.AddressMapper;
import ru.astondevs.mycare.model.entity.Address;
import ru.astondevs.mycare.repository.AddressRepository;
import ru.astondevs.mycare.starterexceptionhandler.exception.NotFoundException;


@ExtendWith(MockitoExtension.class)
public class AddressServiceImplTest {

    @Mock
    private AddressRepository repo;

    @Mock
    private AddressMapper addressMapper;

    @InjectMocks
    private AddressServiceImpl addressServiceImpl;

    @Test
    @DisplayName("Тест должен вернуть адрес по ID при успешном поиске")
    void findAddressById_Success() {

        UUID id = UUID.randomUUID();
        Address expectedAddress = new Address();
        when(repo.findById(id)).thenReturn(Optional.of(expectedAddress));

        Address result = addressServiceImpl.findAddressById(id);

        assertNotNull(result);
        assertEquals(expectedAddress, result);
        verify(repo, times(1)).findById(id);
    }

    @Test
    @DisplayName("Тест должен пробросить AddressNotFoundException если адрес не найден")
    void findAddressById_NotFound() {

        UUID id = UUID.randomUUID();
        when(repo.findById(id)).thenReturn(Optional.empty());

        AddressNotFoundException exception = assertThrows(AddressNotFoundException.class, () ->
            addressServiceImpl.findAddressById(id));
        assertTrue(exception.getMessage().contains(id.toString()));
        verify(repo, times(1)).findById(id);
    }

    @Test
    @DisplayName("Тест должен сохранить адрес и вернуть DTO")
    void save_Success() {

        AddressDto inputDto = new AddressDto();
        Address entity = new Address();
        Address savedEntity = new Address();
        AddressDto expectedDto = new AddressDto();

        when(addressMapper.mapToEntity(inputDto)).thenReturn(entity);
        when(repo.save(entity)).thenReturn(savedEntity);
        when(addressMapper.mapToDto(savedEntity)).thenReturn(expectedDto);

        AddressDto result = addressServiceImpl.save(inputDto);

        assertNotNull(result);
        assertEquals(expectedDto, result);
        verify(addressMapper, times(1)).mapToEntity(inputDto);
        verify(repo, times(1)).save(entity);
        verify(addressMapper, times(1)).mapToDto(savedEntity);
    }

    @Test
    @DisplayName("Тест должен пробросить исключение при ошибке в репозитории")
    void save_RepositoryThrowsException() {

        AddressDto inputDto = new AddressDto();
        Address entity = new Address();

        when(addressMapper.mapToEntity(inputDto)).thenReturn(entity);
        when(repo.save(entity)).thenThrow(new RuntimeException("DB error"));


        assertThrows(RuntimeException.class, () ->
            addressServiceImpl.save(inputDto));
        verify(addressMapper, times(1)).mapToEntity(inputDto);
        verify(repo, times(1)).save(entity);
        verify(addressMapper, never()).mapToDto(any());
    }
}
