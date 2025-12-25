package ru.astondevs.mycare.service;

import ru.astondevs.mycare.dto.BlockContext;

public interface BlockStrategy {
    void apply(BlockContext context);
}
