package resource;

import java.io.FileReader;
import java.io.Reader;

import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVParser;
import org.apache.commons.csv.CSVRecord;

public class CSVLoader {

    public static void main(String[] args) {

        try (Reader reader = new FileReader("data/research-fields.csv");
             CSVParser parser = CSVFormat.DEFAULT.builder()
                 .setHeader()
                 .setSkipHeaderRecord(true)
                 .get()
                 .parse(reader)) {

            for (CSVRecord record : parser) {
                System.out.println(record.get("name_ja"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}