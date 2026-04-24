import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class CheckPermutation {
public static Boolean checkPermutation(String str1, String str2) {
char[] chars1;
chars1 = str1.toCharArray();
char[] chars2;
chars2 = str2.toCharArray();
Arrays.sort(chars1);
Arrays.sort(chars2);
char[] tLSDHEDSSWITHAES128CBCSHA;
tLSDHEDSSWITHAES128CBCSHA = new char[chars1.length];
char[] perm2;
perm2 = new char[chars2.length];
for (int i = 0; i < chars1.length; ++i) {
for (int j = 0; j < chars2.length; ++j) {
if (chars1[i] == chars2[j]) {
tLSDHEDSSWITHAES128CBCSHA[i] = '*';
perm2[j] = '*';
} else {
tLSDHEDSSWITHAES128CBCSHA[i] = chars1[i];
perm2[j] = chars2[j];
}
}
}
return Arrays.equals(tLSDHEDSSWITHAES128CBCSHA, perm2);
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
        String arg00 = "abc";
        String arg01 = "cba";
        Boolean x0 = CheckPermutation.checkPermutation("abc", "cba");
        Boolean v0 = true;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        String arg10 = "test";
        String arg11 = "ttew";
        Boolean x1 = CheckPermutation.checkPermutation("test", "ttew");
        Boolean v1 = false;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        String arg20 = "xxyz";
        String arg21 = "yxzx";
        Boolean x2 = CheckPermutation.checkPermutation("xxyz", "yxzx");
        Boolean v2 = true;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
