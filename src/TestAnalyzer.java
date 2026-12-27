package test_summary;

public class TestAnalyzer {
    public static TestResultSummary summarize(String[] results) {
        // 1. 配列そのもののチェック（null または 0件）
        if (results == null || results.length == 0) {
            throw new IllegalArgumentException("テスト結果の配列が空、またはnullです。");
        }

        int okCount = 0;
        int ngCount = 0;

        for (String result : results) {
            // 2. 要素ごとのチェック（"OK" でも "NG" でもない場合はエラー）
            if ("OK".equals(result)) {
                okCount++;
            } else if ("NG".equals(result)) {
                ngCount++;
            } else {
                throw new IllegalArgumentException("不正なテスト結果が含まれています: " + result);
            }
        }

        double passRate = ((double) okCount / results.length) * 100;
        return new TestResultSummary(okCount, ngCount, passRate);
    }
}