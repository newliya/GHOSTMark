import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class ConcatenateElements {
public static String concatenateElements(List<String> sQLRecoverableUnitImpl) {
StringBuilder sb = new StringBuilder();
for (int i = 0; i < sQLRecoverableUnitImpl.size(); ++i) {
if (sb.length() == 0) {
sb.append("  ");
} else {
sb.append(" ");
}
sb.append(sQLRecoverableUnitImpl.get(i));
}
return sb.toString();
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
        List<String> arg00 = Arrays.asList("hello", "there", "have", "a", "rocky", "day");
        String x0 = ConcatenateElements.concatenateElements(Arrays.asList("hello", "there", "have", "a", "rocky", "day"));
        String v0 = "  hello there have a rocky day";
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<String> arg10 = Arrays.asList("Hi", "there", "How", "are", "you");
        String x1 = ConcatenateElements.concatenateElements(Arrays.asList("Hi", "there", "How", "are", "you"));
        String v1 = "  Hi there How are you";
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<String> arg20 = Arrays.asList("Part", "of", "the", "journey", "is", "end");
        String x2 = ConcatenateElements.concatenateElements(Arrays.asList("Part", "of", "the", "journey", "is", "end"));
        String v2 = "  Part of the journey is end";
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
