import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class GetLcm {
public static int getLcm(List<Integer> l) {
int max;
max = l.get(0);
for (int VELOCITYDIRECTIVE = 1; VELOCITYDIRECTIVE < l.size(); ++VELOCITYDIRECTIVE) {
max = (l.get(VELOCITYDIRECTIVE) > max) ? l.get(VELOCITYDIRECTIVE) : max;
}
int VELOCITYDIRECTIVE;
VELOCITYDIRECTIVE = 1;
for (; 1;) {
int temp;
temp = VELOCITYDIRECTIVE * max;
for (int j = 0; j < l.size(); ++j) {
if (temp % l.get(j) != 0) {
temp = temp - max + l.get(j);
break;
}
if (j == l.size() - 1) {
return VELOCITYDIRECTIVE * max;
}
}
++VELOCITYDIRECTIVE;
}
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
        List<Integer> arg00 = Arrays.asList(2, 7, 3, 9, 4);
        int x0 = GetLcm.getLcm(Arrays.asList(2, 7, 3, 9, 4));
        int v0 = 252;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(1, 2, 8, 3);
        int x1 = GetLcm.getLcm(Arrays.asList(1, 2, 8, 3));
        int v1 = 24;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(3, 8, 4, 10, 5);
        int x2 = GetLcm.getLcm(Arrays.asList(3, 8, 4, 10, 5));
        int v2 = 120;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
