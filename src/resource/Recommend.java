package resource;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Recommend {

	// 同じ研究代表者・大学・所属の課題をまとめて順位付けする
	public List<LabCandidate> rankingLabs(List<ResearchProject> projects, String field) {
		List<LabCandidate> labs = new ArrayList<>();
		Set<String> words = analyzer.extractNouns(field);
		if (words.isEmpty())
			return labs;

		for (ResearchProject project : projects) {
			if (project.getResearcher().isBlank() || project.getInstitution().isBlank())
				continue;
			LabCandidate found = null;
			for (LabCandidate lab : labs) {
				if (lab.isSameResearcher(project)) {
					found = lab;
					break;
				}
			}
			if (found == null) {
				labs.add(new LabCandidate(project));
			} else {
				found.addProject(project);
			}
		}

		for (LabCandidate lab : labs) {
			Set<String> projectWords = new HashSet<>();
			for (ResearchProject project : lab.getProjects()) {
				projectWords.addAll(analyzer.extractNouns(project.getTitle()));
				if (project.getKeywords() != null) {
					for (String keyword : project.getKeywords()) {
						projectWords.addAll(analyzer.extractNouns(keyword));
					}
				}
			}
			int score = 0;
			for (String word : words) {
				if (projectWords.contains(word))
					score++;
			}
			lab.setScore(score);
		}
		// 入力と一致する名詞がない候補を除く
		for (int i = labs.size() - 1; i >= 0; i--) {
			if (labs.get(i).getScore() == 0)
				labs.remove(i);
		}
		labs.sort((a, b) -> Integer.compare(b.getScore(), a.getScore()));
		return labs;
	}

	// 推薦された大学と同じ大学の研究課題を集める
	public List<ResearchProject> findResearchProjects(
			GraduateSchool school, List<ResearchProject> projects) {

		List<ResearchProject> result = new ArrayList<>();

		for (ResearchProject project : projects) {
			if (school.getUniversityName() != null
					&& !school.getUniversityName().isBlank()
					&& school.getUniversityName().trim().equals(project.getInstitution().trim())) {
				result.add(project);
			}
		}

		return result;
	}

	private JapaneseTextAnalyzer analyzer = new JapaneseTextAnalyzer();

	// ランキング作成
	public List<GraduateSchool> ranking(
			List<GraduateSchool> schools,
			List<ResearchField> fields) {

		List<GraduateSchool> result = new ArrayList<>(schools);

		result.sort((s1, s2) -> Integer.compare(
				getScore(s2, fields),
				getScore(s1, fields)));

		return result;
	}

	// 一致数を計算
	private int getScore(
			GraduateSchool school,
			List<ResearchField> fields) {

		Set<String> targetNouns = new HashSet<>();

		targetNouns.addAll(
				analyzer.extractNouns(school.getSubjectName()));

		if (school.getThemes() != null) {
			for (GraduateSchool.Theme theme : school.getThemes()) {
				targetNouns.addAll(
						analyzer.extractNouns(theme.getLabel()));
			}
		}

		int score = 0;

		for (ResearchField field : fields) {

			Set<String> fieldNouns = analyzer.extractNouns(field.getNameJa());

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
