package com.cse5382.assignment.Repository;
import com.cse5382.assignment.Model.PhoneBookEntry;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Component;
import com.cse5382.assignment.Model.PhoneBookEntry;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import javax.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.IntStream;

@Component
public class PhoneBookRepository {

    private final List<PhoneBookEntry> list = new ArrayList<>();
    private final ObjectMapper objectMapper = new ObjectMapper();

    @Value("${phonebook.filepath}")
    private String filePath;

    // Load entries from file when the application starts
    @PostConstruct
    public void init() {
        try {
            File file = new File(filePath);
            if (file.exists()) {
                List<PhoneBookEntry> loaded = objectMapper.readValue(file, new TypeReference<List<PhoneBookEntry>>() {});
                list.addAll(loaded);
            }
        } catch (IOException e) {
            throw new RuntimeException("Failed to load phonebook from file", e);
        }
    }

    // Save current list to file
    private void persist() {
        try {
            objectMapper.writerWithDefaultPrettyPrinter().writeValue(new File(filePath), list);
        } catch (IOException e) {
            throw new RuntimeException("Failed to write phonebook to file", e);
        }
    }

    public List<PhoneBookEntry> list() {
        return new ArrayList<>(list); // Return a copy to avoid external modification
    }

    public void save(String name, String phoneNumber) {
        PhoneBookEntry phoneBookEntry = new PhoneBookEntry();
        phoneBookEntry.setPhoneNumber(phoneNumber);
        phoneBookEntry.setName(name);
        list.add(phoneBookEntry);
        persist();
    }

    public void deleteByName(String name) {
        int index = IntStream.range(0, list.size())
                .filter(i -> list.get(i).getName().equals(name))
                .findFirst()
                .orElse(-1);
        if (index != -1) {
            list.remove(index);
            persist();
        }
    }

    public void deleteByNumber(String phoneNumber) {
        int index = IntStream.range(0, list.size())
                .filter(i -> list.get(i).getPhoneNumber().equals(phoneNumber))
                .findFirst()
                .orElse(-1);
        if (index != -1) {
            list.remove(index);
            persist();
        }
    }
}
