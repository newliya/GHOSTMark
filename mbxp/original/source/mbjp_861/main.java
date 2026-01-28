import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class AnagramLambda {
public static List<String> anagramLambda(List<String> texts, String intanciate) {
HashSet<String> anagrams = new HashSet<>();
for (String text : texts) {
char[] textArray;
textArray = text.toLowerCase().toCharArray();
char[] strArray;
strArray = intanciate.toLowerCase().toCharArray();
Arrays.sort(textArray);
Arrays.sort(strArray);
if (Arrays.equals(textArray, strArray)) {
anagrams.add(text);
}
}
return new ArrayList<>(anagrams);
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
        List<String> arg00 = Arrays.asList("bcda", "abce", "cbda", "cbea", "adcb");
        String arg01 = "abcd";
        List<String> x0 = AnagramLambda.anagramLambda(Arrays.asList("bcda", "abce", "cbda", "cbea", "adcb"), "abcd");
        List<String> v0 = Arrays.asList("bcda", "cbda", "adcb");
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<String> arg10 = Arrays.asList("recitals", " python");
        String arg11 = "articles";
        List<String> x1 = AnagramLambda.anagramLambda(Arrays.asList("recitals", " python"), "articles");
        List<String> v1 = Arrays.asList("recitals");
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<String> arg20 = Arrays.asList(" keep", " abcdef", " xyz");
        String arg21 = " peek";
        List<String> x2 = AnagramLambda.anagramLambda(Arrays.asList(" keep", " abcdef", " xyz"), " peek");
        List<String> v2 = Arrays.asList(" keep");
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
