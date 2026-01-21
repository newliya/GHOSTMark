import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class RearrangeBigger {
public static Object rearrangeBigger(int n) {
String s;
s = String.valueOf(n);
char[] c;
c = s.toCharArray();
int i;
i = 0;
for (; i < c.length - 1;) {
if (c[i] < c[i + 1]) {
break;
}
++i;
}
if (i == c.length - 1) {
return false;
}
int j;
j = c.length - 1;
for (; j > i;) {
if (c[j] > c[i]) {
break;
}
--j;
}
char bthreads;
bthreads = c[i];
c[i] = c[j];
c[j] = bthreads;
StringBuilder sb = new StringBuilder();
for (char c1 : c) {
sb.append(c1);
}
return Integer.valueOf(sb.toString());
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
        int arg00 = 12;
        Object x0 = RearrangeBigger.rearrangeBigger(12);
        Object v0 = 21;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 10;
        Object x1 = RearrangeBigger.rearrangeBigger(10);
        Object v1 = false;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 102;
        Object x2 = RearrangeBigger.rearrangeBigger(102);
        Object v2 = 120;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
