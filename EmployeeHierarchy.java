import java.util.*;

public class EmployeeHierarchy {
    public static void main(String[] args) {
        String[][] arr = {
            {"A", "C"}, {"B", "C"}, {"C", "F"},
            {"D", "E"}, {"E", "F"}, {"F", "F"}
        };

        Map<String, Integer> result = getEmployeeCounts(arr);

        result.entrySet().stream()
              .sorted(Map.Entry.comparingByKey())
              .forEach(entry -> System.out.println(entry.getKey() + " manages " + entry.getValue() + " employees"));
    }

    public static Map<String, Integer> getEmployeeCounts(String[][] arr) {
        Map<String, List<String>> managerToReports = new HashMap<>();
        Set<String> allEmployees = new HashSet<>();
        Set<String> managers = new HashSet<>();

        for (String[] relation : arr) {
            String employee = relation[0];
            String manager = relation[1];

            allEmployees.add(employee);
            allEmployees.add(manager);

            if (!employee.equals(manager)) {
                managerToReports.computeIfAbsent(manager, k -> new ArrayList<>()).add(employee);
                managers.add(manager);
            }
        }

        Map<String, Integer> finalEmployeeCounts = new HashMap<>();
        for (String emp : allEmployees) {
            finalEmployeeCounts.put(emp, countLeafEmployees(emp, managerToReports, managers));
        }

        return finalEmployeeCounts;
    }

    private static int countLeafEmployees(String manager, Map<String, List<String>> managerToReports, Set<String> managers) {
        int count = 0;
        for (String report : managerToReports.getOrDefault(manager, Collections.emptyList())) {
            if (managers.contains(report)) {
                count += countLeafEmployees(report, managerToReports, managers);
            } else {
                count++;
            }
        }
        return count;
    }
}
