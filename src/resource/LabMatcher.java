package resource;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class LabMatcher {
	private JapaneseTextAnalyzer analyzer = new JapaneseTextAnalyzer();
	public List<String> search(
			List<ResearchField> fields) {

		List<ResearchField> result = new ArrayList<>();

		//Set<String> nouns = analyzer.extractNouns(input);

		for (ResearchField field : fields) {

			Set<String> fieldNouns = analyzer.extractNouns(field.getNameJa());

			if (fieldNouns.containsAll(nouns)) {
				result.add(field);
			}
		}

		return result;
	}
}
