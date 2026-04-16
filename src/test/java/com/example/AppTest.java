package test.java.com.example;
import com.example.Car; 

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class AppTest {

    @Test
    public void testInheritance() {
        Car car = new Car();
        assertEquals("Car started", car.start());
    }
}