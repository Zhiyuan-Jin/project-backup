package de.tum.in.ase.eist;

import java.util.List;

public class BinarySearch implements SearchStrategy {

    public int performSearch(List<Chapter> chapterList, String name) {
        return binarySearch(chapterList,name);
    }

    private int binarySearch(List<Chapter> chapterList, String name) {
        int mid = chapterList.size() / 2;
        int top = 0;
        int end = chapterList.size() - 1;
        while (top <= end) {
            if (chapterList.get(mid).getName().equals(name)) {
                return chapterList.get(mid).getPageNumber();

            } else if (name.compareTo(chapterList.get(mid).getName()) < 0)
                end = mid - 1;

            else {
                top = mid + 1;
            }
            mid = (top + end) / 2;

        }
        return -1;
    }
}
