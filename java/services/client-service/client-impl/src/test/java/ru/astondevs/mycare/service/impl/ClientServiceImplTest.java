package ru.astondevs.mycare.service.impl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.verifyNoMoreInteractions;
import static org.mockito.Mockito.when;
import static ru.astondevs.mycare.util.ConstantsUtil.CLIENT_NOT_FOUND;
import static ru.astondevs.mycare.util.ConstantsUtil.CLIENT_NOT_FOUND_BY_PHONE;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockedStatic;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.http.HttpStatus;
import ru.astondevs.mycare.dto.address.request.UpdateAddressesForClientRequestDto;
import ru.astondevs.mycare.dto.address.response.AddressResponseDto;
import ru.astondevs.mycare.dto.address.response.UpdateAddressesForClientResponseDto;
import ru.astondevs.mycare.dto.auth.request.RegisterClientRequestDto;
import ru.astondevs.mycare.dto.client.request.ChangeProfileRequestDto;
import ru.astondevs.mycare.dto.client.response.BaseClientDto;
import ru.astondevs.mycare.dto.passport.request.PassportRequestDto;
import ru.astondevs.mycare.dto.passport.request.PassportUpdateRequestDto;
import ru.astondevs.mycare.dto.passport.response.PassportResponseDto;
import ru.astondevs.mycare.dto.representative.response.ClientsIdResponseDto;
import ru.astondevs.mycare.exception.ClientNotFoundException;
import ru.astondevs.mycare.kafka.dto.ClientBlockMessage;
import ru.astondevs.mycare.mapper.AddressMapper;
import ru.astondevs.mycare.mapper.ClientMapper;
import ru.astondevs.mycare.mapper.PassportMapper;
import ru.astondevs.mycare.model.entity.Client;
import ru.astondevs.mycare.model.entity.ClientAddress;
import ru.astondevs.mycare.model.entity.Passport;
import ru.astondevs.mycare.model.enums.ClientAddressType;
import ru.astondevs.mycare.model.enums.ClientStatus;
import ru.astondevs.mycare.repository.ClientEmployeeRepository;
import ru.astondevs.mycare.repository.ClientRepository;
import ru.astondevs.mycare.repository.PassportRepository;
import ru.astondevs.mycare.security.model.CurrentUser;
import ru.astondevs.mycare.security.utils.SecurityUtils;
import ru.astondevs.mycare.service.AddressService;
import ru.astondevs.mycare.service.KeycloakService;
import ru.astondevs.mycare.service.PassportService;
import ru.astondevs.mycare.utils.ConstUtil;
import ru.astondevs.mycare.utils.PassportTestUtil;
import ru.astondevs.mycare.utils.dto.BaseClientDtoUtil;
import ru.astondevs.mycare.utils.dto.models.AddressUtil;
import ru.astondevs.mycare.utils.dto.models.ClientUtil;
import ru.astondevs.mycare.utils.dto.request.ChangeProfileRequestDtoUtil;
import ru.astondevs.mycare.utils.dto.request.PassportRequestDtoUtil;
import ru.astondevs.mycare.utils.dto.request.RegisterClientRequestDtoUtil;
import ru.astondevs.mycare.utils.dto.request.UpdateAddressesForClientRequestDtoUtil;
import ru.astondevs.mycare.utils.dto.response.AddressResponseDtoUtil;
import ru.astondevs.mycare.utils.dto.response.PassportResponseDtoUtil;

@ExtendWith(MockitoExtension.class)
@DisplayName("Тестирование ClientServiceImpl")
class ClientServiceImplTest {

    @InjectMocks
    private ClientServiceImpl clientService;

    @Mock
    private ClientMapper clientMapper;

    @Mock
    private ClientRepository clientRepository;

    @Mock
    private PassportMapper passportMapper;

    @Mock
    private PassportService passportService;

    @Mock
    private PassportRepository passportRepository;

    @Mock
    private AddressService addressService;

    @Mock
    private AddressMapper addressMapper;

    @Mock
    private ApplicationEventPublisher eventPublisher;

    @Mock
    private KeycloakService keycloakService;

    @Mock
    private ClientEmployeeRepository clientEmployeeRepository;

