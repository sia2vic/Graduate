package resource;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import javax.xml.XMLConstants;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;
import org.xml.sax.SAXException;

public class NdlBooksClient {

	public List<NdlBook> search(String keyword) throws IOException, InterruptedException {
		List<NdlBook> books = new ArrayList<>();
		if (keyword == null || keyword.isBlank())
			return books;

		String word = URLEncoder.encode(keyword, StandardCharsets.UTF_8);
        String url = "https://ndlsearch.ndl.go.jp/api/opensearch?title=" + word
                + "&mediatype=books&cnt=5";
		HttpClient client = HttpClient.newHttpClient();
		HttpRequest request = HttpRequest.newBuilder()
				.uri(URI.create(url))
				.timeout(Duration.ofSeconds(30))
				.GET().build();
		HttpResponse<byte[]> response = client.send(request, HttpResponse.BodyHandlers.ofByteArray());
		if (response.statusCode() != 200) {
			throw new IOException("国立国会図書館サーチ API エラー HTTP " + response.statusCode());
		}

		// APIのRSSから書籍情報を取り出す
		try {
			DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
			factory.setNamespaceAware(true);
			factory.setFeature("http://apache.org/xml/features/disallow-doctype-decl", true);
			factory.setAttribute(XMLConstants.ACCESS_EXTERNAL_DTD, "");
			factory.setAttribute(XMLConstants.ACCESS_EXTERNAL_SCHEMA, "");
			Document document = factory.newDocumentBuilder().parse(new ByteArrayInputStream(response.body()));
			NodeList items = document.getElementsByTagName("item");
			for (int i = 0; i < items.getLength(); i++) {
				Element item = (Element) items.item(i);
				NdlBook book = new NdlBook();
				book.setTitle(getText(item, "title"));
				book.setUrl(getText(item, "link"));
				book.setAuthor(getDcText(item, "creator"));
				book.setPublisher(getDcText(item, "publisher"));
				NodeList ids = item.getElementsByTagNameNS("http://purl.org/dc/elements/1.1/", "identifier");
				for (int j = 0; j < ids.getLength(); j++) {
					String id = ids.item(j).getTextContent().replace("-", "").trim();
					if (id.matches("97[89][0-9]{10}"))
						book.setIsbn(id);
				}
				books.add(book);
			}
		} catch (ParserConfigurationException | SAXException e) {
			throw new IOException("国立国会図書館サーチのRSSを読み取れませんでした。", e);
		}
		return books;
	}

	private String getText(Element item, String name) {
		NodeList elements = item.getElementsByTagName(name);
		if (elements.getLength() == 0)
			return "";
		return elements.item(0).getTextContent().trim();
	}

	private String getDcText(Element item, String name) {
		NodeList elements = item.getElementsByTagNameNS("http://purl.org/dc/elements/1.1/", name);
		if (elements.getLength() == 0)
			return "";
		return elements.item(0).getTextContent().trim();
	}
}
