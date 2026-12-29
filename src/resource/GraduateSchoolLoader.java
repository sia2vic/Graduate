package resource;

import java.io.IOException;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

public class GraduateSchoolLoader {

    private static final String FILE_PATH =
            "data/graduate-schools.json";

    private final Gson gson = new Gson();

    /**
     * JSONファイルを読み込む
     */
    public JsonObject load() throws IOException {

        Path path = Path.of(FILE_PATH);

        try (Reader reader = Files.newBufferedReader(
                path, StandardCharsets.UTF_8)) {

            return JsonParser.parseReader(reader)
                    .getAsJsonObject();
        }
    }
}