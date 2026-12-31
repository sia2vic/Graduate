package resource;

import java.util.List;

// 研究室候補と、その候補に表示する参考書をまとめる
public class LabRecommendation {
    private LabCandidate lab;
    private String searchWord;
    private GraduateSchool examSubject;
    private List<NdlBook> books;

    public LabRecommendation(LabCandidate lab, String searchWord,
            GraduateSchool examSubject, List<NdlBook> books) {
        this.lab = lab;
        this.searchWord = searchWord;
        this.examSubject = examSubject;
        this.books = books;
    }

    public LabCandidate getLab() { return lab; }
    public String getSearchWord() { return searchWord; }
    public GraduateSchool getExamSubject() { return examSubject; }
    public List<NdlBook> getBooks() { return books; }
}
