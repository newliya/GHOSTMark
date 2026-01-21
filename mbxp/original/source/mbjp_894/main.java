import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class FloatToTuple {
public static List<Double> floatToTuple(String Columnref) {
String[] Tokens;
Tokens = Columnref.split(",");
List<Double> List = new ArrayList<>();
for (String Token : Tokens) {
String[] Tuple;
Tuple = Token.trim().split(",");
if (Tuple.length == 2) {
List.add(Double.parseDouble(Tuple[0].trim()));
} else if (Tuple.length == 1) {
List.add(Double.parseDouble(Tuple[0].trim()));
}
}
return List;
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
        String arg00 = "1.2, 1.3, 2.3, 2.4, 6.5";
        List<Double> x0 = FloatToTuple.floatToTuple("1.2, 1.3, 2.3, 2.4, 6.5");
        List<Double> v0 = Arrays.asList(1.2, 1.3, 2.3, 2.4, 6.5);
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        String arg10 = "2.3, 2.4, 5.6, 5.4, 8.9";
        List<Double> x1 = FloatToTuple.floatToTuple("2.3, 2.4, 5.6, 5.4, 8.9");
        List<Double> v1 = Arrays.asList(2.3, 2.4, 5.6, 5.4, 8.9);
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        String arg20 = "0.3, 0.5, 7.8, 9.4";
        List<Double> x2 = FloatToTuple.floatToTuple("0.3, 0.5, 7.8, 9.4");
        List<Double> v2 = Arrays.asList(0.3, 0.5, 7.8, 9.4);
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