    @Test
    void detachIndividualsByInsuranceSpecialistIc_Success() {
        CurrentUser employee = new CurrentUser(UUID.randomUUID(), UUID.randomUUID(),
            List.of("INSURANCE_SPECIALIST_IC"));
        UUID clientId1 = UUID.randomUUID();
        UUID clientId2 = UUID.randomUUID();
        ClientsIdResponseDto request = new ClientsIdResponseDto(List.of(clientId1, clientId2));
        try (MockedStatic<SecurityUtils> mockedSecurity = Mockito.mockStatic(SecurityUtils.class)) {
            mockedSecurity.when(SecurityUtils::getCurrentUser).thenReturn(employee);
            ClientsIdResponseDto result = clientService.detachIndividualsByInsuranceSpecialistIc(
                request);
            assert result.equals(request);
            verify(clientEmployeeRepository, times(1)).detachIndividualsByInsuranceSpecialistIc(
                employee.userId(), clientId1);
            verify(clientEmployeeRepository, times(1)).detachIndividualsByInsuranceSpecialistIc(
                employee.userId(), clientId2);
        }
    }

    @Test
    void detachIndividualsByInsuranceSpecialistIc_EmptyList() {
        CurrentUser employee = new CurrentUser(UUID.randomUUID(), UUID.randomUUID(),
            List.of("INSURANCE_SPECIALIST_IC"));
        ClientsIdResponseDto request = new ClientsIdResponseDto(List.of());
        try (MockedStatic<SecurityUtils> mockedSecurity = Mockito.mockStatic(SecurityUtils.class)) {
            mockedSecurity.when(SecurityUtils::getCurrentUser).thenReturn(employee);
            ClientsIdResponseDto result = clientService.detachIndividualsByInsuranceSpecialistIc(
                request);
            assert result.equals(request);
            verify(clientEmployeeRepository, never()).detachIndividualsByInsuranceSpecialistIc(
                any(), any());
        }
    }

    @Test
    void detachIndividualsByInsuranceSpecialistIc_RepositoryThrowsException() {
        CurrentUser employee = new CurrentUser(UUID.randomUUID(), UUID.randomUUID(),
            List.of("INSURANCE_SPECIALIST_IC"));
        UUID clientId = UUID.randomUUID();
        ClientsIdResponseDto request = new ClientsIdResponseDto(List.of(clientId));
        try (MockedStatic<SecurityUtils> mockedSecurity = Mockito.mockStatic(SecurityUtils.class)) {
            mockedSecurity.when(SecurityUtils::getCurrentUser).thenReturn(employee);
            doThrow(new RuntimeException("DB error")).when(clientEmployeeRepository)
                .detachIndividualsByInsuranceSpecialistIc(employee.userId(), clientId);
            assertThrows(RuntimeException.class, () ->
                clientService.detachIndividualsByInsuranceSpecialistIc(request));
        }
    }


    @Nested
    @DisplayName("Тесты для получения пользователей")
    class GetClientsTests {

        @Test
        @DisplayName("Тест получения всех пользователей")
        void testGetAllReturnSuccess() {
            List<Client> expectedClients = List.of(ClientUtil.getClient());
            BaseClientDto validDto = BaseClientDtoUtil.getClientDto();

            when(clientRepository.findAll()).thenReturn(expectedClients);
            when(clientMapper.toDto(expectedClients.get(0))).thenReturn(validDto);

            List<BaseClientDto> clientDtos = clientService.getAllClients();

            assertEquals(expectedClients.size(), clientDtos.size());
            assertEquals(expectedClients.get(0).getId(), clientDtos.get(0).getId());
            assertEquals(expectedClients.get(0).getClientType(), clientDtos.get(0).getClientType());
            verify(clientRepository).findAll();
        }

        @Test
        @DisplayName("Тест получения пользователя по Id")
        void testGetClientByIdReturnSuccess() {
            Client individual = ClientUtil.getClient();
            BaseClientDto expectedDto = BaseClientDtoUtil.getClientDto();

            when(clientRepository.findById(individual.getId())).thenReturn(Optional.of(individual));
            when(clientMapper.toDto(individual)).thenReturn(expectedDto);

            BaseClientDto response = clientService.getById(individual.getId());

            assertEquals(individual.getId(), response.getId());
            assertEquals(individual.getEmail(), response.getEmail());
            verify(clientRepository).findById(individual.getId());
        }
    }

