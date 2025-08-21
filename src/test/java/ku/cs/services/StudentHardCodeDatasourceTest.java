package ku.cs.services;

import ku.cs.models.StudentList;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class StudentHardCodeDatasourceTest {
    StudentList studentList ;

    @BeforeEach
    void initialize(){
         studentList =  new StudentHardCodeDatasource().readData() ;
    }

    @Test
    void testReadData(){
        assertEquals("6710404XXX",((studentList.getStudents()).getFirst()).getId());
        assertEquals("Some dude with a big brain",((studentList.getStudents()).getFirst()).getName());
    }
}