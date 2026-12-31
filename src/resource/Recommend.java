package resource;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class Recommend {

    // 研究室候補ごとに参考書を最大2冊選ぶ
    public List<LabRecommendation> recommendBooks(List<LabCandidate> labs,
            List<GraduateSchool> schools, String field) throws InterruptedException {
        List<LabRecommendation> results = new ArrayList<>();
        Map<String, List<NdlBook>> cache = new HashMap<>();
        NdlBooksClient client = new NdlBooksClient();

        for (LabCandidate lab : labs) {
            String word = isAiField(field) ? "人工知能" : field;
            GraduateSchool examSubject = null;
            for (GraduateSchool subject : findExamSubjects(lab, schools)) {
                GraduateSchool.Theme theme = findTheme(subject, field);
                if (theme != null) {
                    word = theme.getLabel();
                    examSubject = subject;
                    break;
                }
            }

            List<NdlBook> books = cache.get(word);
            if (books == null) {
                try {
                    books = client.search(word);
                    cache.put(word, books);
                } catch (IOException e) {
                    System.out.println("書籍検索に失敗しました。" + e.getMessage());
                    books = new ArrayList<>();
                }
            }
            List<NdlBook> selected = new ArrayList<>();
            for (NdlBook book : books) {
                if (selected.size() == 2) break;
                selected.add(book);
            }
            results.add(new LabRecommendation(lab, word, examSubject, selected));
        }
        return results;
    }

    public List<PastExam> findPastExams(GraduateSchool school, List<PastExam> exams) {
        List<PastExam> result = new ArrayList<>();
        for (PastExam exam : exams) {
            if (school.getUniversityName().equals(exam.getUniversity_full_name())
                    && school.getDepartmentName().equals(exam.getDepartment_name())) {
                result.add(exam);
            }
        }
        return result;
    }

    // 研究室候補と大学・所属名が一致する入試科目を探す
    public List<GraduateSchool> findExamSubjects(LabCandidate lab, List<GraduateSchool> schools) {
        List<GraduateSchool> result = new ArrayList<>();
        String university = normalizeUniversity(lab.getUniversity());
        String department = normalizeName(lab.getDepartment());
        if (university.isEmpty() || department.isEmpty()) return result;
        for (GraduateSchool school : schools) {
            String schoolDepartment = normalizeName(school.getDepartmentName());
            // 研究科名の後ろに専攻・コース名がある場合も照合する
            if (university.equals(normalizeUniversity(school.getUniversityName()))
                    && (schoolDepartment.equals(department)
                        || schoolDepartment.startsWith(department + " "))) {
                result.add(school);
            }
        }
        return result;
    }

    private String normalizeName(String name) {
        if (name == null) return "";
        return name.replace('\u3000', ' ').trim().replaceAll("\\s+", " ");
    }

    private String normalizeUniversity(String name) {
        String result = normalizeName(name).replace(" ", "");
        String[] prefixes = { "国立大学法人", "公立大学法人", "学校法人" };
        for (String prefix : prefixes) {
            if (result.startsWith(prefix)) return result.substring(prefix.length());
        }
        return result;
    }

    // 同じ大学の科目が院試Hubにあるか確認する
    public List<GraduateSchool> findSameUniversity(LabCandidate lab, List<GraduateSchool> schools) {
        List<GraduateSchool> result = new ArrayList<>();
        String university = normalizeUniversity(lab.getUniversity());
        if (university.isEmpty()) return result;
        for (GraduateSchool school : schools) {
            if (university.equals(normalizeUniversity(school.getUniversityName()))) result.add(school);
        }
        return result;
    }

    // 科目名と入力分野に共通する名詞があるか調べる
    public boolean matchesSubject(GraduateSchool school, String field) {
        if (school.getSubjectName() == null) return false;
        Set<String> words = analyzer.extractNouns(field);
        Set<String> subjectWords = analyzer.extractNouns(school.getSubjectName());
        for (String word : words) {
            if (subjectWords.contains(word)) return true;
        }
        return false;
    }

    // 所属が一致しない場合、同じ大学で入力に関連する科目を参考候補にする
    public List<GraduateSchool> findUniversitySubjects(LabCandidate lab,
            List<GraduateSchool> schools, String field) {
        List<GraduateSchool> result = new ArrayList<>();
        for (GraduateSchool school : findSameUniversity(lab, schools)) {
            if (findTheme(school, field) != null || matchesSubject(school, field)) {
                result.add(school);
            }
        }
        return result;
    }

    // 入力に一致する出題テーマのうち、出題件数が多いものを選ぶ
    public GraduateSchool.Theme findTheme(GraduateSchool school, String field) {
        if (school.getThemes() == null) return null;
        Set<String> words = analyzer.extractNouns(field);
        GraduateSchool.Theme best = null;
        for (GraduateSchool.Theme theme : school.getThemes()) {
            if (theme.getLabel() == null) continue;
            Set<String> themeWords = analyzer.extractNouns(theme.getLabel());
            for (String word : words) {
                if (themeWords.contains(word)) {
                    if (best == null || theme.getCount() > best.getCount()) best = theme;
                    break;
                }
            }
        }
        return best;
    }

    public boolean isAiField(String field) {
        if (field == null) return false;
        String lower = field.toLowerCase(java.util.Locale.ROOT);
        return lower.contains("人工知能") || lower.contains("機械学習")
                || lower.contains("深層学習") || lower.matches(".*\\bai\\b.*");
    }


    // 入力と一致する入試の出題テーマを1つ探す
    public String findExamTheme(List<GraduateSchool> schools, String field) {
        Set<String> words = analyzer.extractNouns(field);
        if (words.isEmpty()) return "";
        for (GraduateSchool school : schools) {
            if (school.getThemes() == null) continue;
            for (GraduateSchool.Theme theme : school.getThemes()) {
                if (theme.getLabel() == null) continue;
                Set<String> themeWords = analyzer.extractNouns(theme.getLabel());
                for (String word : words) {
                    if (themeWords.contains(word)) return theme.getLabel();
                }
            }
        }
        return "";
    }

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