    @Nested
    @DisplayName("Тесты для негативных сценариев получения пользователей")
    class GetUsersNegativeTests {

        @Test
        @DisplayName("Негативный тест получения пользователя по Id - должен выбросить исключение с корректным" +
                " сообщением")
        void testGetClientById_whenNotFound_ReturnNotFound() {
            UUID nonExistentId = UUID.randomUUID();
            when(clientRepository.findById(nonExistentId)).thenReturn(Optional.empty());

            ClientNotFoundException exception = assertThrows(ClientNotFoundException.class,
                () -> clientService.getById(nonExistentId));

            assertEquals(CLIENT_NOT_FOUND, exception.getMessage());
            assertEquals(HttpStatus.NOT_FOUND, exception.getStatus());
            verify(clientRepository).findById(nonExistentId);
            verifyNoMoreInteractions(clientRepository);
            verifyNoInteractions(clientMapper);
        }


        @Test
        @DisplayName("Негативный тест получения пользователя по телефону, пользователь не найден")
        void testGetClientByPhone_whenNotFound_ReturnNotFound() {
            when(clientRepository.findByPhone(ConstUtil.PHONE)).thenReturn(Optional.empty());

            ClientNotFoundException exception = assertThrows(ClientNotFoundException.class,
                () -> clientService.getByPhone(ConstUtil.PHONE));

            assertEquals(CLIENT_NOT_FOUND_BY_PHONE, exception.getMessage());
            assertEquals(HttpStatus.NOT_FOUND, exception.getStatus());
            verify(clientRepository).findByPhone(ConstUtil.PHONE);
        }

        @Test
        @DisplayName("Тест поиска пользователя по KeycloakId")
        void testGetByKeycloakId_whenNotFound_ReturnNotFound() {
            when(clientRepository.findByKeycloakId(ConstUtil.KEYCLOAK_ID)).thenReturn(
                Optional.empty());

            ClientNotFoundException exception = assertThrows(ClientNotFoundException.class, () ->
                clientService.getByKeycloakId(ConstUtil.KEYCLOAK_ID.toString()));

            assertEquals(ConstUtil.NOT_FOUND_USER_BY_KEYCLOAK_ID, exception.getMessage());
            assertEquals(HttpStatus.NOT_FOUND, exception.getStatus());
            verify(clientRepository).findByKeycloakId(ConstUtil.KEYCLOAK_ID);
        }
    }

    @Nested
    @DisplayName("Тесты для создания пользователей")
    class CreateUsersTests {

        @Test
        @DisplayName("Тест создания физ. лица")
        void testCreateIndividualClientReturnSuccess() {
            RegisterClientRequestDto individualDto = RegisterClientRequestDtoUtil.getValidDto();
            Client client = ClientUtil.getClient();

            when(clientMapper.dtoToClient(individualDto)).thenReturn(client);
            when(clientRepository.save(client)).thenReturn(client);

            UUID clientId = clientService.createIndividualUser(individualDto);

            assertEquals(client.getId(), clientId);
            verify(clientRepository).save(client);
        }
    }

    @Nested
    @DisplayName("Тесты для проверки существования пользователей")
    class UserExistsTests {

        @Test
        @DisplayName("Тест проверки наличия пользователя по телефону, True, если он есть")
        void testIsClientWithPhoneExists_whenExists_ReturnTrue() {
            when(clientRepository.existsByPhone(ConstUtil.PHONE)).thenReturn(true);

            assertTrue(clientService.isUserWithPhoneExists(ConstUtil.PHONE));
        }

        @Test
        @DisplayName("Тест проверки наличия пользователя по телефону, False, если его нет")
        void testIsClientWithPhoneExists_whenNotExists_ReturnFalse() {
            when(clientRepository.existsByPhone(ConstUtil.PHONE)).thenReturn(false);

            assertFalse(clientService.isUserWithPhoneExists(ConstUtil.PHONE));
        }
    }

