package com.example;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
class EmployeeServiceTest {
private final EmployeeService service = new EmployeeService();
@Test
void returnsGreeting() {
assertEquals("Hello, Naveen", service.greeting("Naveen"));
}
@Test
void rejectsBlankName() {
assertThrows(IllegalArgumentException.class,
() -> service.greeting(" "));
}
}
