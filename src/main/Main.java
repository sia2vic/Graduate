package main;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import resource.CSVLoader;
import resource.GraduateSchool;
import resource.GraduateSchoolLoader;
import resource.InputListener;
import resource.KakenClient;
import resource.LabCandidate;
import resource.PastExam;
import resource.Recommend;
import resource.RecommendationDisplay;
import resource.ResearchField;
import resource.ResearchFieldMatcher;
import resource.ResearchProject;
import resource.University;

public class Main {

	public static void main(String[] args) {

		// CSVデータの読み込み
		List<ResearchField> researchFields = CSVLoader.loadCSV("data/research-fields.csv",
				ResearchField.class);

		List<PastExam> pastExams = CSVLoader.loadCSV("data/inshihub-official-past-exams.csv",
				PastExam.class);

		List<University> universities = CSVLoader.loadCSV("data/universities.csv",
				University.class);

		// 大学院JSONの読み込み
		List<GraduateSchool> graduateSchools;

		try {
			GraduateSchoolLoader loader = new GraduateSchoolLoader();
			graduateSchools = loader.load();

		} catch (Exception e) {
			e.printStackTrace();
			return;
		}

		// ユーザー入力
		InputListener input = new InputListener();

		String field = input.getIOStream(
				"興味のある分野を入力すると、それにあった研究室や、"
						+ "対策すべき過去問が表示され、参考書がおすすめされます。");

		System.out.println("入力された分野: " + field);

		// 研究分野の検索
		List<ResearchField> rfs = new ResearchFieldMatcher().search(researchFields, field);

		System.out.println("一致した研究分野：");

		for (ResearchField rf : rfs) {
			System.out.println(rf.getNameJa());
		}

		// KAKENから研究課題を取得
		List<ResearchProject> projects = new ArrayList<>();
		try {
			KakenClient client = new KakenClient();
			if (!field.isBlank()) {
				projects = client.search(field);
			}

		} catch (IOException e) {
			System.out.println(e.getMessage());

		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
			System.out.println("検索を中断しました。");
		}

		// 研究代表者ごとにまとめて順位付け
		Recommend recommend = new Recommend();
		List<LabCandidate> labs = recommend.rankingLabs(projects, field);
		RecommendationDisplay display = new RecommendationDisplay();
		System.out.println("おすすめの研究室候補：");
        try {
            List<resource.LabRecommendation> recommendations =
                    recommend.recommendBooks(labs, graduateSchools, field);
            display.showRecommendations(recommendations);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("書籍検索を中断しました。");
        }
        System.out.println("終了");
    }
}
