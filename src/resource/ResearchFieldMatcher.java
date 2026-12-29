package resource;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class ResearchFieldMatcher {

    private JapaneseTextAnalyzer analyzer =
            new JapaneseTextAnalyzer();

    public List<ResearchField> search(
            List<ResearchField> fields, String input) {

        List<ResearchField> result = new ArrayList<>();

        Set<String> nouns = analyzer.extractNouns(input);

        System.out.println("検索語：" + nouns);

        for (ResearchField field : fields) {

            Set<String> fieldNouns =
                    analyzer.extractNouns(field.getNameJa());

            if (fieldNouns.containsAll(nouns)) {
                result.add(field);
            }
        }

        return result;
    }
}
