// ──────────────────────────────────────────────────
// Problem  : 1201. Ugly Number III
// Difficulty: Medium
// Tags     : Math, Binary Search, Combinatorics, Number Theory, Least Common Multiple, Euclidean Algorithm, Greatest Common Divisor, Inclusion-Exclusion Principle
// Link     : https://leetcode.com/problems/ugly-number-iii/
// Runtime  : 0 ms (beats 100%)
// Memory   : 41740000 (beats 40%)
// Language : java
// Copyright: (c) 2026 Shweta-Sripathi. All rights reserved.
// Synced by: leetie
// ──────────────────────────────────────────────────

class Solution {
    public int nthUglyNumber(int n, int a, int b, int c) {
        long la = a, lb = b, lc = c;
        long lcmAB = lcm(la, lb);
        long lcmBC = lcm(lb, lc);
        long lcmAC = lcm(la, lc);
        long lcmABC = lcm(lcmAB, lc);

        long low = 1;
        long high = 2_000_000_000L;

        while (low < high) {
            long mid = low + (high - low) / 2;
            long uglyCount = countUgly(mid, la, lb, lc, lcmAB, lcmBC, lcmAC, lcmABC);

            if (uglyCount >= n) {
                high = mid;
            } else {
                low = mid + 1;
            }
        }

        return (int) low;
    }

    private long countUgly(
        long x,
        long a,
        long b,
        long c,
        long ab,
        long bc,
        long ac,
        long abc
    ) {
        return (x / a) + (x / b) + (x / c)
             - (x / ab) - (x / bc) - (x / ac)
             + (x / abc);
    }

    private long gcd(long x, long y) {
        while (y != 0) {
            long temp = x % y;
            x = y;
            y = temp;
        }
        return x;
    }

    private long lcm(long x, long y) {
        return (x / gcd(x, y)) * y;
    }
}