package resource;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Recommend {

    private JapaneseTextAnalyzer analyzer = new JapaneseTextAnalyzer();

    // ランキング作成
    public List<GraduateSchool> ranking(
            List<GraduateSchool> schools,
            List<ResearchField> fields) {

        List<GraduateSchool> result = new ArrayList<>(schools);

        result.sort((s1, s2) ->
                Integer.compare(
                        getScore(s2, fields),
                        getScore(s1, fields)
                )
        );

        return result;
    }

    // 一致数を計算
    private int getScore(
            GraduateSchool school,
            List<ResearchField> fields) {

        Set<String> targetNouns = new HashSet<>();

        targetNouns.addAll(
                analyzer.extractNouns(school.getSubjectName())
        );

        if (school.getThemes() != null) {
            for (GraduateSchool.Theme theme : school.getThemes()) {
                targetNouns.addAll(
                        analyzer.extractNouns(theme.getLabel())
                );
            }
        }

        int score = 0;

        for (ResearchField field : fields) {

            Set<String> fieldNouns =
                    analyzer.extractNouns(field.getNameJa());

            for (String noun : fieldNouns) {
                if (targetNouns.contains(noun)) {
                    score++;
                }
            }
        }

        return score;
    }

    // 除外処理
    public List<GraduateSchool> exclusion(
            List<GraduateSchool> schools,
            List<GraduateSchool> excluded) {

        List<GraduateSchool> result = new ArrayList<>(schools);

        result.removeAll(excluded);

        return result;
    }
}