package ru.astondevs.mycare.service.impl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.lenient;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static ru.astondevs.mycare.util.ExceptionMessage.EXCEPTION_MESSAGE_PATTERN;

import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Join;
import jakarta.persistence.criteria.JoinType;
import jakarta.persistence.criteria.Root;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.text.MessageFormat;
import java.time.LocalDate;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Stream;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import ru.astondevs.mycare.dto.request.BlockRequestDto;
import ru.astondevs.mycare.dto.response.BlockResponseDto;
import ru.astondevs.mycare.exception.FeedbackNotFoundException;
import ru.astondevs.mycare.exception.ModeratorNotFoundException;
import ru.astondevs.mycare.mapper.BlockMapper;
import ru.astondevs.mycare.model.entity.Block;
import ru.astondevs.mycare.model.entity.Feedback;
import ru.astondevs.mycare.model.entity.Moderator;
import ru.astondevs.mycare.model.enums.BlockStatus;
import ru.astondevs.mycare.model.enums.BlockingPeriod;
import ru.astondevs.mycare.repository.InfoBlockRepository;
import ru.astondevs.mycare.repository.InfoFeedbackRepository;
import ru.astondevs.mycare.repository.InfoModeratorRepository;
import ru.astondevs.mycare.util.ConstUtil;
import ru.astondevs.mycare.util.ExceptionMessage;
import ru.astondevs.mycare.util.model.ModeratorUtil;

@ExtendWith(MockitoExtension.class)
class InfoBlockServiceImplTest {

    @Mock
    private InfoBlockRepository infoBlockRepository;

    @Mock
    private BlockMapper blockMapper;

    @Mock
    private InfoModeratorRepository infoModeratorRepository;
    @Mock
    private InfoFeedbackRepository infoFeedbackRepository;

    @Mock
    private CriteriaBuilder criteriaBuilder;

    @Mock
    private CriteriaQuery<Block> criteriaQuery;

    @Mock
    private Root<Block> root;

    @Mock
    private Join feedbackJoin;

    private Moderator moderator = ModeratorUtil.getModerator();

    @InjectMocks
    private InfoBlockServiceImpl infoBlockService;

    private BlockRequestDto requestDto;

    @BeforeEach
    void setup() {
        requestDto = new BlockRequestDto(
            UUID.randomUUID(),
            UUID.randomUUID(),
            UUID.randomUUID(),
            BlockStatus.BLOCK,
            "spam",
            BlockingPeriod.MONTH
        );
    }

    @Test
    void enumAccess_shouldReturnCorrectName() {
        BlockStatus status = BlockStatus.BLOCK;

        assertEquals("BLOCK", status.name());
    }

    @Test
    @DisplayName("Возврат 2х блокировок")
    void getAllBlocks_shouldReturnTwoBlocks() {
        PageRequest pageable = PageRequest.of(0, 10);
        LocalDate dateFrom = LocalDate.of(2024, 1, 1);
        LocalDate dateTo = LocalDate.of(2024, 12, 31);

        Block block1 = TestDataFactory.createBlock(dateFrom.plusDays(1), BlockStatus.BLOCK);
        Block block2 = TestDataFactory.createBlock(dateTo.minusDays(1), BlockStatus.BLOCK);

        BlockResponseDto dto1 = TestDataFactory.createDto(block1);
        BlockResponseDto dto2 = TestDataFactory.createDto(block2);

        when(infoBlockRepository.findAll(any(Specification.class), any(Pageable.class)))
            .thenReturn(new PageImpl<>(List.of(block1, block2), pageable, 2));
        when(blockMapper.toBlockResponseDto(block1)).thenReturn(dto1);
        when(blockMapper.toBlockResponseDto(block2)).thenReturn(dto2);

        Page<BlockResponseDto> result = infoBlockService.getAllBlocks(
            BlockStatus.BLOCK, "user", dateFrom, dateTo, pageable
        );

        assertEquals(2, result.getTotalElements());
        assertTrue(result.getContent().containsAll(List.of(dto1, dto2)));
        verify(infoBlockRepository).findAll(any(Specification.class), any(Pageable.class));
    }

    @Test
    @DisplayName("Возврат пустой страницы")
    void getAllBlocks_shouldReturnEmptyPageIfNoMatches() {
        PageRequest pageable = PageRequest.of(0, 10);
        when(infoBlockRepository.findAll(any(Specification.class), any(Pageable.class)))
            .thenReturn(new PageImpl<>(Collections.emptyList()));

        Page<BlockResponseDto> result = infoBlockService.getAllBlocks(
            BlockStatus.BLOCK, "non-existent", null, null, pageable
        );

        assertTrue(result.isEmpty());
        verify(blockMapper, never()).toBlockResponseDto(any());
    }

    @Test
    @DisplayName("Фильтрация по shortName")
    void getAllBlocks_shouldFilterByShortName() {
        Feedback feedback = new Feedback();
        feedback.setShortName("Ivan Petrov");
        Block matchingBlock = TestDataFactory.createBlockWithFeedback(feedback);

        when(infoBlockRepository.findAll(any(Specification.class), any(Pageable.class)))
            .thenReturn(new PageImpl<>(List.of(matchingBlock)));

        Page<BlockResponseDto> result = infoBlockService.getAllBlocks(
            BlockStatus.BLOCK, "ivan", null, null, PageRequest.of(0, 10)
        );

        assertEquals(1, result.getTotalElements());
    }

