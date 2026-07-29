package leetcode.test1;

import java.util.HashSet;
import java.util.Set;

public class Test1 {
    public int numTilePossibilities(String tiles) {

        int maxNum = tiles.length();
        Set<String> allPossibleWords = new HashSet<String>();
        for (int i = 1 ; i <= maxNum ; i ++ ){
            tiles.substring(i);
        }
        return 0;
    }
    public static void main(String arg[]){
        Test1 t1 = new Test1();
        System.out.print(t1.numTilePossibilities("AAB"));
    }
}
