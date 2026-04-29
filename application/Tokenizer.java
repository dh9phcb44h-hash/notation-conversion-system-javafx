//Name: Basel Najjar || ID: 1220073
package application;

import java.util.ArrayList;
import java.util.List;

//this class split the string line to understandble tokens
//"5 + 3 * 2" ----> ["5", "+", "3", "*", "2"]
public class Tokenizer {

	// Time: O(n)
	public static List<String> tokenizeBySpace(String line) {
		List<String> tokens = new ArrayList<>();
		if (line == null)
			return tokens;

		line = line.trim();
		if (line.isEmpty())
			return tokens;

		String[] parts = line.split("\\s+"); // split spaces
		for (int i = 0; i < parts.length; i++) {
			tokens.add(parts[i]);
		}

		return tokens;
	}
}
