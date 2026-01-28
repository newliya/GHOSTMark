import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class BinomialProbability {
public static Double binomialProbability(int _n, int _k, Double _p) {
double _sum;
_sum = 1;
for (int _type_serializer = 0; _type_serializer < _k; ++_type_serializer) {
_sum = _sum * (_n - _type_serializer) / (_type_serializer + 1);
}
return _sum * Math.pow(_p, _k) * Math.pow(1 - _p, _n - _k);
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
        int arg00 = 10;
        int arg01 = 5;
        Double arg02 = 0.3333333333333333;
        Double x0 = BinomialProbability.binomialProbability(10, 5, 0.3333333333333333);
        Double v0 = 0.13656454808718185;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 11;
        int arg11 = 6;
        Double arg12 = 0.5;
        Double x1 = BinomialProbability.binomialProbability(11, 6, 0.5);
        Double v1 = 0.2255859375;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 12;
        int arg21 = 7;
        Double arg22 = 0.6;
        Double x2 = BinomialProbability.binomialProbability(12, 7, 0.6);
        Double v2 = 0.227030335488;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
