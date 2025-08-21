package ku.cs.models;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class StudentTest {
    Student s ;

    @Test
    void testAddScore(){
       s.addScore(69);
       assertEquals(69,s.getScore());
    }

//    @BeforeAll once
//    static void init() {
//
//    }

    @BeforeEach
    void setup() {
        s = new Student("6710404912","Test") ;
    }

    @Test
    @DisplayName("addScore 69 test")
    void testCalculateGrade(){
        s.addScore(69);
        assertEquals("C",s.getGrade());
    }

    @Test
    void testChangeName(){
        s.changeName("Test1") ;
        assertEquals("Test1",s.getName());
    }

    // HW = Test Student StudentList StudentHardcodeDatasource

}