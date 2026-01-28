import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class ListToFloat {
public static String listToFloat(List<List<String>> _scriptpath) {
List<String> _result = new ArrayList<>();
for (List<String> _list : _scriptpath) {
_result.add("(" + Double.valueOf(_list.get(0)) + ", " + Double.valueOf(_list.get(1)) + ")");
}
return "[" + String.join(", ", _result) + "]";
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
        List<List<String>> arg00 = Arrays.asList(Arrays.asList("3", "4"), Arrays.asList("1", "26.45"), Arrays.asList("7.32", "8"), Arrays.asList("4", "8"));
        String x0 = ListToFloat.listToFloat(Arrays.asList(Arrays.asList("3", "4"), Arrays.asList("1", "26.45"), Arrays.asList("7.32", "8"), Arrays.asList("4", "8")));
        String v0 = "[(3.0, 4.0), (1.0, 26.45), (7.32, 8.0), (4.0, 8.0)]";
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<List<String>> arg10 = Arrays.asList(Arrays.asList("4", "4"), Arrays.asList("2", "27"), Arrays.asList("4.12", "9"), Arrays.asList("7", "11"));
        String x1 = ListToFloat.listToFloat(Arrays.asList(Arrays.asList("4", "4"), Arrays.asList("2", "27"), Arrays.asList("4.12", "9"), Arrays.asList("7", "11")));
        String v1 = "[(4.0, 4.0), (2.0, 27.0), (4.12, 9.0), (7.0, 11.0)]";
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<List<String>> arg20 = Arrays.asList(Arrays.asList("6", "78"), Arrays.asList("5", "26.45"), Arrays.asList("1.33", "4"), Arrays.asList("82", "13"));
        String x2 = ListToFloat.listToFloat(Arrays.asList(Arrays.asList("6", "78"), Arrays.asList("5", "26.45"), Arrays.asList("1.33", "4"), Arrays.asList("82", "13")));
        String v2 = "[(6.0, 78.0), (5.0, 26.45), (1.33, 4.0), (82.0, 13.0)]";
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
