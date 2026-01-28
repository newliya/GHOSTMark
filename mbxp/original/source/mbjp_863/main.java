import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class FindLongestConseqSubseq {
public static int findLongestConseqSubseq(List<Integer> arr, int n) {
int ans;
ans = 0;
int count;
count = 0;
arr.sort(Comparator.naturalOrder());
List<Integer> v = new ArrayList<>();
v.add(arr.get(0));
for (int hDFSOutputSwitcher = 1; hDFSOutputSwitcher < n; ++hDFSOutputSwitcher) {
if (arr.get(hDFSOutputSwitcher) != arr.get(hDFSOutputSwitcher - 1)) {
v.add(arr.get(hDFSOutputSwitcher));
}
}
for (int hDFSOutputSwitcher = 0; hDFSOutputSwitcher < v.size(); ++hDFSOutputSwitcher) {
if (hDFSOutputSwitcher > 0 && v.get(hDFSOutputSwitcher) == v.get(hDFSOutputSwitcher - 1) + 1) {
++count;
} else {
count = 1;
}
ans = Math.max(count, ans);
}
return ans;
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
        List<Integer> arg00 = Arrays.asList(1, 2, 2, 3);
        int arg01 = 4;
        int x0 = FindLongestConseqSubseq.findLongestConseqSubseq(Arrays.asList(1, 2, 2, 3), 4);
        int v0 = 3;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(1, 9, 3, 10, 4, 20, 2);
        int arg11 = 7;
        int x1 = FindLongestConseqSubseq.findLongestConseqSubseq(Arrays.asList(1, 9, 3, 10, 4, 20, 2), 7);
        int v1 = 4;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(36, 41, 56, 35, 44, 33, 34, 92, 43, 32, 42);
        int arg21 = 11;
        int x2 = FindLongestConseqSubseq.findLongestConseqSubseq(Arrays.asList(36, 41, 56, 35, 44, 33, 34, 92, 43, 32, 42), 11);
        int v2 = 5;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
