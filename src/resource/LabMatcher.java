package resource;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class LabMatcher {

    private JapaneseTextAnalyzer analyzer = new JapaneseTextAnalyzer();
    private List<GraduateSchool> schools;

    public LabMatcher(List<GraduateSchool> schools) {
        this.schools = schools;
    }

    public List<GraduateSchool> search(List<ResearchField> fields) {

        List<GraduateSchool> result = new ArrayList<>();

        for (ResearchField field : fields) {

            // 研究分野から名詞を抽出
            Set<String> fieldNouns =
                    analyzer.extractNouns(field.getNameJa());

            if (fieldNouns.isEmpty()) {
                continue;
            }

            for (GraduateSchool s : schools) {

                // 科目名から名詞を抽出
                Set<String> subjectNouns =
                        analyzer.extractNouns(s.getSubjectName());

                // テーマから名詞を抽出
                Set<String> themeNouns = new java.util.HashSet<>();

                if (s.getThemes() != null) {
                    for (GraduateSchool.Theme theme : s.getThemes()) {
                        themeNouns.addAll(
                                analyzer.extractNouns(theme.getLabel())
                        );
                    }
                }

                // 科目名またはテーマに検索語が含まれるか
                boolean subjectMatch =
                        subjectNouns.containsAll(fieldNouns);

                boolean themeMatch =
                        themeNouns.containsAll(fieldNouns);

                if (subjectMatch || themeMatch) {
                    if (!result.contains(s)) {
                        result.add(s);
                    }
                }
            }
        }

        return result;
    }
}