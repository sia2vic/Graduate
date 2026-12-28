package resource;

public class PastExam {

    // 大学情報
    private String university_slug;
    private String university_full_name;
    private String university_short_name;

    // 試験情報
    private String department_name;
    private String official_url;
    private String year_range;

    // 解答・英語情報
    private String official_answer_availability;
    private String english_handling;

    // その他の情報
    private String last_confirmed_at;
    private String note;
    private String related_product_path;
    private String related_product_paths;
    private String request_url;

    // 引数なしコンストラクタ
    public PastExam() {
    }

    // Getter・Setter：大学情報

    public String getUniversity_slug() {
        return university_slug;
    }

    public void setUniversity_slug(String university_slug) {
        this.university_slug = university_slug;
    }

    public String getUniversity_full_name() {
        return university_full_name;
    }

    public void setUniversity_full_name(String university_full_name) {
        this.university_full_name = university_full_name;
    }

    public String getUniversity_short_name() {
        return university_short_name;
    }

    public void setUniversity_short_name(String university_short_name) {
        this.university_short_name = university_short_name;
    }

    // Getter・Setter：試験情報

    public String getDepartment_name() {
        return department_name;
    }

    public void setDepartment_name(String department_name) {
        this.department_name = department_name;
    }

    public String getOfficial_url() {
        return official_url;
    }

    public void setOfficial_url(String official_url) {
        this.official_url = official_url;
    }

    public String getYear_range() {
        return year_range;
    }

    public void setYear_range(String year_range) {
        this.year_range = year_range;
    }

    // Getter・Setter：解答・英語情報

    public String getOfficial_answer_availability() {
        return official_answer_availability;
    }

    public void setOfficial_answer_availability(String official_answer_availability) {
        this.official_answer_availability = official_answer_availability;
    }

    public String getEnglish_handling() {
        return english_handling;
    }

    public void setEnglish_handling(String english_handling) {
        this.english_handling = english_handling;
    }

    // Getter・Setter：その他の情報

    public String getLast_confirmed_at() {
        return last_confirmed_at;
    }

    public void setLast_confirmed_at(String last_confirmed_at) {
        this.last_confirmed_at = last_confirmed_at;
    }

    public String getNote() {
        return note;
    }

    public void setNote(String note) {
        this.note = note;
    }

    public String getRelated_product_path() {
        return related_product_path;
    }

    public void setRelated_product_path(String related_product_path) {
        this.related_product_path = related_product_path;
    }

    public String getRelated_product_paths() {
        return related_product_paths;
    }

    public void setRelated_product_paths(String related_product_paths) {
        this.related_product_paths = related_product_paths;
    }

    public String getRequest_url() {
        return request_url;
    }

    public void setRequest_url(String request_url) {
        this.request_url = request_url;
    }
}
