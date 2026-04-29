//Name: Basel Najjar || ID: 1220073
package application;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class Main extends Application {
	private final LanguageDomain domain = new LanguageDomain();
	private final PrecedenceRules rules = new PrecedenceRules();

	private RadioButton rbConventional;
	private RadioButton rbCustom;
	private ComboBox<String> cbInputNotation;
	private TextArea taInput, taInfix, taPostfix, taPrefix;
	private Label lblStatus, lblEval, lblCustomState;
	private TextArea taDomainEditor, taRulesEditor;
	private final ArrayList<String> expressionsLog = new ArrayList<>();

	@Override
	public void start(Stage stage) {
		rbConventional = new RadioButton("Conventional");
		rbCustom = new RadioButton("Custom");
		ToggleGroup tg = new ToggleGroup();
		rbConventional.setToggleGroup(tg);
		rbCustom.setToggleGroup(tg);
		rbConventional.setSelected(true);

		cbInputNotation = new ComboBox<>();
		cbInputNotation.getItems().addAll("Infix", "Postfix", "Prefix");
		cbInputNotation.setValue("Infix");

		taInput = new TextArea();
		taInput.setPromptText("Enter expression");
		taInput.setPrefRowCount(2);

		taInfix = new TextArea();
		taPostfix = new TextArea();
		taPrefix = new TextArea();
		for (TextArea ta : List.of(taInfix, taPostfix, taPrefix)) {
			ta.setEditable(false);
			ta.setPrefRowCount(2);
		}

		lblStatus = new Label("Status: Ready");
		lblEval = new Label("Value: -");
		lblCustomState = new Label("Custom: Domain true | Rules false");

		Button btnConvert = new Button("Convert");
		Button btnEvaluate = new Button("Evaluate");
		Button btnReport = new Button("Generate Report");
		Button btnClear = new Button("Clear");

		// Custom inputs
		taDomainEditor = new TextArea();
		taRulesEditor = new TextArea();
		taDomainEditor.setPromptText("Operands e.g., A B C D");
		taRulesEditor.setPromptText("Operators with precedence e.g., + - 1\n* / 2");

		Button btnApplyDomain = new Button("Apply Domain");
		Button btnApplyRules = new Button("Apply Rules");

		Button btnLoadDomainFile = new Button("Load Domain File");
		Button btnLoadRulesFile = new Button("Load Rules File");

		VBox customBox = new VBox(5, new Label("Custom Mode"),
				new HBox(10, new VBox(new Label("Domain:"), taDomainEditor),
						new VBox(new Label("Rules:"), taRulesEditor)),
				new HBox(10, btnApplyDomain, btnApplyRules, btnLoadDomainFile, btnLoadRulesFile), lblCustomState);
		customBox.setPadding(new Insets(10));
		customBox.setStyle("-fx-border-color: gray");

		VBox root = new VBox(10, new HBox(10, rbConventional, rbCustom),
				new HBox(10, new Label("Input Type:"), cbInputNotation), taInput,
				new HBox(10, btnConvert, btnEvaluate, btnReport, btnClear), new VBox(5, new Label("Infix:"), taInfix),
				new VBox(5, new Label("Postfix:"), taPostfix), new VBox(5, new Label("Prefix:"), taPrefix), lblEval,
				lblStatus, customBox);

		root.setPadding(new Insets(12));

		// Events
		btnConvert.setOnAction(e -> convert());
		btnEvaluate.setOnAction(e -> evaluate());
		btnReport.setOnAction(e -> generateReport(stage));
		btnClear.setOnAction(e -> {
			taInput.clear();
			taInfix.clear();
			taPostfix.clear();
			taPrefix.clear();
			lblEval.setText("Value: -");
			setStatus("Cleared");
		});
		btnLoadDomainFile.setOnAction(e -> {
			FileChooser fc = new FileChooser();
			fc.setTitle("Choose Domain File");
			File file = fc.showOpenDialog(null);
			if (file == null)
				return;

			ArrayList<String> lines = FileLoader.readLines(file);
			taDomainEditor.setText(String.join(" ", lines));
			applyDomain();
		});

		btnLoadRulesFile.setOnAction(e -> {
			FileChooser fc = new FileChooser();
			fc.setTitle("Choose Rules File");
			File file = fc.showOpenDialog(null);
			if (file == null)
				return;

			ArrayList<String> lines = FileLoader.readLines(file);
			taRulesEditor.setText(String.join("\n", lines));
			applyRules();
		});
		btnApplyDomain.setOnAction(e -> applyDomain());
		btnApplyRules.setOnAction(e -> applyRules());

		rbConventional.setOnAction(e -> updateMode());
		rbCustom.setOnAction(e -> updateMode());
		updateMode();

		stage.setScene(new Scene(root, 850, 600));
		stage.setTitle("Converter - Basel Najjar");
		stage.show();
	}

	private void convert() {
		String expr = taInput.getText().trim();
		if (expr.isEmpty()) {
			setStatus("No input");
			return;
		}
		expressionsLog.add(expr);
		boolean isCustom = rbCustom.isSelected();
		String inputType = cbInputNotation.getValue();

		try {
			String in = "", post = "", pre = "";
			if (isCustom) {
				if (!isCustomReady()) {
					setStatus("Custom needs Domain + Rules");
					return;
				}
				if (inputType.equals("Infix")) {
					in = expr;
					post = NotationEngine.infixToPostfixCustom(expr, domain, rules);
					pre = NotationEngine.infixToPrefixCustom(expr, domain, rules);
				} else if (inputType.equals("Postfix")) {
					post = expr;
					pre = NotationEngine.postfixToPrefixCustom(expr, domain, rules);
					in = NotationEngine.postfixToInfixCustom(expr, domain, rules);
				} else {
					pre = expr;
					post = NotationEngine.prefixToPostfixCustom(expr, domain, rules);
					in = NotationEngine.prefixToInfixCustom(expr, domain, rules);
				}
			} else {
				if (inputType.equals("Infix")) {
					in = expr;
					post = NotationEngine.infixToPostfixConventional(expr);
					pre = NotationEngine.infixToPrefixConventional(expr);
				} else if (inputType.equals("Postfix")) {
					post = expr;
					pre = NotationEngine.postfixToPrefixConventional(expr);
					in = NotationEngine.postfixToInfixConventional(expr);
				} else {
					pre = expr;
					post = NotationEngine.prefixToPostfixConventional(expr);
					in = NotationEngine.prefixToInfixConventional(expr);
				}
			}
			taInfix.setText(in);
			taPostfix.setText(post);
			taPrefix.setText(pre);
			setStatus("Converted successfully");
		} catch (Exception ex) {
			setStatus("Error: " + ex.getMessage());
		}
	}

	private void evaluate() {
		if (rbCustom.isSelected()) {
			setStatus("Evaluation only for Conventional");
			return;
		}
		String expr = taInput.getText().trim();
		if (expr.isEmpty()) {
			setStatus("No expression");
			return;
		}
		try {
			String post = NotationEngine.infixToPostfixConventional(expr);
			int val = NotationEngine.evaluatePostfixConventional(post);
			lblEval.setText("Value: " + val);
			setStatus("Evaluated true");
		} catch (Exception e) {
			setStatus("Eval error: " + e.getMessage());
			lblEval.setText("Value: -");
		}
	}

	private void generateReport(Stage stage) {
		FileChooser fc = new FileChooser();
		fc.setTitle("Save Report File");
		File file = fc.showSaveDialog(stage);
		if (file == null)
			return;

		ArrayList<String> exprs = new ArrayList<>(expressionsLog);
		try {
			if (rbCustom.isSelected()) {
				ReportGenerator.generateCustomReport(file, exprs, domain, rules);
			} else {
				ReportGenerator.generateConventionalReport(file, exprs);
			}
			setStatus("Report saved: " + file.getName());
		} catch (Exception e) {
			setStatus("Report error: " + e.getMessage());
		}
	}

	private void applyDomain() {
		domain.clear();
		for (String part : taDomainEditor.getText().trim().split("\\s+")) {
			domain.addOperand(part);
		}
		updateCustomState();
		setStatus("Domain applied true");
	}

	private void applyRules() {
		rules.clear();
		for (String line : taRulesEditor.getText().trim().split("\\R")) {
			String[] parts = line.trim().split("\\s+");
			if (parts.length < 2)
				continue;
			int prec = Integer.parseInt(parts[parts.length - 1]);
			for (int i = 0; i < parts.length - 1; i++) {
				rules.addRule(parts[i], prec, true);
			}
		}
		updateCustomState();
		setStatus("Rules applied true");
	}

	private boolean isCustomReady() {
		return !domain.getOperandsList().isEmpty() && taRulesEditor.getText().trim().length() > 0;
	}

	private void updateCustomState() {
		boolean hasDomain = !domain.getOperandsList().isEmpty();
		boolean hasRules = taRulesEditor.getText().trim().length() > 0;
		lblCustomState.setText(
				"Custom: Domain " + (hasDomain ? "true" : "false") + " | Rules " + (hasRules ? "true" : "false"));
	}

	private void updateMode() {
		boolean isCustom = rbCustom.isSelected();
		taDomainEditor.setDisable(!isCustom);
		taRulesEditor.setDisable(!isCustom);
		lblEval.setText(isCustom ? "Value: (Custom)" : "Value: -");
		updateCustomState();
	}

	private void setStatus(String msg) {
		lblStatus.setText("Status: " + msg);
	}

	public static void main(String[] args) {
		launch(args);
	}
}