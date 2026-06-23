package de.tum.in.ase.eist;

import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.*;

import java.net.MalformedURLException;
import java.net.URL;

class OnlineCourseTest {

    // TODO 3: Test setOnlineCourseUrl() - implement testSetOnlineCourseUrlWithValidUrl() (sets a valid URL and asserts getUrl() returns it) and testSetOnlineCourseUrlWithInvalidUrl() (asserts setUrl(...) throws MalformedURLException for an invalid string)
    @Test
    void testSetOnlineCourseUrlWithValidUrl() throws MalformedURLException {
        OnlineCourse onlineCourse = new OnlineCourse("title");
        String urlString="http://web";
        onlineCourse.setUrl(urlString);
        URL expected=new URL(urlString);
        assertEquals(expected,onlineCourse.getUrl());


    }
    @Test
    void testSetOnlineCourseUrlWithInvalidUrl(){
        OnlineCourse onlineCourse = new OnlineCourse("title");
        String urlString="web";
       assertThrows(MalformedURLException.class,()->{onlineCourse.setUrl(urlString);});
    }
}
