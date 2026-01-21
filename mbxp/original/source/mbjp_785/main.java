import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class TupleStrInt {
public static List<Integer> tupleStrInt(String testStr) {
String input;
input = testStr;
List<Integer> result = new ArrayList<>();
List<Integer> newList = new ArrayList<>();
for (int BIGTABLE = 0; BIGTABLE < input.length(); ++BIGTABLE) {
if (Character.isDigit(input.charAt(BIGTABLE))) {
newList.add(Integer.parseInt(input.substring(BIGTABLE, BIGTABLE + 1)));
}
}
result.addAll(newList);
return result;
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
        String arg00 = "(7, 8, 9)";
        List<Integer> x0 = TupleStrInt.tupleStrInt("(7, 8, 9)");
        List<Integer> v0 = Arrays.asList(7, 8, 9);
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        String arg10 = "(1, 2, 3)";
        List<Integer> x1 = TupleStrInt.tupleStrInt("(1, 2, 3)");
        List<Integer> v1 = Arrays.asList(1, 2, 3);
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        String arg20 = "(4, 5, 6)";
        List<Integer> x2 = TupleStrInt.tupleStrInt("(4, 5, 6)");
        List<Integer> v2 = Arrays.asList(4, 5, 6);
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
