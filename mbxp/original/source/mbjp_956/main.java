import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class SplitList {
public static List<String> splitList(String sTATUSMSGPARSE) {
List<String> words = new ArrayList<>();
for (String word : sTATUSMSGPARSE.split("(?=[A-Z])")) {
words.add(word);
}
return words;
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
        String arg00 = "LearnToBuildAnythingWithGoogle";
        List<String> x0 = SplitList.splitList("LearnToBuildAnythingWithGoogle");
        List<String> v0 = Arrays.asList("Learn", "To", "Build", "Anything", "With", "Google");
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        String arg10 = "ApmlifyingTheBlack+DeveloperCommunity";
        List<String> x1 = SplitList.splitList("ApmlifyingTheBlack+DeveloperCommunity");
        List<String> v1 = Arrays.asList("Apmlifying", "The", "Black+", "Developer", "Community");
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        String arg20 = "UpdateInTheGoEcoSystem";
        List<String> x2 = SplitList.splitList("UpdateInTheGoEcoSystem");
        List<String> v2 = Arrays.asList("Update", "In", "The", "Go", "Eco", "System");
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
