package resource;


public class ResearchField {

    private String slug;
    private String nameJa;
    private String nameEn;
    private int universityCount;
    private int labCount;
    private long totalWorks5y;
    private long totalKakenGrants5y;
    private String url;

    // コンストラクタ
    public ResearchField(
            String slug,
            String nameJa,
            String nameEn,
            int universityCount,
            int labCount,
            long totalWorks5y,
            long totalKakenGrants5y,
            String url) {

        this.slug = slug;
        this.nameJa = nameJa;
        this.nameEn = nameEn;
        this.universityCount = universityCount;
        this.labCount = labCount;
        this.totalWorks5y = totalWorks5y;
        this.totalKakenGrants5y = totalKakenGrants5y;
        this.url = url;
    }

    // Getter
    public String getSlug() {
        return slug;
    }

    public String getNameJa() {
        return nameJa;
    }

    public String getNameEn() {
        return nameEn;
    }

    public int getUniversityCount() {
        return universityCount;
    }

    public int getLabCount() {
        return labCount;
    }

    public long getTotalWorks5y() {
        return totalWorks5y;
    }

    public long getTotalKakenGrants5y() {
        return totalKakenGrants5y;
    }

    public String getUrl() {
        return url;
    }

    // Setter
    public void setSlug(String slug) {
        this.slug = slug;
    }

    public void setNameJa(String nameJa) {
        this.nameJa = nameJa;
    }

    public void setNameEn(String nameEn) {
        this.nameEn = nameEn;
    }

    public void setUniversityCount(int universityCount) {
        this.universityCount = universityCount;
    }

    public void setLabCount(int labCount) {
        this.labCount = labCount;
    }

    public void setTotalWorks5y(long totalWorks5y) {
        this.totalWorks5y = totalWorks5y;
    }

    public void setTotalKakenGrants5y(long totalKakenGrants5y) {
        this.totalKakenGrants5y = totalKakenGrants5y;
    }

    public void setUrl(String url) {
        this.url = url;
    }
}
