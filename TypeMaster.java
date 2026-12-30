String target = originalPassage == null ? "" : originalPassage;
String input = typedText == null ? "" : typedText;
int passageLength = target.length();
int effectiveLength = Math.min(input.length(), passageLength);
int correctChars = 0;
int incorrectChars = 0;
Map<Character, Integer> mistypedChars = new LinkedHashMap<>();
for (int i = 0; i < effectiveLength; i++) {
    char expected = target.charAt(i);
    char actual = input.charAt(i);
    if (actual == expected) {
        correctChars++;
    } else {
        incorrectChars++;
        mistypedChars.merge(expected, 1, Integer::sum);
    }
}
int totalCharsTyped = effectiveLength;
double safeElapsed = Math.max(0.0, elapsedSeconds);
double timeInMinutes = safeElapsed / 60.0;
double wpm = (timeInMinutes > 0.0 && correctChars > 0)
        ? (correctChars / 5.0) / timeInMinutes
        : 0.0;
double netWpm = (timeInMinutes > 0.0 && totalCharsTyped > 0)
        ? Math.max(0.0, ((totalCharsTyped / 5.0) - incorrectChars)
                / timeInMinutes)
        : 0.0;
double accuracy = totalCharsTyped > 0
        ? (correctChars * 100.0) / totalCharsTyped
        : 0.0;
double errorPercentage = totalCharsTyped > 0
        ? (incorrectChars * 100.0) / totalCharsTyped
        : 0.0;
double completionPercentage = passageLength > 0
        ? Math.min(100.0, (totalCharsTyped * 100.0) / passageLength)
        : 0.0;
String rating = determinePerformanceRating(wpm, accuracy,
        totalCharsTyped);
public String determinePerformanceRating(double wpm, double accuracy,
        int totalCharsTyped) {
    if (totalCharsTyped <= 0) {
        return "Incomplete";
    }
    if (wpm >= 80.0 && accuracy >= 96.0) {
        return "Elite";
    }
    if (wpm >= 65.0 && accuracy >= 94.0) {
        return "Excellent";
    }
    if (wpm >= 45.0 && accuracy >= 90.0) {
        return "Proficient";
    }
    if (wpm >= 25.0 && accuracy >= 82.0) {
        return "Developing";
    }
    return "Beginner";
}
String timedAggSql = """
        SELECT
            COUNT(*) AS total_tests,
            COALESCE(AVG(gross_wpm), 0.0) AS avg_wpm,
            COALESCE(MAX(gross_wpm), 0.0) AS best_wpm,
            COALESCE(AVG(accuracy), 0.0) AS avg_acc,
            MAX(completed_at) AS last_test_at
        FROM typing_tests
        WHERE user_id = ? AND is_practice = 0
        """;
String totalTimeSql = """
        SELECT COALESCE(SUM(elapsed_seconds), 0.0) AS total_seconds
        FROM typing_tests
        WHERE user_id = ?
        """;
recomputeUserStatistics(conn, test.getUserId());
    conn.commit();
    return test;
} catch (SQLException ex) {
    conn.rollback();
    throw ex;
} finally {
    conn.setAutoCommit(prevAutoCommit);
}
