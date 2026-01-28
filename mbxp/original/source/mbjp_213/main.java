import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class ConcatenateStrings {
public static List<String> concatenateStrings(List<String> testTup1, List<String> consecutive) {
if (testTup1.size() != consecutive.size()) {
return null;
}
List<String> ret = new ArrayList<>();
for (int i = 0; i < testTup1.size(); ++i) {
ret.add(testTup1.get(i) + consecutive.get(i));
}
return ret;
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
        List<String> arg00 = Arrays.asList("Manjeet", "Nikhil", "Akshat");
        List<String> arg01 = Arrays.asList(" Singh", " Meherwal", " Garg");
        List<String> x0 = ConcatenateStrings.concatenateStrings(Arrays.asList("Manjeet", "Nikhil", "Akshat"), Arrays.asList(" Singh", " Meherwal", " Garg"));
        List<String> v0 = Arrays.asList("Manjeet Singh", "Nikhil Meherwal", "Akshat Garg");
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<String> arg10 = Arrays.asList("Shaik", "Ayesha", "Sanya");
        List<String> arg11 = Arrays.asList(" Dawood", " Begum", " Singh");
        List<String> x1 = ConcatenateStrings.concatenateStrings(Arrays.asList("Shaik", "Ayesha", "Sanya"), Arrays.asList(" Dawood", " Begum", " Singh"));
        List<String> v1 = Arrays.asList("Shaik Dawood", "Ayesha Begum", "Sanya Singh");
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<String> arg20 = Arrays.asList("Harpreet", "Priyanka", "Muskan");
        List<String> arg21 = Arrays.asList("Kour", " Agarwal", "Sethi");
        List<String> x2 = ConcatenateStrings.concatenateStrings(Arrays.asList("Harpreet", "Priyanka", "Muskan"), Arrays.asList("Kour", " Agarwal", "Sethi"));
        List<String> v2 = Arrays.asList("HarpreetKour", "Priyanka Agarwal", "MuskanSethi");
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
