package resource;

import java.util.List;

public class GraduateSchool {

    private String key;
    private String universityName;
    private String universitySlug;
    private String departmentName;
    private String subjectName;

    private List<Integer> years;
    private int taggedProblemCount;
    private List<Theme> themes;

    private String hubUrl;
    private String productUrl;
    private int priceJpy;
    private String officialPastExamUrl;

    private Admission admission;

    public String getUniversityName() {
        return universityName;
    }

    public String getDepartmentName() {
        return departmentName;
    }

    public String getSubjectName() {
        return subjectName;
    }

    public List<Integer> getYears() {
        return years;
    }

    public List<Theme> getThemes() {
        return themes;
    }

    public String getOfficialPastExamUrl() {
        return officialPastExamUrl;
    }

    public Admission getAdmission() {
        return admission;
    }

    public static class Theme {
        private String slug;
        private String label;
        private int count;

        public String getLabel() {
            return label;
        }

        public int getCount() {
            return count;
        }
        @Override
        public String toString() {
            return "Theme{" +
                    "slug='" + slug + '\'' +
                    ", label='" + label + '\'' +
                    ", count=" + count +
                    '}';
        }
    }

    public static class Admission {
        private String url;
        private List<String> schedule;
        private String englishHeading;
        private String updatedAt;

        public List<String> getSchedule() {
            return schedule;
        }

        public String getEnglishHeading() {
            return englishHeading;
        }
        @Override
        public String toString() {
            return "Admission{" +
                    "url='" + url + '\'' +
                    ", schedule=" + schedule +
                    ", englishHeading='" + englishHeading + '\'' +
                    ", updatedAt='" + updatedAt + '\'' +
                    '}';
        }
    }
    @Override
    public String toString() {
        return "GraduateSchool{" +
                "key='" + key + '\'' +
                ", universityName='" + universityName + '\'' +
                ", universitySlug='" + universitySlug + '\'' +
                ", departmentName='" + departmentName + '\'' +
                ", subjectName='" + subjectName + '\'' +
                ", years=" + years +
                ", taggedProblemCount=" + taggedProblemCount +
                ", themes=" + themes +
                ", hubUrl='" + hubUrl + '\'' +
                ", productUrl='" + productUrl + '\'' +
                ", priceJpy=" + priceJpy +
                ", officialPastExamUrl='" + officialPastExamUrl + '\'' +
                ", admission=" + admission +
                '}';
    }
}