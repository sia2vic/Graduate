
package resource;

import java.io.FileReader;
import java.io.Reader;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVParser;
import org.apache.commons.csv.CSVRecord;

public class CSVLoader {

    public static <T> List<T> loadCSV(
            String path,
            Class<T> clazz) {

        List<T> list = new ArrayList<>();

        try (Reader reader = new FileReader(path);
             CSVParser parser = CSVFormat.DEFAULT.builder()
                     .setHeader()
                     .setSkipHeaderRecord(true)
                     .get()
                     .parse(reader)) {

            // クラスのフィールドを取得
            Field[] fields = clazz.getDeclaredFields();

            for (CSVRecord record : parser) {

                // インスタンス生成
                T obj = clazz.getDeclaredConstructor().newInstance();

                for (Field field : fields) {

                    String name = field.getName();

                    // CSVに同じ名前の列があるか確認
                    if (!record.isMapped(name)) {
                        continue;
                    }

                    field.setAccessible(true);

                    String value = record.get(name);

                    // 型に応じて変換
                    Class<?> type = field.getType();

                    if (type == String.class) {
                        field.set(obj, value);

                    } else if (type == int.class || type == Integer.class) {
                        field.set(obj, Integer.parseInt(value));

                    } else if (type == long.class || type == Long.class) {
                        field.set(obj, Long.parseLong(value));

                    } else if (type == double.class || type == Double.class) {
                        field.set(obj, Double.parseDouble(value));

                    } else if (type == float.class || type == Float.class) {
                        field.set(obj, Float.parseFloat(value));

                    } else if (type == boolean.class || type == Boolean.class) {
                        field.set(obj, Boolean.parseBoolean(value));
                    }
                }

                list.add(obj);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
}
