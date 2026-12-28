
package resource;

public class University {

    private String slug;
    private String name_ja;
    private String graduate_name_ja;
    private String category;
    private String prefecture;
    private int lab_count;
    private int kaken_lab_count;
    private boolean has_past_exam_solutions;
    private String official_url;
    private String inshihub_url;

    // コンストラクタ
    public University() {
    }

    // Getter
    public String getSlug() {
        return slug;
    }

    public String getNameJa() {
        return name_ja;
    }

    public String getGraduateNameJa() {
        return graduate_name_ja;
    }

    public String getCategory() {
        return category;
    }

    public String getPrefecture() {
        return prefecture;
    }

    public int getLabCount() {
        return lab_count;
    }

    public int getKakenLabCount() {
        return kaken_lab_count;
    }

    public boolean isHasPastExamSolutions() {
        return has_past_exam_solutions;
    }

    public String getOfficialUrl() {
        return official_url;
    }

    public String getInshihubUrl() {
        return inshihub_url;
    }

    // Setter
    public void setSlug(String slug) {
        this.slug = slug;
    }

    public void setNameJa(String nameJa) {
        this.name_ja = nameJa;
    }

    public void setGraduateNameJa(String graduateNameJa) {
        this.graduate_name_ja = graduateNameJa;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public void setPrefecture(String prefecture) {
        this.prefecture = prefecture;
    }

    public void setLabCount(int labCount) {
        this.lab_count = labCount;
    }

    public void setKakenLabCount(int kakenLabCount) {
        this.kaken_lab_count = kakenLabCount;
    }

    public void setHasPastExamSolutions(boolean hasPastExamSolutions) {
        this.has_past_exam_solutions = hasPastExamSolutions;
    }

    public void setOfficialUrl(String officialUrl) {
        this.official_url = officialUrl;
    }

    public void setInshihubUrl(String inshihubUrl) {
        this.inshihub_url = inshihubUrl;
    }
}
