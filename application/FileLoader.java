//Name: Basel Najjar || ID: 1220073

package application;

import java.util.ArrayList;

import java.io.File;
import java.util.Scanner;

public class FileLoader {

	public interface LineHandler {
		void handle(String line);
	}

	public static void readFileLineByLine(File file, LineHandler handler) {

		// check file
		if (file == null) {
			System.out.println("File is null.");
			return;
		}
		if (!file.exists() || !file.canRead()) {
			System.out.println("Cannot read file: " + file.getAbsolutePath());
			return;
		}

		try (Scanner sc = new Scanner(file)) {
			while (sc.hasNextLine()) {
				String line = sc.nextLine().trim();
				if (!line.isEmpty()) {
					handler.handle(line);
				}
			}
		} catch (Exception e) {
			System.out.println("Error reading file: " + e.getMessage());
		}
	}

	public static ArrayList<String> readLines(File file) {
		ArrayList<String> lines = new ArrayList<>();

		readFileLineByLine(file, line -> lines.add(line));

		return lines;

	}

	// load language domain tokens (A B C ...)
	public static void loadLanguageDomain(File file, LanguageDomain domain) {

		if (domain == null) {
			System.out.println("LanguageDomain is null.");
			return;
		}

		domain.clear();

		if (file == null || !file.exists() || !file.canRead()) {
			System.out.println("Cannot read language domain file.");
			return;
		}

		try (Scanner sc = new Scanner(file)) {
			while (sc.hasNext()) {
				String t = sc.next().trim();
				domain.addOperand(t);
			}
		} catch (Exception e) {
			System.out.println("Error loading language domain: " + e.getMessage());
		}
	}

	// ------------> load precedence rules for Custom Mode <-----------------

	// file format example (each line):
	// + - 1
	// * / % 2
	// ^ && || 4
	// @ 5
	// all operators in the line share the same precedence number
	// Time: O(n)
	public static void loadPrecedenceRules(File file, PrecedenceRules rules) {

		// check rules object
		if (rules == null) {
			System.out.println("PrecedenceRules object is null.");
			return;
		}

		// check file
		if (file == null) {
			System.out.println("Precedence rules file is null.");
			return;
		}
		if (!file.exists() || !file.canRead()) {
			System.out.println("Cannot read precedence rules file: " + file.getAbsolutePath());
			return;
		}

		// clear old rules first
		rules.clear();

		try (Scanner sc = new Scanner(file)) {

			// read file line by line because precedence is at end of each line
			while (sc.hasNextLine()) {
				String line = sc.nextLine().trim();

				// skip empty lines
				if (line.isEmpty())
					continue;

				// split line by spaces
				// "+ - 1" --> ["+","-","1"]
				// "^ && || 4" --> ["^","&&","||","4"]
				String[] parts = line.split("\\s+");

				// must have at least: op prec
				// so minimum length = 2
				if (parts.length < 2) {
					System.out.println("Invalid rule line (too short): " + line);
					continue;
				}

				// last token is the precedence number
				String precToken = parts[parts.length - 1];

				// validate precedence is a number
				int prec;
				try {
					prec = Integer.parseInt(precToken);
				} catch (Exception e) {
					System.out.println("Invalid precedence number in line: " + line);
					continue;
				}

				// choose associativity for custom operators:
				boolean leftAssoc = true;

				// add rule for every operator before the last token
				for (int i = 0; i < parts.length - 1; i++) {
					String op = parts[i].trim();
					if (op.isEmpty())
						continue;

					// add to rules list (and avoid duplicates inside addRule)
					rules.addRule(op, prec, leftAssoc);
				}
			}

			System.out.println("Finished loading precedence rules: " + file.getName());

		} catch (Exception e) {
			System.out.println("Error loading precedence rules " + file.getAbsolutePath() + ": " + e.getMessage());
		}
	}
}
