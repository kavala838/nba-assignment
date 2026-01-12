package com.nba.dp2.util;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

public final class CsvUtil {

    private static final String OUTPUT_DIR = "build/outputs";

    private CsvUtil() {}

    public static Path writeCsv(String fileName, List<String> items) {
        try {
            Files.createDirectories(Paths.get(OUTPUT_DIR));

            Path file = Paths.get(OUTPUT_DIR, fileName + ".csv");

            Files.write(file, items);

            return file;
        } catch (IOException e) {
            throw new RuntimeException("Failed to write CSV: " + fileName, e);
        }
    }
}
