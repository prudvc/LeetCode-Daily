
import java.util.*;


class Solution {
public int minimumTimeToInitialState(String word, int k) {
int n = word.length();

    for (int i = 1; i <= n; i++) {
        int pos = i * k;

        if (pos >= n) {
            return i;
        }

        if (word.substring(pos).equals(word.substring(0, n - pos))) {
            return i;
        }
    }

    return -1;
}

}

class leetC_3029
    {

     public static void main(String args[])
         {


            Solution f=new Solution();

            String word = "abacaba";
          //  String word = "abcbabcd";

          int k=3;

          System.out.println(f.minimumTimeToInitialState(word, k));


    }

}




