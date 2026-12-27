package test_summary;

public class Main {
    public static void main(String[] args) {
        String[] results = {"OK", "NG", "SKIP", "OK"}; // 不正な値("SKIP")を含む例

        try {
            TestResultSummary summary = TestAnalyzer.summarize(results);
            summary.print();
        } catch (IllegalArgumentException e) {
            // エラーが起きた場合の処理
            System.err.println("エラー: " + e.getMessage());
        }
    }
}