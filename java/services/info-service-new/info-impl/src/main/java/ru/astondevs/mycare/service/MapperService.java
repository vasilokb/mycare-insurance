package ru.astondevs.mycare.service;

public interface MapperService {
    <T> String mapPayload(T responseDto, Class<T> clazz);
}
