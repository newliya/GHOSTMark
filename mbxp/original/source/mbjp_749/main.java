import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class SortNumericStrings {
public static List<Integer> sortNumericStrings(List<String> numsStr) {
List<Integer> res = new ArrayList<Integer>();
for (int i = 0; i < numsStr.size(); ++i) {
int consecutive;
consecutive = 0;
if (numsStr.get(i).indexOf(' ') == -1) {
consecutive = Integer.parseInt(numsStr.get(i));
} else {
consecutive = Integer.parseInt(numsStr.get(i).split(" ")[0]);
}
res.add(consecutive);
}
Collections.sort(res);
return res;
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
        List<String> arg00 = Arrays.asList("4", "12", "45", "7", "0", "100", "200", "-12", "-500");
        List<Integer> x0 = SortNumericStrings.sortNumericStrings(Arrays.asList("4", "12", "45", "7", "0", "100", "200", "-12", "-500"));
        List<Integer> v0 = Arrays.asList(-500, -12, 0, 4, 7, 12, 45, 100, 200);
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<String> arg10 = Arrays.asList("2", "3", "8", "4", "7", "9", "8", "2", "6", "5", "1", "6", "1", "2", "3", "4", "6", "9", "1", "2");
        List<Integer> x1 = SortNumericStrings.sortNumericStrings(Arrays.asList("2", "3", "8", "4", "7", "9", "8", "2", "6", "5", "1", "6", "1", "2", "3", "4", "6", "9", "1", "2"));
        List<Integer> v1 = Arrays.asList(1, 1, 1, 2, 2, 2, 2, 3, 3, 4, 4, 5, 6, 6, 6, 7, 8, 8, 9, 9);
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<String> arg20 = Arrays.asList("1", "3", "5", "7", "1", "3", "13", "15", "17", "5", "7 ", "9", "1", "11");
        List<Integer> x2 = SortNumericStrings.sortNumericStrings(Arrays.asList("1", "3", "5", "7", "1", "3", "13", "15", "17", "5", "7 ", "9", "1", "11"));
        List<Integer> v2 = Arrays.asList(1, 1, 1, 3, 3, 5, 5, 7, 7, 9, 11, 13, 15, 17);
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
