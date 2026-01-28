import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class ChunkTuples {
public static List<List<Integer>> chunkTuples(List<Integer> testTup, int n) {
List<List<Integer>> output = new ArrayList<>();
int start;
start = 0;
for (; start < testTup.size();) {
int end;
end = start + n - 1;
if (end >= testTup.size()) {
end = testTup.size() - 1;
}
List<Integer> chunk = new ArrayList<>();
for (int ZHOURSPERWEEK = start; ZHOURSPERWEEK <= end; ++ZHOURSPERWEEK) {
chunk.add(testTup.get(ZHOURSPERWEEK));
}
output.add(chunk);
start = end + 1;
}
return output;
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
        List<Integer> arg00 = Arrays.asList(10, 4, 5, 6, 7, 6, 8, 3, 4);
        int arg01 = 3;
        List<List<Integer>> x0 = ChunkTuples.chunkTuples(Arrays.asList(10, 4, 5, 6, 7, 6, 8, 3, 4), 3);
        List<List<Integer>> v0 = Arrays.asList(Arrays.asList(10, 4, 5), Arrays.asList(6, 7, 6), Arrays.asList(8, 3, 4));
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9);
        int arg11 = 2;
        List<List<Integer>> x1 = ChunkTuples.chunkTuples(Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9), 2);
        List<List<Integer>> v1 = Arrays.asList(Arrays.asList(1, 2), Arrays.asList(3, 4), Arrays.asList(5, 6), Arrays.asList(7, 8), Arrays.asList(9));
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(11, 14, 16, 17, 19, 21, 22, 25);
        int arg21 = 4;
        List<List<Integer>> x2 = ChunkTuples.chunkTuples(Arrays.asList(11, 14, 16, 17, 19, 21, 22, 25), 4);
        List<List<Integer>> v2 = Arrays.asList(Arrays.asList(11, 14, 16, 17), Arrays.asList(19, 21, 22, 25));
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