    @Nested
    @DisplayName("Тесты для блокировки пользователей")
    class BlockUserTests {

        @Test
        @DisplayName("Тест блокировки пользователя: успешная блокировка без отправки сообщения")
        void blockClient_shouldBlockClientWithoutMessage() {
            Client client = ClientUtil.getClient();
            when(clientRepository.findByKeycloakId(any()))
                .thenReturn(Optional.of(client));

            clientService.blockClient(ConstUtil.KEYCLOAK_ID.toString(), false);

            assertEquals(client.getStatus(), ClientStatus.BLOCKED);
            verify(clientRepository, times(1)).save(client);
            verifyNoInteractions(eventPublisher);
        }

        @Test
        @DisplayName("Тест блокировки пользователя: успешная блокировка с отправкой сообщения")
        void blockClient_shouldBlockClientWithMessage() {
            Client client = ClientUtil.getClient();
            ClientBlockMessage blockMessage = mock(ClientBlockMessage.class);

            when(clientRepository.findByKeycloakId(any())).thenReturn(Optional.of(client));
            when(clientMapper.clientToBlockMessageDto(client)).thenReturn(blockMessage);

            clientService.blockClient(ConstUtil.KEYCLOAK_ID.toString(), true);

            assertEquals(client.getStatus(), ClientStatus.BLOCKED);
            verify(clientRepository, times(1)).save(client);
            verify(eventPublisher, times(1)).publishEvent(blockMessage);
        }
    }


    @Nested
    @DisplayName("Тесты для обновления данных пользователей")
    class UpdateUserTests {

        @Test
        @DisplayName("Тест изменения профиля пользователя: успешное изменение")
        void updateClientProfile_shouldChangeClientAndReturnUpdatedClient() {
            Client client = ClientUtil.getClient();
            ChangeProfileRequestDto requestDto = ChangeProfileRequestDtoUtil.getValidDto();

            when(clientRepository.findById(client.getId()))
                .thenReturn(Optional.of(client));
            when(clientRepository.save(any(Client.class))).thenReturn(client);
            when(clientMapper.toDto(any(Client.class))).thenReturn(
                BaseClientDtoUtil.getClientDto());

            BaseClientDto response = clientService.updateClientProfile(client.getId(), requestDto);

            assertNotNull(response);
            assertEquals(client.getId(), response.getId());
            assertEquals(requestDto.firstName(), response.getFirstName());
            verify(clientMapper, times(1)).partiallyUpdateEntityFromDto(requestDto, client);
            verify(clientRepository, times(1)).save(client);
        }

        @Test
        @DisplayName("Тест изменения профиля пользователя: ошибка, если пользователь не найден")
        void updateClientProfile_whenClientNotExist_shouldThrowException() {
            Client client = ClientUtil.getClient();
            ChangeProfileRequestDto requestDto = ChangeProfileRequestDtoUtil.getValidDto();

            when(clientRepository.findById(client.getId()))
                .thenReturn(Optional.empty());
            ClientNotFoundException response = assertThrows(ClientNotFoundException.class,
                () -> clientService.updateClientProfile(client.getId(), requestDto));

            assertNotNull(ConstUtil.CLIENT_ID_NOT_FOUND, response.getMessage());
            assertEquals(HttpStatus.NOT_FOUND, response.getStatus());
            verify(clientMapper, never()).partiallyUpdateEntityFromDto(requestDto, client);
            verify(clientRepository, never()).save(client);
        }

        @Test
        @DisplayName("Тест изменения профиля пользователя: ошибка, если пользователь не найден")
        void addPassportToClient_whenClientNotExist_shouldThrowException() {
            Client client = ClientUtil.getClient();
            PassportRequestDto requestDto = PassportRequestDtoUtil.getValidDto();

            when(clientRepository.findById(client.getId()))
                .thenReturn(Optional.empty());

            ClientNotFoundException response = assertThrows(ClientNotFoundException.class,
                () -> clientService.addPassportToClient(client.getId(), requestDto));

            assertNotNull(ConstUtil.CLIENT_ID_NOT_FOUND, response.getMessage());
            assertEquals(HttpStatus.NOT_FOUND, response.getStatus());

            verify(passportService, never()).deletePassport(any());
            verify(passportService, never()).addPassport(requestDto);
            verify(clientRepository, never()).save(client);
        }

