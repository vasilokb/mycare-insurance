package ru.astondevs.mycare.service.impl;

import java.time.LocalDate;
import java.util.UUID;
import ru.astondevs.mycare.dto.response.BlockResponseDto;
import ru.astondevs.mycare.model.entity.Block;
import ru.astondevs.mycare.model.entity.Feedback;
import ru.astondevs.mycare.model.entity.Moderator;
import ru.astondevs.mycare.model.enums.BlockStatus;
import ru.astondevs.mycare.model.enums.BlockingPeriod;

class TestDataFactory {

    static Block createBlock(LocalDate date, BlockStatus status) {
        Block block = new Block();
        block.setBlockId(UUID.randomUUID());
        block.setUserId(UUID.randomUUID());
        block.setBlockStatus(status);
        block.setOperationDateTime(date.atStartOfDay());

        Moderator moderator = new Moderator();
        moderator.setInsuranceSpecialistId(UUID.randomUUID());
        block.setModerator(moderator);

        Feedback feedback = new Feedback();
        feedback.setShortName("Default Name");
        feedback.setFeedbackId(UUID.randomUUID());
        block.setFeedback(feedback);

        return block;
    }

    static Block createBlockWithFeedback(Feedback feedback) {
        Block block = createBlock(LocalDate.now(), BlockStatus.BLOCK);
        block.setFeedback(feedback);
        return block;
    }

    static Block createBlockWithFeedback(Feedback feedback, LocalDate date) {
        Block block = createBlock(date, BlockStatus.BLOCK);
        block.setFeedback(feedback);
        return block;
    }

    static BlockResponseDto createDto(Block block) {
        return new BlockResponseDto(
            block.getBlockId(),
            block.getBlockStatus(),
            block.getOperationDateTime(),
            "TestUser",
            block.getModerator().getInsuranceSpecialistId(),
            "Test reason",
            BlockingPeriod.MONTH,
            block.getFeedback().getFeedbackId(),
            block.getUserId(),
            block.getFeedback().getIsIndividual(),
            block.getFeedback().getText(),
            block.getFeedback().getRating(),
            block.getFeedback().getStartDatetime()
        );
    }
}
