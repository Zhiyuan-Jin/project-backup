package de.tum.in.ase.eist;

import org.easymock.*;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.extension.ExtendWith;

import java.time.LocalDate;

import static org.easymock.EasyMock.*;
import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(EasyMockExtension.class)
class DiscussionTest {
    @TestSubject
    Discussion discussion;
    @Mock
    Comment commentMock;
       @Mock
    Course courseMock;

    // TODO implement the tests
        @Test
        void testComment(){
    expect(commentMock.save()).andReturn(true);
    replay(commentMock);
    discussion.addComment(commentMock);
    assertEquals(1,discussion.getNumberOfComments());
    verify(commentMock);

        }
        @Test
    void testCommentIfSavingFails(){
            expect(commentMock.save()).andReturn(false);
            replay(commentMock);
            discussion.addComment(commentMock);
            assertEquals(0,discussion.getNumberOfComments());
            verify(commentMock);
        }

        @Test
    void testStartCourseDiscussion(){
           Student student=new Student("1"," 1", LocalDate.now(),"1","1");
            expect(courseMock.isDiscussionAllowed(student)).andReturn(true);
            replay(courseMock);
            assertTrue(discussion.startCourseDiscussion(courseMock,student,"1"));
            assertEquals(courseMock,discussion.getCourse());
            assertEquals("1",discussion.getTopic());
            verify(courseMock);
        }
}