        @Test
        @DisplayName("Тест добавления адресов пользователю: успешное добавление адресов")
        void addAddressToIndividual_shouldAddAddressesForClientAndReturnMessage() {
            Client client = ClientUtil.getClient();
            client.setClientAddresses(new ArrayList<>());
            UpdateAddressesForClientRequestDto requestDto =
                UpdateAddressesForClientRequestDtoUtil.getValidDto();

            AddressResponseDto regAddress = AddressResponseDtoUtil.getValidAddress();
            AddressResponseDto postAddress = AddressResponseDtoUtil.getValidAddress();

            when(clientRepository.findById(client.getId())).thenReturn(Optional.of(client));
            when(clientRepository.save(any(Client.class))).thenReturn(client);
            when(addressService.addAddress(requestDto.addressRegistration())).thenReturn(
                regAddress);
            when(addressService.addAddress(requestDto.addressPost())).thenReturn(postAddress);

            UpdateAddressesForClientResponseDto response = clientService.addAddressToIndividual(
                client.getId(), requestDto);

            assertNotNull(response);

            verify(addressService, never()).deleteAddress(any());
            verify(addressService, times(1)).addAddress(requestDto.addressPost());
            verify(addressService, times(1)).addAddress(requestDto.addressRegistration());
            verify(clientRepository, times(1)).save(client);
        }

        @Test
        @DisplayName("Тест изменения профиля пользователя: ошибка, если пользователь не найден")
        void addAddressToIndividual_whenClientNotExist_shouldThrowException() {
            Client client = ClientUtil.getClient();
            client.setClientAddresses(new ArrayList<>());

            client.getClientAddresses().add(new ClientAddress());

            UpdateAddressesForClientRequestDto requestDto = UpdateAddressesForClientRequestDtoUtil.getValidDto();

            when(clientRepository.findById(client.getId()))
                .thenReturn(Optional.empty());

            ClientNotFoundException response = assertThrows(ClientNotFoundException.class,
                () -> clientService.addAddressToIndividual(client.getId(), requestDto));

            assertNotNull(ConstUtil.CLIENT_ID_NOT_FOUND, response.getMessage());
            assertEquals(HttpStatus.NOT_FOUND, response.getStatus());

            verify(addressService, never()).deleteAddress(any());
            verify(addressService, never()).addAddress(requestDto.addressPost());
            verify(addressService, never()).addAddress(requestDto.addressRegistration());
            verify(clientRepository, never()).save(client);
        }

        @Test
        @DisplayName("Тест успешное удаление пользователя из Keycloak и БД по его id")
        void deleteClientByIdSuccess() {
            UUID clientId = UUID.randomUUID();
            UUID keycloakId = UUID.randomUUID();
            Client client = new Client();
            client.setId(clientId);
            client.setKeycloakId(keycloakId);

            when(clientRepository.findById(clientId)).thenReturn(Optional.of(client));

            clientService.deleteClient(clientId);
            verify(keycloakService).deleteKeycloakUser(keycloakId.toString());
            verify(clientRepository).deleteById(clientId);
        }

        @Test
        @DisplayName("Тест бросает исключение, если при удалении по id пользователь не найден")
        void deleteClientByIdIfClientNotFound() {
            UUID clientId = UUID.randomUUID();

            when(clientRepository.findById(clientId)).thenReturn(Optional.empty());

            assertThrows(ClientNotFoundException.class, () -> clientService.deleteClient(clientId));

            verifyNoInteractions(keycloakService);
            verify(clientRepository, never()).deleteById(any());
        }

        @Test
        @DisplayName("Ошибка при обновлении - пользователь не найден")
        void updateIndividualsPassportClientNotFound() {
            UUID userId = UUID.randomUUID();
            PassportUpdateRequestDto requestDto = PassportTestUtil.createValidPassportUpdateRequest(
                userId);

            when(clientRepository.findById(userId)).thenReturn(Optional.empty());

            ClientNotFoundException exception = assertThrows(ClientNotFoundException.class,
                () -> clientService.updateClientPassport(requestDto, ConstUtil.PASSPORT_ID));

            assertEquals(HttpStatus.NOT_FOUND, exception.getStatus());
            assertEquals(ConstUtil.CLIENT_ID_NOT_FOUND, exception.getMessage());
            verify(clientRepository, times(1)).findById(userId);
            verifyNoInteractions(passportMapper);
            verifyNoInteractions(passportRepository);
        }

