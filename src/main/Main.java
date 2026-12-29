package main;

import java.util.List;

import resource.CSVLoader;
import resource.InputListener;
import resource.PastExam;
import resource.ResearchField;
import resource.ResearchFieldMatcher;
import resource.University;

public class Main {

    public static void main(String[] args) {

        List<ResearchField> researchFields =
            CSVLoader.loadCSV("data/research-fields.csv", ResearchField.class);
        List<PastExam> pastExams =
                CSVLoader.loadCSV("data/inshihub-official-past-exams.csv", PastExam.class);
        List<University> universities =
                CSVLoader.loadCSV("data/universities.csv", University.class);
        
        //inputから大学院で研究したい分野を入力(曖昧でもいい）
        InputListener input = new InputListener();
        String field = input.getIOStream("興味のある分野を入力すると、それにあった研究室や、"
        		+ "対策すべき過去問が表示され、参考書がおすすめされます。");
        
        System.out.println("入力された分野:" + field);
        List<ResearchField> rfs = new ResearchFieldMatcher().search(researchFields, "AIを使った構文解析");
        for(ResearchField rf:rfs)  {
        	System.out.println(rf.getNameJa());
        }
        
    }
}