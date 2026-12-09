package com.orangehrm.utils;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** Loads testdata.json and gives each block to the DataProviders. */
public final class JsonDataReader {

    private static final String DATA_FILE = "testdata/testdata.json";
    private static final ObjectMapper MAPPER = new ObjectMapper();
    private static JsonNode root;

    private JsonDataReader() {
    }

    private static synchronized JsonNode root() {
        if (root == null) {
            try (InputStream input = JsonDataReader.class.getClassLoader().getResourceAsStream(DATA_FILE)) {
                if (input == null) {
                    throw new IllegalStateException(DATA_FILE + " was not found on the classpath");
                }
                root = MAPPER.readTree(input);
            } catch (IOException e) {
                throw new IllegalStateException("Could not read " + DATA_FILE, e);
            }
        }
        return root;
    }


    public static List<Map<String, String>> getRows(String blockName) {
        JsonNode block = root().get(blockName);
        if (block == null || !block.isArray()) {
            throw new IllegalArgumentException("Test data block missing or not an array: " + blockName);
        }
        List<Map<String, String>> rows = new ArrayList<>();
        for (JsonNode row : block) {
            Map<String, String> fields = new LinkedHashMap<>();
            row.fields().forEachRemaining(entry -> fields.put(entry.getKey(), entry.getValue().asText()));
            rows.add(fields);
        }
        return rows;
    }


    public static Map<String, String> getFirstRow(String blockName) {
        return getRows(blockName).get(0);
    }


    public static Object[][] asDataProvider(String blockName) {
        List<Map<String, String>> rows = getRows(blockName);
        Object[][] data = new Object[rows.size()][1];
        for (int i = 0; i < rows.size(); i++) {
            data[i][0] = rows.get(i);
        }
        return data;
    }
}
