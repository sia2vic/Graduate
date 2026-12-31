package resource;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javax.xml.XMLConstants;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;
import org.xml.sax.SAXException;

public class KakenParser {

	public List<ResearchProject> parse(byte[] xml) throws IOException {
		List<ResearchProject> projects = new ArrayList<>();

		try {
			DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
			// 外部のXMLファイルを読み込まない設定
			factory.setFeature("http://apache.org/xml/features/disallow-doctype-decl", true);
			factory.setAttribute(XMLConstants.ACCESS_EXTERNAL_DTD, "");
			factory.setAttribute(XMLConstants.ACCESS_EXTERNAL_SCHEMA, "");
			Document document = factory.newDocumentBuilder().parse(new ByteArrayInputStream(xml));
			NodeList awards = document.getElementsByTagName("grantAward");

			for (int i = 0; i < awards.getLength(); i++) {
				Element award = (Element) awards.item(i);
				Element summary = getElement(award, "summary");
				if (summary == null)
					continue;

				ResearchProject project = new ResearchProject();
				project.setNumber(award.getAttribute("awardNumber"));
				project.setTitle(getText(summary, "title"));
				project.setUrl(getText(award, "url"));
				project.setStartDate(getText(summary, "startDate"));
				project.setEndDate(getText(summary, "endDate"));

				NodeList members = summary.getElementsByTagName("member");
				for (int j = 0; j < members.getLength(); j++) {
					Element member = (Element) members.item(j);
					if (member.getAttribute("role").equals("principal_investigator")) {
						project.setResearcher(getText(member, "fullName"));
						project.setInstitution(getText(member, "institution"));
						project.setDepartment(getText(member, "department"));
						break;
					}
				}

				List<String> keywords = new ArrayList<>();
				NodeList words = summary.getElementsByTagName("keyword");
				for (int j = 0; j < words.getLength(); j++) {
					keywords.add(words.item(j).getTextContent().trim());
				}
				project.setKeywords(keywords);
				projects.add(project);
			}
		} catch (ParserConfigurationException | SAXException e) {
			throw new IOException("KAKENのXMLを読み取れませんでした。", e);
		}
		return projects;
	}

	private Element getElement(Element parent, String name) {
		NodeList elements = parent.getElementsByTagName(name);
		if (elements.getLength() == 0)
			return null;
		return (Element) elements.item(0);
	}

	private String getText(Element parent, String name) {
		Element element = getElement(parent, name);
		if (element == null)
			return "";
		return element.getTextContent().trim();
	}
}
