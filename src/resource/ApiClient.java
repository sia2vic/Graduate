
package resource;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class ApiClient {

	private final HttpClient client = HttpClient.newHttpClient();

	public String getJson(String url) throws Exception {

		// APIへのリクエストを作成
		HttpRequest request = HttpRequest.newBuilder()
				.uri(URI.create(url))
				.GET()
				.build();

		// APIにリクエストを送信
		HttpResponse<String> response = client.send(
				request,
				HttpResponse.BodyHandlers.ofString());

		// HTTPステータスを確認
		if (response.statusCode() != 200) {
			throw new RuntimeException(
					"APIエラー：" + response.statusCode());
		}

		// JSON文字列を返す
		return response.body();
	}
}
