package resource;

import java.util.ArrayList;
import java.util.HashSet;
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
			Set<String> fieldNouns = analyzer.extractNouns(field.getNameJa());

			/*
			System.out.println("研究分野: " + field.getNameJa());
			System.out.println("検索名詞: " + fieldNouns);
			*/
			
			if (fieldNouns.isEmpty()) {
				continue;
			}

			for (GraduateSchool s : schools) {

				// 科目名とテーマの名詞をまとめる
				Set<String> targetNouns = new HashSet<>();

				targetNouns.addAll(
						analyzer.extractNouns(s.getSubjectName()));

				if (s.getThemes() != null) {
					for (GraduateSchool.Theme theme : s.getThemes()) {
						targetNouns.addAll(
								analyzer.extractNouns(theme.getLabel()));
					}
				}
				
				/*System.out.println("大学院: " + s.getUniversityName());
				System.out.println("科目: " + s.getSubjectName());
				System.out.println("対象名詞: " + targetNouns);
				System.out.println("一致判定: " + targetNouns.containsAll(fieldNouns));
				*/
				
				// 検索語がすべて含まれているか判定
				boolean matched = fieldNouns.stream()
						.anyMatch(targetNouns::contains);

				if (matched && !result.contains(s)) {
					result.add(s);
				}
			}
		}

		return result;
	}
}