package ru.astondevs.mycare.service.chain.company.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import ru.astondevs.mycare.dto.authority.AuthorityCreateDto;
import ru.astondevs.mycare.mapper.authority.AuthorityChainMapper;
import ru.astondevs.mycare.model.entity.Authority;
import ru.astondevs.mycare.model.entity.PersonForContact;
import ru.astondevs.mycare.repository.AuthorityRepository;
import ru.astondevs.mycare.service.chain.company.CompanyChainPart;
import ru.astondevs.mycare.service.chain.dto.CompanyProcessDto;

/**
 * Третья часть {@linkplain CompanyChainPart цепочки} процессов
 *
 * @author Egor Chagorov
 */
@Component
@Slf4j
@Order(3)
@RequiredArgsConstructor
public class MapAndSaveAuthorityChainPart implements CompanyChainPart {

    private final AuthorityChainMapper mapper;
    private final AuthorityRepository repository;

    /**
     * Метод для обработки данных компании и сохранения полномочий {@link PersonForContact контактного лица}
     */
    @Override
    public CompanyProcessDto process(CompanyProcessDto previous) {
        AuthorityCreateDto authorityDto = previous.getCompanyDto().getAuthority();

        Authority authority = mapper.mapToChainEntity(authorityDto);
        authority = mapper.setAdditionalFields(authority,
                previous.getPersonForContact(),
                authorityDto.getStartDate(),
                authorityDto.getExpirationDate());
        authority = repository.save(authority);

        previous.setAuthority(authority);

        return previous;
    }
}
