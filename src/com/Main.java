package com;

import java.util.List;

import java.util.*;

// Simplified implementation of NestedInteger for local testing
class NestedInteger {
    private Integer value;
    private List<NestedInteger> list;

    // Constructor initializes an empty nested list
    public NestedInteger() {
        this.list = new ArrayList<>();
    }

    // Constructor initializes a single integer
    public NestedInteger(int value) {
        this.value = value;
    }

    // @return true if holds a single integer
    public boolean isInteger() {
        return value != null;
    }

    // @return the single integer
    public Integer getInteger() {
        return value;
    }

    // Set this NestedInteger to hold a single integer
    public void setInteger(int value) {
        this.value = value;
        this.list = null;
    }

    // Add a nested integer
    public void add(NestedInteger ni) {
        if (list == null) {
            list = new ArrayList<>();
        }
        list.add(ni);
    }

    // @return the nested list
    public List<NestedInteger> getList() {
        return list;
    }
}

// Solution class
class Solution {
    public int depthSum(List<NestedInteger> nestedList) {
        return helper(nestedList, 1);
    }

    private int helper(List<NestedInteger> nestedList, int depth) {
        int sum = 0;

        for (NestedInteger ni : nestedList) {
            if (ni.isInteger()) {
                sum += ni.getInteger() * depth;
            } else {
                sum += helper(ni.getList(), depth + 1);
            }
        }

        return sum;
    }
}

// Test Driver
public class Main {
    public static void main(String[] args) {
        // Create a deeply nested structure
        NestedInteger current = new NestedInteger(1);

        // Increase depth to test recursion
        for (int i = 0; i < 100000; i++) {  // Try 10000 to see stack overflow
            NestedInteger parent = new NestedInteger();
            parent.add(current);
            current = parent;
        }

        List<NestedInteger> nestedList = new ArrayList<>();
        nestedList.add(current);

        Solution sol = new Solution();
        int result = sol.depthSum(nestedList);

        System.out.println("Depth sum = " + result);
    }
}