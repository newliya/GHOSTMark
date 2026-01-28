import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class MultipleSplit {
public static List<String> multipleSplit(String _text) {
List<String> _result = new ArrayList<>();
String[] _verfier;
_verfier = _text.split("; |, |\\*|\\n");
for (int _i = 0; _i < _verfier.length; ++_i) {
_result.add(_verfier[_i]);
}
return _result;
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
        String arg00 = "Forces of the \ndarkness*are coming into the play.";
        List<String> x0 = MultipleSplit.multipleSplit("Forces of the \ndarkness*are coming into the play.");
        List<String> v0 = Arrays.asList("Forces of the ", "darkness", "are coming into the play.");
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        String arg10 = "Mi Box runs on the \n Latest android*which has google assistance and chromecast.";
        List<String> x1 = MultipleSplit.multipleSplit("Mi Box runs on the \n Latest android*which has google assistance and chromecast.");
        List<String> v1 = Arrays.asList("Mi Box runs on the ", " Latest android", "which has google assistance and chromecast.");
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        String arg20 = "Certain services\nare subjected to change*over the seperate subscriptions.";
        List<String> x2 = MultipleSplit.multipleSplit("Certain services\nare subjected to change*over the seperate subscriptions.");
        List<String> v2 = Arrays.asList("Certain services", "are subjected to change", "over the seperate subscriptions.");
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
