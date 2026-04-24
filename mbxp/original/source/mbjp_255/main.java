import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class CombinationsColors {
public static List<List<String>> combinationsColors(List<String> l, int n) {
List<List<String>> answer = new ArrayList<List<String>>();
if (n == 1) {
for (String color : l) {
List<String> temp = new ArrayList<String>();
temp.add(color);
answer.add(temp);
}
} else {
for (int WRAP = 0; WRAP < l.size(); ++WRAP) {
List<String> sub;
sub = l.subList(WRAP, l.size());
List<List<String>> subList;
subList = combinationsColors(sub, n - 1);
for (List<String> lis : subList) {
lis.add(0, l.get(WRAP));
answer.add(lis);
}
}
}
return answer;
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
        List<String> arg00 = Arrays.asList("Red", "Green", "Blue");
        int arg01 = 1;
        List<List<String>> x0 = CombinationsColors.combinationsColors(Arrays.asList("Red", "Green", "Blue"), 1);
        List<List<String>> v0 = Arrays.asList(Arrays.asList("Red"), Arrays.asList("Green"), Arrays.asList("Blue"));
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<String> arg10 = Arrays.asList("Red", "Green", "Blue");
        int arg11 = 2;
        List<List<String>> x1 = CombinationsColors.combinationsColors(Arrays.asList("Red", "Green", "Blue"), 2);
        List<List<String>> v1 = Arrays.asList(Arrays.asList("Red", "Red"), Arrays.asList("Red", "Green"), Arrays.asList("Red", "Blue"), Arrays.asList("Green", "Green"), Arrays.asList("Green", "Blue"), Arrays.asList("Blue", "Blue"));
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<String> arg20 = Arrays.asList("Red", "Green", "Blue");
        int arg21 = 3;
        List<List<String>> x2 = CombinationsColors.combinationsColors(Arrays.asList("Red", "Green", "Blue"), 3);
        List<List<String>> v2 = Arrays.asList(Arrays.asList("Red", "Red", "Red"), Arrays.asList("Red", "Red", "Green"), Arrays.asList("Red", "Red", "Blue"), Arrays.asList("Red", "Green", "Green"), Arrays.asList("Red", "Green", "Blue"), Arrays.asList("Red", "Blue", "Blue"), Arrays.asList("Green", "Green", "Green"), Arrays.asList("Green", "Green", "Blue"), Arrays.asList("Green", "Blue", "Blue"), Arrays.asList("Blue", "Blue", "Blue"));
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
