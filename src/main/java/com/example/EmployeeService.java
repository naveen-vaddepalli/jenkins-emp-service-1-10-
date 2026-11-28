package com.example;
public class EmployeeService {
public String greeting(String name) {
if (name == null || name.isBlank()) {
throw new IllegalArgumentException("new change here hello mister");
}
return "Hello, " + name;
}
}
