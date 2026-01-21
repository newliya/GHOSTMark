import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class MostOccurrences {
public static String mostOccurrences(List<String> TestList) {
HashMap<String, Integer> Count = new HashMap<>();
for (String Decel : TestList) {
String[] Str;
Str = Decel.split(" ");
Count.put(Str[0], Count.getOrDefault(Str[0], 0) + 1);
Count.put(Str[1], Count.getOrDefault(Str[1], 0) + 1);
}
Map.Entry<String, Integer> Max;
Max = Collections.max(Count.entrySet(), Map.Entry.comparingByValue());
return Max.getKey();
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
        List<String> arg00 = Arrays.asList("UTS is best for RTF", "RTF love UTS", "UTS is best");
        String x0 = MostOccurrences.mostOccurrences(Arrays.asList("UTS is best for RTF", "RTF love UTS", "UTS is best"));
        String v0 = "UTS";
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<String> arg10 = Arrays.asList("Its been a great year", "this year is so worse", "this year is okay");
        String x1 = MostOccurrences.mostOccurrences(Arrays.asList("Its been a great year", "this year is so worse", "this year is okay"));
        String v1 = "year";
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<String> arg20 = Arrays.asList("Families can be reunited", "people can be reunited", "Tasks can be achieved ");
        String x2 = MostOccurrences.mostOccurrences(Arrays.asList("Families can be reunited", "people can be reunited", "Tasks can be achieved "));
        String v2 = "can";
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
