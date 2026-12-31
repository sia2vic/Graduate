package resource;

import java.io.IOException;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.List;

public class KakenClient {

	public List<ResearchProject> search(String keyword) throws IOException, InterruptedException {
		String appId = System.getenv("KAKEN_APPID");
		if (appId == null || appId.isBlank()) {
			throw new IOException("環境変数 KAKEN_APPID を設定してください。");
		}

		String word = URLEncoder.encode(keyword, StandardCharsets.UTF_8);
		String url = "https://kaken.nii.ac.jp/opensearch/?appid=" + appId
				+ "&kw=" + word + "&format=xml&lang=ja&rw=20";

		HttpClient client = HttpClient.newHttpClient();
		HttpRequest request = HttpRequest.newBuilder()
				.uri(URI.create(url))
				.timeout(Duration.ofSeconds(30))
				.GET()
				.build();

		HttpResponse<byte[]> response;
		try {
			response = client.send(request, HttpResponse.BodyHandlers.ofByteArray());
		} catch (IOException e) {
			// URLにIDが含まれるため、例外のURLは表示しません。
			throw new IOException("KAKENに接続できませんでした。");
		}

		if (response.statusCode() != 200) {
			throw new IOException("KAKEN API エラー HTTP " + response.statusCode());
		}

		return new KakenParser().parse(response.body());
	}
}
