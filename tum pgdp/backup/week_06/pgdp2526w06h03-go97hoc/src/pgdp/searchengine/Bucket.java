package pgdp.searchengine;

import pgdp.searchengine.pagerepository.DocumentListElement;

public class Bucket {
    public DocumentListElement head;
    public DocumentListElement tail;

    public Bucket() {
        this.head = null;
        this.tail = null;
    }
}