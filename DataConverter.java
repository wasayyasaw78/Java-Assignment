import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.dataformat.yaml.YAMLMapper;
import java.util.Arrays;
import java.util.List;

public class DataConverter {

    // Employee class structure
    public static class Employee {
        public String name;
        public String department;
        public int annual_salary;
        public String start_date;
        public List<String> skills;

        public Employee(String name, String department, int annual_salary, String start_date, List<String> skills) {
            this.name = name;
            this.department = department;
            this.annual_salary = annual_salary;
            this.start_date = start_date;
            this.skills = skills;
        }
    }

    public static void main(String[] args) {
        try {
            // Sample Data create karna
            Employee john = new Employee("John Smith", "IT", 75000, "2020-01-15", Arrays.asList("Java", "Python", "SQL"));
            Employee sarah = new Employee("Sarah Johnson", "HR", 65000, "2019-03-01", Arrays.asList("Recruitment", "Training", "Java"));
            List<Employee> employees = Arrays.asList(john, sarah);

            // 1. JSON convert karna
            ObjectMapper jsonMapper = new ObjectMapper();
            String jsonOutput = jsonMapper.writerWithDefaultPrettyPrinter().writeValueAsString(employees);
            System.out.println("--- JSON Output ---");
            System.out.println(jsonOutput);

            // 2. YAML convert karna
            YAMLMapper yamlMapper = new YAMLMapper();
            String yamlOutput = yamlMapper.writeValueAsString(employees);
            System.out.println("\n--- YAML Output ---");
            System.out.println(yamlOutput);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
