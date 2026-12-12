import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Main {
    static class Issue {
        final String name, detail, suggestion;
        Issue(String name, String detail, String suggestion) {
            this.name = name; this.detail = detail; this.suggestion = suggestion;
        }
        @Override public String toString() {
            return "- " + name + "\n  Details: " + detail + "\n  Suggested fix: " + suggestion;
        }
    }

    public static List<Issue> analyzeCode(String code) {
        List<Issue> issues = new ArrayList<>();
        if (Pattern.compile("(?<![=!])==(?!=)").matcher(code).find()) {
            issues.add(new Issue("Possible string/reference comparison using ==",
                    "Found == operator. If comparing strings in Java, this may compare references.",
                    "For strings, use variable.equals(other) or Objects.equals(a, b)."));
        }
        if (Pattern.compile("catch\\s*\\([^)]*\\)\\s*\\{\\s*}").matcher(code).find()) {
            issues.add(new Issue("Empty catch block", "An exception is caught but ignored.",
                    "Handle the exception, log it, or add a meaningful comment."));
        }
        if (Pattern.compile("//\\s*TODO|/\\*\\s*TODO", Pattern.CASE_INSENSITIVE).matcher(code).find()) {
            issues.add(new Issue("TODO comment", "A TODO marker was found in the source.",
                    "Complete the task or create a tracked issue."));
        }
        Matcher div = Pattern.compile("/\\s*0(?![\\w.])").matcher(code);
        if (div.find()) {
            issues.add(new Issue("Possible division by zero", "Division by literal zero detected.",
                    "Check that the denominator is non-zero before dividing."));
        }
        return issues;
    }

    public static void main(String[] args) {
        String code;
        if (args.length > 0) {
            try { code = Files.readString(Path.of(args[0])); }
            catch (IOException e) {
                System.err.println("Could not read file: " + e.getMessage());
                return;
            }
        } else {
            code = "class Sample {\n" +
                   "  void test(String a, String b) {\n" +
                   "    if (a == b) {} // TODO compare correctly\n" +
                   "    try {} catch (Exception e) {}\n" +
                   "    int x = 10 / 0;\n" +
                   "  }\n}";
            System.out.println("No file path provided. Running built-in sample.\n");
        }
        List<Issue> issues = analyzeCode(code);
        System.out.println("=== AI-Based Code Bug Detector ===");
        System.out.println("Issues Found: " + issues.size());
        if (issues.isEmpty()) System.out.println("No issues detected by the current rules.");
        else for (Issue issue : issues) System.out.println(issue + "\n");
        System.out.println("Note: This is a rule-based demo/static checker, not a trained AI model.");
    }
}
