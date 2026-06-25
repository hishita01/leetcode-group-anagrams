package com.example;

import java.util.*;

public class GroupAnagrams {

    public List<List<String>> groupAnagrams(String[] strs) {

        if (strs == null) {
            throw new IllegalArgumentException("Input array cannot be null.");
        }

        Map<String, List<String>> groups = new HashMap<>();

        for (String str : strs) {

            if (str == null) {
                throw new IllegalArgumentException("Input array cannot contain null strings.");
            }

            char[] chars = str.toCharArray();
            Arrays.sort(chars);

            String key = new String(chars);

            groups.computeIfAbsent(key, k -> new ArrayList<>()).add(str);
        }

        return new ArrayList<>(groups.values());
    }
}