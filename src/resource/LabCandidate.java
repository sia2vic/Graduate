package resource;

import java.util.ArrayList;
import java.util.List;

// KAKENの研究代表者をもとにした研究室候補
public class LabCandidate {
	private String researcher;
	private String university;
	private String department;
	private List<ResearchProject> projects = new ArrayList<>();
	private int score;

	public LabCandidate(ResearchProject project) {
		researcher = project.getResearcher();
		university = project.getInstitution();
		department = project.getDepartment();
		projects.add(project);
	}

	public String getResearcher() {
		return researcher;
	}

	public String getUniversity() {
		return university;
	}

	public String getDepartment() {
		return department;
	}

	public List<ResearchProject> getProjects() {
		return projects;
	}

	public int getScore() {
		return score;
	}

	public void setScore(int score) {
		this.score = score;
	}

	public void addProject(ResearchProject project) {
		projects.add(project);
	}

	public boolean isSameResearcher(ResearchProject project) {
		return researcher.equals(project.getResearcher())
				&& university.equals(project.getInstitution())
				&& department.equals(project.getDepartment());
	}
}
