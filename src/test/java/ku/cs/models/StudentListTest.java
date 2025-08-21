package ku.cs.models;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

class StudentListTest {
    StudentList sl;

    @BeforeEach
    void initial() {
        sl = new StudentList();
    }

    @Test
    @DisplayName("Add student to the list")
    void testAddNewStudent() {
        sl.addNewStudent("6710404XXX", "Some dude with a big brain", 100.00);

        Student firstStudent = sl.getStudents().getFirst();

        assertEquals(1, sl.getStudents().size());
        assertEquals("6710404XXX", firstStudent.getId());
        assertEquals(100.00, firstStudent.getScore());
        assertEquals("Some dude with a big brain", firstStudent.getName());
    }

    @Test
    void testGiveScoreToId() {
        sl.addNewStudent("6710405XXX", "Some dude with a small brain", 0.00);
        sl.giveScoreToId("6710405XXX", 10.00);

        Student updatedStudent = sl.getStudents().get(0);

        assertEquals(10.00, updatedStudent.getScore());
    }

    @Test
    void testViewGradeOfId() {
        sl.addNewStudent("6710405XXX", "Some dude with a small brain", 0.00);
        assertEquals("F", sl.getStudents().get(0).getGrade());
    }

    @Test
    void testFilterByName() {
        sl.addNewStudent("6710404XXX", "Some dude with a big brain", 100.00);
        assertEquals(1, sl.filterByName("Some dude").getStudents().size());
    }
}
