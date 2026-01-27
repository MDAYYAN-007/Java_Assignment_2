package util;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.List;

public class CSVReaderUtil {

    // Loading data from CSV files using BufferedReader and FileReader
    public static List<String[]> readCSV(String path) {
        List<String[]> rows = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(path))) {
            br.readLine(); // Skipping the first line (column names)
            String line;

            while ((line = br.readLine()) != null) {
                rows.add(line.split(","));
            }
        } catch (Exception e) {
            System.out.println("Error reading file: " + path);
        }

        return rows;
    }

    // Using this only for movies dataset so that we can handle actorIds properly
    public static List<String> readRawLines(String path) {
        List<String> lines = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(path))) {
            br.readLine(); // skip the column names
            String line;

            while ((line = br.readLine()) != null) {
                lines.add(line);
            }
        } catch (Exception e) {
            System.out.println("Error reading file: " + path);
        }

        return lines;
    }
}
