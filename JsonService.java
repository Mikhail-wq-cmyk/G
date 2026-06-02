package com.legacy.hotelserver.services;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class JsonService {

    private final ObjectMapper mapper;

    public JsonService() {
        mapper = new ObjectMapper();
        mapper.enable(SerializationFeature.INDENT_OUTPUT);
    }

    public <T> List<T> readList(String path, TypeReference<List<T>> type) {
        try {
            File file = new File(path);

            // Создаём папку, если её нет
            if (!file.getParentFile().exists()) {
                file.getParentFile().mkdirs();
            }

            // Создаём файл, если его нет
            if (!file.exists()) {
                mapper.writeValue(file, new ArrayList<>());
                return new ArrayList<>();
            }

            // Если файл пустой — возвращаем пустой список
            if (file.length() == 0) {
                return new ArrayList<>();
            }

            return mapper.readValue(file, type);

        } catch (Exception e) {
            throw new RuntimeException("Ошибка чтения файла: " + path, e);
        }
    }

    public <T> void writeList(String path, List<T> data) {
        try {
            File file = new File(path);

            if (!file.getParentFile().exists()) {
                file.getParentFile().mkdirs();
            }

            mapper.writeValue(file, data);

        } catch (Exception e) {
            throw new RuntimeException("Ошибка записи файла: " + path, e);
        }
    }
}