    @Test
    @DisplayName("Комбинированная фильтрация по имени и дате")
    void getAllBlocks_shouldApplyCombinedFilters() {
        LocalDate startDate = LocalDate.of(2024, 1, 1);
        LocalDate endDate = LocalDate.of(2024, 1, 31);

        Feedback feedback = new Feedback();
        feedback.setShortName("Petr Kolesnikov");
        Block matchingBlock = TestDataFactory.createBlockWithFeedback(
            feedback, startDate.plusDays(5)
        );

        when(infoBlockRepository.findAll(any(Specification.class), any(Pageable.class)))
            .thenReturn(new PageImpl<>(List.of(matchingBlock)));

        Page<BlockResponseDto> result = infoBlockService.getAllBlocks(
            BlockStatus.BLOCK, "petr", startDate, endDate, PageRequest.of(0, 10)
        );

        assertEquals(1, result.getTotalElements());
    }

    @ParameterizedTest(name = "{0}")
    @MethodSource("specificationCases")
    void buildSpecification_shouldApplyFiltersCorrectly(
        String testName,
        BlockStatus status,
        String textPart,
        LocalDate dateFrom,
        LocalDate dateTo,
        boolean expectShortName,
        boolean expectDateFrom,
        boolean expectDateTo
    ) throws Exception {
        lenient().when(root.join(eq("feedback"), eq(JoinType.LEFT))).thenReturn(feedbackJoin);

        Specification<Block> spec = getSpecification(status, textPart, dateFrom, dateTo);

        spec.toPredicate(root, criteriaQuery, criteriaBuilder);

        if (expectShortName) {
            verify(criteriaBuilder).like(any(), eq(ConstUtil.BLOCK_PATTERN));
        } else {
            verify(criteriaBuilder, never()).like(any(), eq(ConstUtil.BLOCK_PATTERN));
        }

        if (expectDateFrom) {
            verify(criteriaBuilder).greaterThanOrEqualTo(any(), eq(ConstUtil.BLOCK_START_OF_DAY));
        } else {
            verify(criteriaBuilder, never())
                .greaterThanOrEqualTo(any(), eq(ConstUtil.BLOCK_START_OF_DAY));
        }

        if (expectDateTo) {
            verify(criteriaBuilder).lessThanOrEqualTo(any(), eq(ConstUtil.BLOCK_END_DATE));
        } else {
            verify(criteriaBuilder, never()).lessThanOrEqualTo(any(), eq(ConstUtil.BLOCK_END_DATE));
        }
    }

    static Stream<Arguments> specificationCases() {
        return Stream.of(
            Arguments.of("Все параметры заданы", ConstUtil.BLOCK_STATUS,
                ConstUtil.BLOCK_SHORT_NAME_PART, ConstUtil.BLOCK_DATE_FROM, ConstUtil.BLOCK_DATE_TO,
                true, true, true),
            Arguments.of("Нет shortName", ConstUtil.BLOCK_STATUS, null,
                ConstUtil.BLOCK_DATE_FROM, ConstUtil.BLOCK_DATE_TO, false, true, true),
            Arguments.of("Нет dateFrom", ConstUtil.BLOCK_STATUS, ConstUtil.BLOCK_SHORT_NAME_PART,
                null, ConstUtil.BLOCK_DATE_TO, true, false, true),
            Arguments.of("Нет dateTo", ConstUtil.BLOCK_STATUS, ConstUtil.BLOCK_SHORT_NAME_PART,
                ConstUtil.BLOCK_DATE_FROM, null, true, true, false)
        );
    }

    @Test
    @DisplayName("Ошибка, если модератор не найден")
    void handleBlockOperation_shouldThrowIfModeratorNotFound() {
        when(infoModeratorRepository.findByUserId(requestDto.moderatorId()))
            .thenReturn(Optional.empty());

        ModeratorNotFoundException ex = assertThrows(ModeratorNotFoundException.class,
            () -> infoBlockService.handleBlockOperation(requestDto));

        assertEquals(ExceptionMessage.MODERATOR_NOT_FOUND + ": " + requestDto.moderatorId(),
            ex.getMessage());
    }

    private Specification<Block> getSpecification(BlockStatus status, String textPart,
        LocalDate dateFrom, LocalDate dateTo)
        throws NoSuchMethodException, IllegalAccessException, InvocationTargetException {
        Method buildMethod = InfoBlockServiceImpl.class.getDeclaredMethod(
            "buildSpecification", BlockStatus.class, String.class, LocalDate.class, LocalDate.class
        );
        buildMethod.setAccessible(true);

        Specification<Block> spec = (Specification<Block>) buildMethod.invoke(
            infoBlockService, status, textPart, dateFrom, dateTo
        );

        buildMethod.setAccessible(false);
        return spec;
    }

    @Test
    @DisplayName("handleBlockOperation бросает FeedbackNotFoundException если Feedback не находится по feedbackId")
    void handleBlockOperation_shouldThrowIfFeedbackNotFound() {
        Block entity = new Block();
        entity.setUserId(requestDto.userId());
        entity.setBlockStatus(requestDto.blockStatus());
        entity.setBlockReason(requestDto.blockReason());
        entity.setBlockingPeriod(requestDto.blockingPeriod());
        when(infoModeratorRepository.findByUserId(requestDto.moderatorId())).thenReturn(
            Optional.of(moderator));

        entity.setModerator(moderator);

        when(blockMapper.dtoToEntity(eq(requestDto))).thenReturn(entity);

        when(infoFeedbackRepository.findByFeedbackId(eq(requestDto.feedbackId())))
            .thenReturn(Optional.empty());
        FeedbackNotFoundException feedbackNotFoundException = assertThrows(
            FeedbackNotFoundException.class,
            () -> infoBlockService.handleBlockOperation(requestDto));

        assertEquals(
            MessageFormat.format(EXCEPTION_MESSAGE_PATTERN, ExceptionMessage.FEEDBACKS_NOT_FOUND,
                requestDto.feedbackId()), feedbackNotFoundException.getMessage()
        );
    }
}
