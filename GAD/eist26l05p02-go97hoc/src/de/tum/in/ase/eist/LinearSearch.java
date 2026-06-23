package de.tum.in.ase.eist;

import java.util.List;

public class LinearSearch implements SearchStrategy {

    public int performSearch(List<Chapter> chapterList, String name) {
        return linearSearch(chapterList, name);
    }

    private int linearSearch(List<Chapter> chapterList, String name) {
        for (Chapter i : chapterList) {
            if (i.getName().equals(name)) {
                return i.getPageNumber();
            }
        }
        return -1;
    }
}
