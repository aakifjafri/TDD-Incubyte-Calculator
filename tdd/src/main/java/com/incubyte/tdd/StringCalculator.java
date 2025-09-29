package com.incubyte.tdd;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

public class StringCalculator {

    public int add(String numbers) {
        if (numbers == null || numbers.isEmpty()) {
            return 0;
        }


        String splitRegex = ",|\n"; // default: comma or newline


        // Custom delimiter header: "//<delimiter>\n<numbers>"
        if (numbers.startsWith("//")) {
            int newline = numbers.indexOf('\n');
            if (newline == -1) {
        // No numbers provided after header; treat as empty content
                return 0;
            }
            String customDelimiter = numbers.substring(2, newline);
            splitRegex = Pattern.quote(customDelimiter); // escape regex metacharacters
            numbers = numbers.substring(newline + 1);
        }


        String[] tokens = numbers.split(splitRegex);
        List<Integer> negatives = new ArrayList<>();
        int sum = 0;


        for (String token : tokens) {
            if (token == null) continue;
            String t = token.trim();
            if (t.isEmpty()) continue; // guard against trailing delimiters


            int value = Integer.parseInt(t);
            if (value < 0) {
                negatives.add(value);
            } else {
                sum += value;
            }
        }


        if (!negatives.isEmpty()) {
            String joined = negatives.stream()
                    .map(String::valueOf)
                    .collect(Collectors.joining(","));
            throw new IllegalArgumentException("negative numbers not allowed " + joined);
        }

        return sum;
    }

}
