package com.amigoscode._7_streams._7_statistics;

import java.util.DoubleSummaryStatistics;
import java.util.IntSummaryStatistics;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Exercise: Summary Statistics
 *
 * Learn how to use IntSummaryStatistics, DoubleSummaryStatistics,
 * and LongSummaryStatistics to compute multiple aggregate values
 * (count, sum, min, max, average) in a single pass.
 */
public class SummaryStatistics {

    record Sale(String product, double amount, int unitsSold) {}

    public static void main(String[] args) {
        List<Integer> scores = List.of(85, 92, 78, 95, 88, 73, 91, 82, 97, 76);

        List<Sale> sales = List.of(
                new Sale("Product A", 150.0, 10),
                new Sale("Product B", 200.0, 5),
                new Sale("Product C", 75.0, 20),
                new Sale("Product D", 300.0, 3),
                new Sale("Product E", 125.0, 12)
        );

        List<Integer> batch1 = List.of(10, 20, 30, 40, 50);
        List<Integer> batch2 = List.of(60, 70, 80, 90, 100);

        // TODO: 1 - Get IntSummaryStatistics from the 'scores' list
        //           Use mapToInt and summaryStatistics()
        //           Store the result in a variable
        IntSummaryStatistics scoresStats = scores.stream().mapToInt(score -> score).summaryStatistics();


        // TODO: 2 - Print the count, sum, min, max, and average from the
        //           IntSummaryStatistics obtained in TODO 1
        //           Use getCount(), getSum(), getMin(), getMax(), getAverage()
        System.out.println("Count: " + scoresStats.getCount());
        System.out.println("Sum:"  + scoresStats.getSum());
        System.out.println("Min: " + scoresStats.getMin());
        System.out.println("Max: " + scoresStats.getMax());
        System.out.println("Avg: " + scoresStats.getAverage());


        // TODO: 3 - Use the Collectors.summarizingInt() collector to get
        //           IntSummaryStatistics for unitsSold from 'sales'
        //           Print the result
        IntSummaryStatistics salesStats = sales
                .stream()
                .collect(Collectors.summarizingInt(s-> s.unitsSold()));
        System.out.println("Count: " + salesStats.getCount());
        System.out.println("Sum:"  + salesStats.getSum());
        System.out.println("Min: " + salesStats.getMin());
        System.out.println("Max: " + salesStats.getMax());
        System.out.println("Avg: " + salesStats.getAverage());

        // TODO: 4 - Create DoubleSummaryStatistics for the sale amounts from 'sales'
        //           Use mapToDouble and summaryStatistics()
        //           Print all the statistics
        DoubleSummaryStatistics salesStatsDouble =
                sales.stream().mapToDouble(Sale::amount).summaryStatistics();

        System.out.println("Count: " + salesStatsDouble.getCount());
        System.out.println("Sum:"  + salesStatsDouble.getSum());
        System.out.println("Min: " + salesStatsDouble.getMin());
        System.out.println("Max: " + salesStatsDouble.getMax());
        System.out.println("Avg: " + salesStatsDouble.getAverage());

        // TODO: 5 - Combine two IntSummaryStatistics:
        //           Create stats for 'batch1' and 'batch2' separately,
        //           then use the combine() method to merge them
        //           Print the combined statistics
        IntSummaryStatistics b1 = batch1.stream().mapToInt(b -> b).summaryStatistics();
        IntSummaryStatistics b2 = batch1.stream().mapToInt(b -> b).summaryStatistics();
        b1.combine(b2);
        System.out.println("Count: " + b1.getCount());
        System.out.println("Sum:"  + b1.getSum());
        System.out.println("Min: " + b1.getMin());
        System.out.println("Max: " + b1.getMax());
        System.out.println("Avg: " + b1.getAverage());

    }
}
