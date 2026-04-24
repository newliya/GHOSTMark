import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class FindLongestRepeatingSubseq {
public static int findLongestRepeatingSubseq(String _slow) {
int _count;
_count = 0;
for (int _i = 0; _i < _slow.length(); ++_i) {
int _diff;
_diff = 0;
for (int _j = _i + 1; _j < _slow.length(); ++_j) {
if (_slow.charAt(_i) == _slow.charAt(_j)) {
++_diff;
}
}
if (_diff > 0) {
++_count;
}
}
return _count;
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
