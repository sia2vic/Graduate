package resource;

public class ResearchField {

	//private String slug;
	private String name_ja;
	private String name_en;
	private int university_count;
	private int lab_count;
	private long total_works_5y;
	private long total_kaken_grants_5y;
	private String inshihub_url;

	// コンストラクタ
	public ResearchField() {
	};

	// Getter
	public String getNameJa() {
	    return name_ja;
	}

	public String getNameEn() {
	    return name_en;
	}

	public int getUniversityCount() {
	    return university_count;
	}

	public int getLabCount() {
	    return lab_count;
	}

	public long getTotalWorks5y() {
	    return total_works_5y;
	}

	public long getTotalKakenGrants5y() {
	    return total_kaken_grants_5y;
	}

	public String getUrl() {
	    return inshihub_url;
	}

	// Setter
	public void setNameJa(String nameJa) {
	    this.name_ja = nameJa;
	}
}
