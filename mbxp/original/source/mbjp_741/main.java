import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class AllCharactersSame {
public static Boolean allCharactersSame(String FILECACHEDURATION) {
char[] SChars;
SChars = FILECACHEDURATION.toCharArray();
int Length;
Length = SChars.length;
for (int I = 0; I < Length; ++I) {
if (Character.isUpperCase(SChars[I])) {
SChars[I] = Character.toLowerCase(SChars[I]);
}
}
for (int I = 0; I < Length; ++I) {
if (SChars[I] != SChars[Length - 1 - I]) {
return false;
}
}
return true;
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
        String arg00 = "python";
        Boolean x0 = AllCharactersSame.allCharactersSame("python");
        Boolean v0 = false;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        String arg10 = "aaa";
        Boolean x1 = AllCharactersSame.allCharactersSame("aaa");
        Boolean v1 = true;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        String arg20 = "data";
        Boolean x2 = AllCharactersSame.allCharactersSame("data");
        Boolean v2 = false;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
