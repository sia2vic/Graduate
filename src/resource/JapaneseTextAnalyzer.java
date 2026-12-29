package resource;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import com.atilika.kuromoji.ipadic.Token;
import com.atilika.kuromoji.ipadic.Tokenizer;

public class JapaneseTextAnalyzer {

    private static final Tokenizer tokenizer = new Tokenizer();

    // 文章から名詞を抽出
    public Set<String> extractNouns(String text) {

        Set<String> nouns = new HashSet<>();

        List<Token> tokens = tokenizer.tokenize(text);

        for (Token token : tokens) {
            if (token.getPartOfSpeechLevel1().equals("名詞")) {
                nouns.add(token.getSurface());
            }
        }

        return nouns;
    }
}