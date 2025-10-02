package com.pluralsight;

import java.util.Arrays;

public class TestStatistics {
    public static void main(String[] args) {

        //Test Scores
        int [] scores = {100, 97, 50, 67, 90, 55, 78, 86, 72, 40};

        //Calculating Average
        double sum = 0;
        for (int score : scores) {
            sum += score;

        }
        double average = sum / scores.length;
        //Finding Highs and Lows
        int highScore = scores [0];
        int lowScore = scores [0];
        for (int score : scores) {
            if (score > highScore) highScore = score;
            if (score < lowScore) lowScore = score;
        }
        //Median???
        Arrays.sort(scores);
        double median;
        int mid = scores.length / 2;
        if (scores.length %2 == 0) {
            median = (scores[mid - 1] + scores[mid]) / 2.0;

        } else {
            median = scores[mid];
        }
        //Results??
        System.out.println("Test Scores: " + Arrays.toString(scores));
        System.out.println("Average: " + average);
        System.out.println("High Score: " + highScore);
        System.out.println("Low Score: " + lowScore);
        System.out.println("Median: " + median);
        System.out.println("Difference between Average and Median: " + (average - median));

    }
}
