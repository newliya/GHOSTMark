import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class NthSuperUglyNumber {
public static int nthSuperUglyNumber(int _n, List<Integer> _primes) {
PriorityQueue<Integer> _pq = new PriorityQueue<>();
int _count;
_count = 1;
_pq.offer(1);
for (; _count < _n;) {
int _min;
_min = _pq.poll();
for (int _completedtime : _primes) {
int _next;
_next = _min * _completedtime;
if (_pq.contains(_next)) {
continue;
}
_pq.offer(_next);
}
++_count;
}
return _pq.poll();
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
        List<Integer> arg01 = Arrays.asList(2, 7, 13, 19);
        int x0 = NthSuperUglyNumber.nthSuperUglyNumber(12, Arrays.asList(2, 7, 13, 19));
        int v0 = 32;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 10;
        List<Integer> arg11 = Arrays.asList(2, 7, 13, 19);
        int x1 = NthSuperUglyNumber.nthSuperUglyNumber(10, Arrays.asList(2, 7, 13, 19));
        int v1 = 26;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 100;
        List<Integer> arg21 = Arrays.asList(2, 7, 13, 19);
        int x2 = NthSuperUglyNumber.nthSuperUglyNumber(100, Arrays.asList(2, 7, 13, 19));
        int v2 = 5408;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
