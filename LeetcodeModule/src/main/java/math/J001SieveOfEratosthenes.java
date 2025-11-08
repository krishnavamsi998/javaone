package math;

import java.util.ArrayList;
import java.util.Arrays;


/*
https://www.geeksforgeeks.org/problems/sieve-of-eratosthenes5242/1?itm_source=geeksforgeeks&itm_medium=article&itm_campaign=practice_card

1. why start from p*p in the inner for loop.
ans: consider we are iterating like 1p, 2p, 3p ...pp... kp where kp <= n
consider every number from 1p to (p-1)p => xp where  1 <= x <= (p-1)
now x will have prime factors consisting of only those primes which occur before p
so, any xp can be represented as (a^i)(b^j)(c^k)... where a,b,c... are primes before p
Now, when we are iterating the loop for a/b/c... for marking multiples of them as false,
we have also marked (a^i)(b^j)(c^k)...p, since we can factor out a resulting in
(a)(a^(i-1))(b^j)(c^k)...p = a.k where k is a composite number

time complexity: N*log(log(n))
 */
public class J001SieveOfEratosthenes {

    public class Solution {
        static ArrayList<Integer> sieveOfEratosthenes(int n) {
            boolean[] arr = new boolean[n + 1];
            Arrays.fill(arr, true);
            for(int p = 2; p*p<=n; p++) {
                if(arr[p] == true) {
                    for(int j = p*p; j<=n; j+=p) {
                        arr[j] = false;
                    }
                }
            }

            ArrayList<Integer> answer = new ArrayList<>();
            for(int i = 2; i<=n; i++) if(arr[i] == true)answer.add(i);
            return answer;
        }
    }
}
