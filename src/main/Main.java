package main;

import java.util.List;

import resource.CSVLoader;
import resource.InputListener;
import resource.PastExam;
import resource.ResearchField;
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
        String input = new InputListener().getIOStream();
        
        System.out.println("入力された分野:"+input);
    }
}