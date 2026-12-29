package resource;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import com.atilika.kuromoji.ipadic.Token;
import com.atilika.kuromoji.ipadic.Tokenizer;

public class ResearchFieldMatcher {
	private static final Tokenizer tokenizer = new Tokenizer();
	
	public static Set<String> extractNouns(String text){
		
		Set<String> nouns = new HashSet<>();
		List<Token> tokens = tokenizer.tokenize(text);
		
		for(Token token:tokens) {
			if(token.getPartOfSpeechLevel1().equals("名詞")) {
				nouns.add(token.getSurface());
				//System.out.println(token.getSurface());
			}
		}
		
		return nouns;
	}

	public List<ResearchField> search(List<ResearchField> f, String i){
		List<ResearchField>  fields = f;
		List<ResearchField>  result = new ArrayList<>();
		String input = i;
		Set<String> nouns = extractNouns(input);
		
		for(ResearchField field:fields) {
			Set<String> fieldNouns = extractNouns(field.getNameJa());
			if(fieldNouns.containsAll(nouns)) {
			    result.add(field);
			}
		}
		return result;
	}
	public static void main(String[] args) {
		
	}
}