        @Test
        @DisplayName("Обновление паспорта - проверка вызова маппера с правильными параметрами")
        void updateIndividualsPassportVerifyMapperCalledCorrectly() {
            UUID clientId = UUID.randomUUID();
            PassportUpdateRequestDto requestDto = PassportTestUtil.createValidPassportUpdateRequest(
                clientId);
            Client client = new Client();
            Passport existingPassport = new Passport();
            existingPassport.setId(ConstUtil.PASSPORT_ID);
            client.getPassports().add(existingPassport);

            when(clientRepository.findById(clientId)).thenReturn(Optional.of(client));
            when(passportRepository.save(any(Passport.class))).thenReturn(existingPassport);

            clientService.updateClientPassport(requestDto, ConstUtil.PASSPORT_ID);

            verify(passportMapper, times(1))
                .updatePassportFromDto(requestDto.passport(), existingPassport);
        }
    }

    @Nested
    @DisplayName("Тесты для работы с паспортами")
    class PassportTests {

        @Test
        @DisplayName("Тест добавления паспорта пользователю: успешное добавление паспорта")
        void addPassportToClient_shouldAddPassportForClientAndReturnPassport() {
            Client client = ClientUtil.getClient();
            client.setPassports(new ArrayList<>());
            PassportRequestDto requestDto = PassportRequestDtoUtil.getValidDto();

            when(clientRepository.findById(client.getId())).thenReturn(Optional.of(client));
            when(passportService.addPassport(requestDto)).thenReturn(
                PassportResponseDtoUtil.getValidDto());

            PassportResponseDto response = clientService.addPassportToClient(client.getId(),
                requestDto);

            assertNotNull(response);
            assertEquals(requestDto.department(), response.department());
        }

        @Test
        @DisplayName("Тест добавления паспорта пользователю: успешное обновление существующего паспорта")
        void addPassportToClient_whenPassportExist_shouldUpdatePassportAndReturnPassport() {
            Client client = ClientUtil.getClient();
            Passport existingPassport = PassportTestUtil.getPassport();
            client.setPassports(new ArrayList<>());
            client.getPassports().add(existingPassport);

            PassportRequestDto requestDto = PassportRequestDtoUtil.getValidDto();
            PassportResponseDto passportResponseDto = PassportResponseDtoUtil.getValidDto();

            when(clientRepository.findById(client.getId()))
                .thenReturn(Optional.of(client));
            when(passportService.addPassport(requestDto)).thenReturn(passportResponseDto);

            PassportResponseDto response = clientService.addPassportToClient(client.getId(),
                requestDto);

            assertNotNull(response);
            assertEquals(requestDto.department(), response.department());
            verify(passportService, never()).deletePassport(any());
        }

        @Test
        @DisplayName("Тест изменения профиля пользователя: ошибка, если пользователь не найден")
        void addPassportToClient_whenClientNotExist_shouldThrowException() {
            PassportRequestDto requestDto = PassportRequestDtoUtil.getValidDto();

            when(clientRepository.findById(ConstUtil.TEST_CLIENT_ID))
                .thenReturn(Optional.empty());

            assertThrows(ClientNotFoundException.class,
                () -> clientService.addPassportToClient(ConstUtil.TEST_CLIENT_ID, requestDto));

            verify(clientRepository, times(1)).findById(ConstUtil.TEST_CLIENT_ID);
            verifyNoMoreInteractions(clientRepository);
            verifyNoInteractions(passportRepository, passportMapper);
        }
    }

    @Nested
    @DisplayName("Тесты для работы с адресами пользователя")
    class AddressTests {

        private Client client;
        private ClientAddress clientAddressReg;
        private ClientAddress clientAddressRes;
        private UpdateAddressesForClientRequestDto validRequest;
        private AddressResponseDto addressResponse;

