package resource;

import java.io.FileReader;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.List;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.reflect.TypeToken;

public class GraduateSchoolLoader {

    private static final String FILE_PATH =
            "data/graduate-schools.json";

    public List<GraduateSchool> load() throws IOException {

        // JSONファイルを読み込む
        try (FileReader reader = new FileReader(FILE_PATH)) {

            // JSONをJsonObjectに変換
            JsonObject json = JsonParser.parseReader(reader)
                    .getAsJsonObject();

            // subjectsを取得
            var subjects = json.getAsJsonArray("subjects");

            // List<GraduateSchool>の型情報を取得
            Type type = new TypeToken<List<GraduateSchool>>() {}.getType();

            // JSONをList<GraduateSchool>に変換
            return new Gson().fromJson(subjects, type);
        }
    }
}