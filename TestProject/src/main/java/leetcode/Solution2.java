package leetcode;

import java.util.Locale;
import java.util.Set;

public class Solution2 {
    public int myAtoi(String s) {
        String validNums = "0123456789";
        boolean negativeNum = false;
        String str = s.trim();

        long res = 0;
        for(int i = 0 ; i <str.length() && i < 200 ; i ++ ) {
            char c = str.charAt(i);
            if (i == 0) {
                if (c == '-'){
                    negativeNum = true;
                    continue;
                }
                else if (c =='+'){
                    continue;
                }
            }
            if (validNums.indexOf(c) > -1) {
                res = res * 10 + Character.getNumericValue(c);
            } else {
                break;
            }
            if (negativeNum && res * -1 <= Integer.MIN_VALUE) {
                return Integer.MIN_VALUE;
            }
            if (!negativeNum  && res >= Integer.MAX_VALUE) {
                    return Integer.MAX_VALUE;
            }
        }
        if (negativeNum) {
            return (int)res * -1;
        }
        else {
            return (int)res;
        }
    }
}

