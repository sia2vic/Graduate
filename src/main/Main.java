package main;

import java.util.List;

import resource.CSVLoader;
import resource.GraduateSchool;
import resource.GraduateSchoolLoader;
import resource.InputListener;
import resource.LabMatcher;
import resource.PastExam;
import resource.Recommend;
import resource.ResearchField;
import resource.ResearchFieldMatcher;
import resource.University;

public class Main {

    public static void main(String[] args) {

        // CSVデータの読み込み
        List<ResearchField> researchFields =
                CSVLoader.loadCSV("data/research-fields.csv",
                        ResearchField.class);

        List<PastExam> pastExams =
                CSVLoader.loadCSV("data/inshihub-official-past-exams.csv",
                        PastExam.class);

        List<University> universities =
                CSVLoader.loadCSV("data/universities.csv",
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
                + "対策すべき過去問が表示され、参考書がおすすめされます。"
        );

        System.out.println("入力された分野: " + field);

        // 研究分野の検索
        List<ResearchField> rfs =
                new ResearchFieldMatcher().search(researchFields, field);

        System.out.println("一致した研究分野：");

        for (ResearchField rf : rfs) {
            System.out.println(rf.getNameJa());
        }

        // 大学院の検索
        List<GraduateSchool> recommended =
                new Recommend().ranking(new LabMatcher(graduateSchools).search(rfs), rfs);
        
        
        
        System.out.println("おすすめの大学院：");

        int rank = 1;

        for (GraduateSchool g : recommended) {
            System.out.println(
                    rank + "位：" +
                    g.getUniversityName() + " " +
                    g.getDepartmentName() + " " +
                    g.getSubjectName()
            );
            rank++;
        }
        System.out.println("終了");
    }
}