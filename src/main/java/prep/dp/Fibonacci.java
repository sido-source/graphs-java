package prep.dp;

import java.util.HashMap;
import java.util.Map;

public class Fibonacci {


    static int fibonacci(int a) {

        if (a <= 0) return 0;
        if (a == 1) return 1;

        return fibonacci(a-1) + fibonacci(a-2);
    }

    static Map<Integer,Integer> map = new HashMap<>();
    static {
        map.put(0, 0);
        map.put(1, 1);
    }
    static int fibonacciMemo(int b) {

//        if ( b <= 0) return 0;
//        if ( b == 1) return 1;

        if(map.containsKey(b)) return map.get(b);


        int res = fibonacci(b-1) + fibonacci(b-2);
        map.put(b,res);

        return res;
    }

    public static void main(String[] args) {
        int res = fibonacci(3);
        System.out.println(res);

        res = fibonacciMemo(3);
        System.out.println(res);
    }
}
