package resource;

import java.util.List;

public class RecommendationDisplay {

	public void showLabInformation(List<LabCandidate> labs) {
		if (labs.isEmpty()) {
			System.out.println("研究室候補が見つかりませんでした。");
			return;
		}
		int rank = 1;
		for (LabCandidate lab : labs) {
			System.out.println("------------------------------");
			System.out.println("大学：" + lab.getUniversity());
			System.out.println("所属（採択時）：" + lab.getDepartment());
			System.out.println("研究代表者：" + lab.getResearcher());
			System.out.println("関連度：" + lab.getScore() + "点");
			showResearchProjects(lab.getProjects());
			rank++;
		}
	}

	public void showSchoolInformation(GraduateSchool school, List<ResearchProject> projects) {
		System.out.println("-------------------------------------------------");
		System.out.println("大学：" + school.getUniversityName());
		System.out.println("研究科：" + school.getDepartmentName());
		System.out.println("科目：" + school.getSubjectName());
		System.out.println("【同じ大学のKAKEN研究課題】");

		if (projects.isEmpty()) {
			System.out.println("一致する研究課題は取得できませんでした。");
		}
		for (ResearchProject project : projects) {
			System.out.println("課題名：" + project.getTitle());
			System.out.println("研究代表者：" + project.getResearcher());
			System.out.println("所属（採択時）：" + project.getDepartment());
			System.out.println("URL：" + project.getUrl());
			System.out.println();
		}
		System.out.println("出典：KAKEN（国立情報学研究所）");
		System.out.println("-------------------------------------------------");
	}

	public void showResearchProjects(List<ResearchProject> projects) {

		System.out.println("【研究内容】");

		for (ResearchProject project : projects) {
			System.out.println("課題名：" + project.getTitle());
			System.out.println("研究代表者：" + project.getResearcher());
			System.out.println("所属：" + project.getInstitution());
			System.out.println("研究科：" + project.getDepartment());
			System.out.println("期間：" + project.getStartDate()
					+ " ～ " + project.getEndDate());
			System.out.println("URL：" + project.getUrl());
			System.out.println();
		}

		System.out.println("出典：KAKEN（国立情報学研究所）");
	}
}
