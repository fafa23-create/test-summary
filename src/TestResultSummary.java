package test_summary;

public record TestResultSummary(int okCount, int ngCount, double passRate) {
    // 表示用のメソッドをレコード内に持たせることもできます
    public void print() {
        System.out.println("OK件数: " + okCount);
        System.out.println("NG件数: " + ngCount);
        System.out.printf("合格率: %.1f%%\n", passRate);
    }
}