        @BeforeEach
        void setUp() {
            client = ClientUtil.getClient();
            client.setId(ConstUtil.TEST_CLIENT_ID2);
            List<ClientAddress> clientAddresses = new ArrayList<>();
            client.setClientAddresses(clientAddresses);
            validRequest = UpdateAddressesForClientRequestDtoUtil.getValidDto();
            addressResponse = AddressResponseDtoUtil.getValidAddress();
            clientAddressReg = new ClientAddress();
            clientAddressReg.setAddress(AddressUtil.getValidAddress());
            clientAddressReg.setType(ClientAddressType.RESIDENCE);
            clientAddressRes = new ClientAddress();
            clientAddressRes.setAddress(AddressUtil.getValidAddress());
            clientAddressRes.setType(ClientAddressType.REGISTRATION);
        }

        @Test
        @DisplayName("Обновление адресов: успешная замена существующих адресов")
        void updateAddresses_shouldReplaceExistingAddresses() {
            client.getClientAddresses().add(clientAddressReg);
            client.getClientAddresses().add(clientAddressRes);

            when(clientRepository.findById(client.getId())).thenReturn(Optional.of(client));
            when(addressService.addAddress(any())).thenReturn(addressResponse);

            UpdateAddressesForClientResponseDto response =
                clientService.addAddressToIndividual(client.getId(), validRequest);

            assertNotNull(response);
            verify(addressService, times(2)).deleteAddress(any());
            verify(addressService, times(2)).addAddress(any());
            verify(clientRepository).save(client);
        }

        @Test
        @DisplayName("Обновление адресов: ошибка при отсутствии пользователя")
        void updateAddresses_whenClientNotFound_shouldThrowException() {
            when(clientRepository.findById(client.getId())).thenReturn(Optional.empty());

            ClientNotFoundException exception = assertThrows(ClientNotFoundException.class,
                () -> clientService.addAddressToIndividual(client.getId(), validRequest));

            assertEquals(ConstUtil.CLIENT_ID_NOT_FOUND, exception.getMessage());
            assertEquals(HttpStatus.NOT_FOUND, exception.getStatus());
            verifyNoInteractions(addressService);
        }

        @Test
        @DisplayName("Тест обновление адреса проживания пользователю: ошибка, если пользователь не найден")
        void updatePostAddressToIndividual_whenClientNotExist_shouldThrowException() {
            Client client = ClientUtil.getClient();
            UpdateAddressesForClientRequestDto requestDto =
                UpdateAddressesForClientRequestDtoUtil.getValidDto();

            when(clientRepository.findById(client.getId())).thenReturn(Optional.empty());

            ClientNotFoundException response = assertThrows(ClientNotFoundException.class,
                () -> clientService.addAddressToIndividual(client.getId(), requestDto));

            assertNotNull(ConstUtil.CLIENT_ID_NOT_FOUND, response.getMessage());
            assertEquals(HttpStatus.NOT_FOUND, response.getStatus());

            verify(addressService, never()).addAddress(requestDto.addressPost());
            verify(clientRepository, never()).save(client);
        }
    }

    @Nested
    @DisplayName("Тесты для удаления пользователей")
    class DeleteUserTests {

        @Test
        @DisplayName("Тест успешное удаление пользователя из Keycloak и БД по его id")
        void deleteUserByIdSuccess() {
            Client client = ClientUtil.getClient();
            client.setKeycloakId(ConstUtil.KEYCLOAK_ID);
            when(clientRepository.findById(client.getId())).thenReturn(Optional.of(client));

            clientService.deleteClient(client.getId());

            verify(keycloakService).deleteKeycloakUser(client.getKeycloakId().toString());
            verify(clientRepository).deleteById(client.getId());
        }

        @Test
        @DisplayName("Тест бросает исключение, если при удалении по id пользователь не найден")
        void deleteUserByIdIfUserNotFound() {
            when(clientRepository.findById(any())).thenReturn(Optional.empty());

            assertThrows(ClientNotFoundException.class,
                () -> clientService.deleteClient(ConstUtil.TEST_CLIENT_ID));

            verifyNoInteractions(keycloakService);
            verify(clientRepository, never()).deleteById(any());
        }
    }
}
