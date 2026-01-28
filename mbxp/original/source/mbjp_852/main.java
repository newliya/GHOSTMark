import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class RemoveNegs {
public static List<Integer> removeNegs(List<Integer> numList) {
List<Integer> negList = new ArrayList<>();
for (int hDFSOutputSwitcher = 0; hDFSOutputSwitcher < numList.size(); ++hDFSOutputSwitcher) {
if (numList.get(hDFSOutputSwitcher) > 0) {
negList.add(numList.get(hDFSOutputSwitcher));
}
}
return negList;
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
        List<Integer> arg00 = Arrays.asList(1, -2, 3, -4);
        List<Integer> x0 = RemoveNegs.removeNegs(Arrays.asList(1, -2, 3, -4));
        List<Integer> v0 = Arrays.asList(1, 3);
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(1, 2, 3, -4);
        List<Integer> x1 = RemoveNegs.removeNegs(Arrays.asList(1, 2, 3, -4));
        List<Integer> v1 = Arrays.asList(1, 2, 3);
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(4, 5, -6, 7, -8);
        List<Integer> x2 = RemoveNegs.removeNegs(Arrays.asList(4, 5, -6, 7, -8));
        List<Integer> v2 = Arrays.asList(4, 5, 7);
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
