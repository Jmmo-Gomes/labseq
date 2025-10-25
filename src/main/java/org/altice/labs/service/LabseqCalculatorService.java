package org.altice.labs.service;

import jakarta.enterprise.context.ApplicationScoped;
import java.math.BigInteger;
import java.util.HashMap;
import java.util.Map;

@ApplicationScoped
public class LabseqCalculatorService {

    private final Map<Integer, BigInteger> cache = new HashMap<>();

    public LabseqCalculatorService() {
        cache.put(0, BigInteger.ZERO);
        cache.put(1, BigInteger.ONE);
        cache.put(2, BigInteger.ZERO);
        cache.put(3, BigInteger.ONE);
    }


    public String getLabSeq(int n) {
        BigInteger result = computeLabSeq(n);
        return convertToString(result);
    }

    private String convertToString(BigInteger number) {
        return number.toString();
    }

    private BigInteger computeLabSeq(int n) {
        switch (n) {
            case 0:
                return cache.get(0);
            case 1:
                return cache.get(1);
            case 2:
                return cache.get(2);
            case 3:
                return cache.get(3);
            default:
                return calculateLabSeq(n);
        }
    }

    private BigInteger calculateLabSeq(int n) {
        synchronized (cache) {
            BigInteger hit = cache.get(n);
            if (hit != null) {
                return hit;
            }

            int m = 3;
            while (cache.containsKey(m + 1)) {
                m++;
            }

            int j = Math.max(4, m + 1);

            while (j <= n) {
                BigInteger w0 = cache.get(j - 4);
                BigInteger w1 = cache.get(j - 3);
                BigInteger w2 = cache.get(j - 2);
                BigInteger w3 = cache.get(j - 1);

                if (w0 == null || w1 == null || w2 == null || w3 == null) {
                    j--;
                    if (j < 4) {
                        j = 4;
                    }
                    continue;
                }

                BigInteger a = w0.add(w1);
                cache.put(j, a);
                if (j == n) return a;

                BigInteger b = w1.add(w2);
                cache.put(j + 1, b);
                if (j + 1 == n) return b;

                BigInteger c = w2.add(w3);
                cache.put(j + 2, c);
                if (j + 2 == n) return c;

                BigInteger d = w3.add(a);
                cache.put(j + 3, d);
                if (j + 3 == n) return d;

                j += 4;
            }

            return cache.get(n);
        }
    }
}