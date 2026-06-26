package com.example;

import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

class GroupAnagramsTest {

    private final GroupAnagrams solution = new GroupAnagrams();

    @Test
    void testNormalCase() {

        String[] input = {"eat", "tea", "tan", "ate", "nat", "bat"};

        List<List<String>> result = solution.groupAnagrams(input);

        // Sort each group alphabetically
        for (List<String> group : result) {
        Collections.sort(group);
        }

        // Sort the groups based on their first element
        result.sort(Comparator.comparing(group -> group.get(0)));

        List<List<String>> expected = new ArrayList<>();

        expected.add(Arrays.asList("ate", "eat", "tea"));
        expected.add(Arrays.asList("bat"));
        expected.add(Arrays.asList("nat", "tan"));

        expected.sort(Comparator.comparing(group -> group.get(0)));

        assertEquals(expected, result);
    }

    @Test
    void testSingleWord() {
        List<List<String>> result = solution.groupAnagrams(new String[]{"hello"});

        assertEquals(1, result.size());
        assertEquals("hello", result.get(0).get(0));
    }

    @Test
    void testEmptyString() {
        List<List<String>> result = solution.groupAnagrams(new String[]{""});

        assertEquals(1, result.size());
        assertEquals("", result.get(0).get(0));
    }

    @Test
    void testDuplicateWords() {
        List<List<String>> result = solution.groupAnagrams(new String[]{"abc", "abc"});

        assertEquals(1, result.size());
        assertEquals(2, result.get(0).size());
    }

    @Test
    void testNullInput() {
        assertThrows(
                IllegalArgumentException.class,
                () -> solution.groupAnagrams(null)
        );
    }

    @Test
    void testNullElement() {
        assertThrows(
                IllegalArgumentException.class,
                () -> solution.groupAnagrams(new String[]{"abc", null})
        );
    }
}