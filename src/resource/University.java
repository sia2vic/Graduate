package resource;


public class University {

    private String slug;
    private String nameJa;
    private String graduateNameJa;
    private String category;
    private String prefecture;

    private int labCount;
    private int kakenLabCount;

    private boolean hasPastExamSolutions;

    private String officialUrl;
    private String inshihubUrl;

    // コンストラクタ
    public University(
            String slug,
            String nameJa,
            String graduateNameJa,
            String category,
            String prefecture,
            int labCount,
            int kakenLabCount,
            boolean hasPastExamSolutions,
            String officialUrl,
            String inshihubUrl) {

        this.slug = slug;
        this.nameJa = nameJa;
        this.graduateNameJa = graduateNameJa;
        this.category = category;
        this.prefecture = prefecture;
        this.labCount = labCount;
        this.kakenLabCount = kakenLabCount;
        this.hasPastExamSolutions = hasPastExamSolutions;
        this.officialUrl = officialUrl;
        this.inshihubUrl = inshihubUrl;
    }

    // Getter
    public String getSlug() {
        return slug;
    }

    public String getNameJa() {
        return nameJa;
    }

    public String getGraduateNameJa() {
        return graduateNameJa;
    }

    public String getCategory() {
        return category;
    }

    public String getPrefecture() {
        return prefecture;
    }

    public int getLabCount() {
        return labCount;
    }

    public int getKakenLabCount() {
        return kakenLabCount;
    }

    public boolean isHasPastExamSolutions() {
        return hasPastExamSolutions;
    }

    public String getOfficialUrl() {
        return officialUrl;
    }

    public String getInshihubUrl() {
        return inshihubUrl;
    }
}