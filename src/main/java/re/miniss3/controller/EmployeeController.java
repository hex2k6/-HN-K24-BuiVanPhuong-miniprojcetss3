package re.miniss3.controller;

import re.miniss3.model.Employee;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.ArrayList;
import java.util.List;

@Controller
public class EmployeeController {

    @GetMapping("/employees")
    public String showEmployees(Model model) {
        List<Employee> employees = new ArrayList<>();
        employees.add(new Employee(1, "Nguyen Van A", "Dao tao", 12000));
        employees.add(new Employee(2, "Tran Thi B", "Dao tao", 8000));
        employees.add(new Employee(3, "Le Van C", "Dao tao", 9500));

        model.addAttribute("employeeList", employees);
        return "employee-list";
    }
}
