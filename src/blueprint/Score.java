package blueprint;

import java.time.LocalDateTime;

public class Score {

    private String name;
    private String quizType;
    private int totalQuestions;
    private int score;
    private float percentage;
    private LocalDateTime dateTime;

    public Score(String name, String quizType, int totalQuestions, int score, float percentage, LocalDateTime dateTime) {
        this.name = name;
        this.quizType = quizType;
        this.totalQuestions = totalQuestions;
        this.score = score;
        this.percentage = percentage;
        this.dateTime = dateTime;
    }

    public String getName() {
        return name;
    }

    public String getQuizType() {
        return quizType;
    }

    public int getScore() {
        return score;
    }

    public int getTotalQuestions() {
        return totalQuestions;
    }

    public float getPercentage() {
        return percentage;
    }

    public LocalDateTime getDateTime() {
        return dateTime;
    }
}
