package de.tum.in.ase.eist;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class BookTest {

    // TODO 1: Test getTitle() - implement testGetTitle() to verify getTitle() returns the correct title
    @Test
    void testGetTitle() {
        Book book = new Book("book", "a", new String[]{"1"});
        assertEquals("book", book.getTitle());
    }

    // TODO 2: Test getAuthor() - implement testGetAuthor() to verify getAuthor() returns the correct author
    @Test
    void testGetAuthor() {
        Book book = new Book("book", "a", new String[]{"1"});
        assertEquals("a", book.getAuthor());
    }

    // TODO 3: Test getPageCount() when there are no pages - implement testNoPages() to verify getPageCount() returns 0 for an empty pages array
    @Test
    void testNoPages() {
        Book book = new Book("book", "a", new String[]{});
        assertEquals(0, book.getPageCount());
    }

    // TODO 4: Test getPageCount() when there are three pages - implement testThreePages() to verify getPageCount() returns 3 for an array with three pages
    @Test
    void testThreePages() {
        Book book = new Book("book", "a", new String[]{"1", "2", "3"});
        assertEquals(3, book.getPageCount());
    }
}



