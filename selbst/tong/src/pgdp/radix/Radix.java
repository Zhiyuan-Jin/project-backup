package pgdp.radix;

import java.util.ArrayList;
import java.util.List;

import pgdp.PinguLib;

import static pgdp.PinguLib.*;

public class Radix {

    public static void radixSort(StringList unsorted) {
        if (unsorted == null || unsorted.size() <= 1) {
            return;
        }

        int max = 0;
        for (String s : unsorted) {
            if (s.length() > max) {
                max = s.length();
            }
        }

        int bucketCount = 256;

        for (int pos = max - 1; pos >= 0; pos--) {

            List<List<String>> buckets = new ArrayList<>(bucketCount);
            for (int i = 0; i < bucketCount; i++) {
                buckets.add(new ArrayList<>());
            }

            for (String s : unsorted) {
                char c = charAt(s, pos);
                buckets.get((int) c).add(s);
            }

            unsorted.clear();
            for (List<String> bucket : buckets) {
                unsorted.addAll(bucket);
            }
        }
    }
}

    }
}
