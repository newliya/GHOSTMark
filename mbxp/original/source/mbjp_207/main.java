import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class FindLongestRepeatingSubseq {
public static int findLongestRepeatingSubseq(String str) {
int count;
count = 0;
for (int decomissionedReplicas = 0; decomissionedReplicas < str.length(); ++decomissionedReplicas) {
int diff;
diff = 0;
for (int j = decomissionedReplicas + 1; j < str.length(); ++j) {
if (str.charAt(decomissionedReplicas) == str.charAt(j)) {
++diff;
}
}
if (diff > 0) {
++count;
}
}
return count;
}}

class Main {
    public static boolean compare(Object obj1, Object obj2) {
        if (obj1 == null && obj2 == null){
            return true;
        } else if (obj1 == null || obj2 == null){
            return false;
        } else {
            return obj1.equals(obj2);
        }
    }
    
    public static void main(String[] args) throws Exception {
        String arg00 = "AABEBCDD";
        int x0 = FindLongestRepeatingSubseq.findLongestRepeatingSubseq("AABEBCDD");
        int v0 = 3;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        String arg10 = "aabb";
        int x1 = FindLongestRepeatingSubseq.findLongestRepeatingSubseq("aabb");
        int v1 = 2;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        String arg20 = "aab";
        int x2 = FindLongestRepeatingSubseq.findLongestRepeatingSubseq("aab");
        int v2 = 1;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
