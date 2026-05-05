package EmployeeManagementSystem;

import EmployeeManagementSystem.Employee;
import EmployeeManagementSystem.EmployeeData;

import java.time.LocalDate;
import java.time.Period;
import java.util.*;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class EmpTest {
    public static void main(String[] args) {
//        Link u can follow for understanding streams better
//        https://medium.com/thefreshwrites/java-8-stream-api-interview-questions-and-answers-dd559ebffb35


//  INTERVIEW Questrions On Streams  Link
//        https://javaconceptoftheday.com/java-8-interview-sample-coding-questions/




//
//
////        Accessing empList from EmployeeData class
//
//        List<Employee> employees = EmployeeData.getEmployes();
//
//
//
//
//// Query 3.1 : How many male and female employees are there in the organization?
//
//        // Count the number of male employees
//        long maleCount = employees.stream()
//                .filter(e -> "Male".equalsIgnoreCase(e.getGender()))
//                .count();
//
//        // Count the number of female employees
//        long femaleCount = employees.stream()
//                .filter(e -> "Female".equalsIgnoreCase(e.getGender()))
//                .count();
//
//        // Print the results
//        System.out.println("Number of Male Employees: " + maleCount);
//        System.out.println("Number of Female Employees: " + femaleCount);
//
//                   //    (or)
//
//        Map<String, Long> noOfMaleAndFemaleEmployees=
//                employees.stream().collect(Collectors.groupingBy(Employee::getGender, Collectors.counting()));
//
//        System.out.println(noOfMaleAndFemaleEmployees);
//
//        System.out.println("*****************************************");
//
//
////        Query 3.2 : Print the name of all departments in the organization?
//
//        // Collect the names of all departments using a lambda expression
//        Set<String> departments = employees.stream()
//                .map(e -> e.getDepartment())
////           Using method ref .map(Employee::getDepartment)
//                .collect(Collectors.toSet());
//
//
//        // Print the names of all departments
//        System.out.println("Departments in the organization:");
//        departments.forEach(System.out::println);
//
//
//        System.out.println("*****************************************");
//
//
//
////        Query 3.3 : What is the average age of male and female employees?
//
//
//        // Calculate the average age of male employees
//        OptionalDouble averageMaleAge = employees.stream()
//                .filter(e -> "Male".equalsIgnoreCase(e.getGender()))
//                .mapToInt(Employee::getAge)
//                .average();
//
//
//        // Calculate the average age of female employees
//        OptionalDouble averageFemaleAge = employees.stream()
//                .filter(e -> "Female".equalsIgnoreCase(e.getGender()))
//                .mapToInt(Employee::getAge)
//                .average();
//
//        // Print the results
//        System.out.println("Average age of Male Employees: " + (averageMaleAge.isPresent() ? averageMaleAge.getAsDouble() : "No male employees"));
//        System.out.println("Average age of Female Employees: " + (averageFemaleAge.isPresent() ? averageFemaleAge.getAsDouble() : "No female employees"));
//
////                   or
//
//        Map<String, Double> avgAgeOfMaleAndFemaleEmployees=
//                employees.stream().collect(Collectors.groupingBy(Employee::getGender, Collectors.averagingInt(Employee::getAge)));
//
//        System.out.println(avgAgeOfMaleAndFemaleEmployees);
//
//
//        System.out.println("*****************************************");
//
//
//
////        Query 3.4 : Get the details of highest paid employee in the organization?
//
//
//        // Find the employee with the highest salary using reduce
//        Optional<Employee> highestSalaryEmployee = employees.stream()
//                .reduce((emp1, emp2) -> emp1.getSalary() > emp2.getSalary() ? emp1 : emp2);
//
//
//        System.out.println("Details Of Highest Paid Employee : ");
//
//        // Print all details of the employee with the highest salary
//        highestSalaryEmployee.ifPresent(emp -> {
//
//            System.out.println("ID : " + emp.getId());
//            System.out.println("Name : " + emp.getName());
//            System.out.println("Salary : " + emp.getSalary());
//            System.out.println("Salary : " + emp.getAge());
//            System.out.println("Salary : " + emp.getDepartment());
//            System.out.println("Salary : " + emp.getGender());
//            System.out.println("Salary : " + emp.getYearOfJoining());
//        });
//
//        // If u want to find the highest salary
//        OptionalDouble max = employees.stream().mapToDouble(Employee::getSalary).max();
//
//        // Print the highest salary if present
//        max.ifPresent(salary -> System.out.println("Highest salary: " + salary));
//
//        System.out.println("*****************************************");
//
//
//
////        Query 3.5 : Get the names of all employees who have joined after 2015?
//
////    List of employees who have joined after 2015
//        List<Employee> collect = employees.stream().filter(e -> e.getYearOfJoining() > 2015).collect(Collectors.toList());
//
//        collect.forEach(System.out::println);
////        or
//        collect.forEach(e ->System.out.println(e.getName()));
//
//        System.out.println("*****************************************");
//
//
//
//
////        Query 3.6 : Count the number of employees in each department?
//
//        // Count employees in each department
//        Map<String, Long> employeesByDepartment = employees.stream()
//                .collect(Collectors.groupingBy(Employee::getDepartment, Collectors.counting()));
//
//
////        in case of null values
////        Map<String, Long> employeesByDepartment1 = employees.stream()
////                .collect(Collectors.groupingBy(
////                        emp -> emp.getDepartment() == null ? "Unknown" : emp.getDepartment(),
////                        Collectors.counting()
////                ));
//
//
//
//
//        // Print the count of employees in each department
//        System.out.println("Number of employees in each department:");
//        employeesByDepartment.forEach((department, count) ->
//                System.out.println(department + " : " + count));
//                      // or
//        System.out.println(employeesByDepartment);
//
//
//        System.out.println("*****************************************");
//
//
//
//
//
//
//
////     Query 3.7 : What is the average salary of each department?
//
//
//        // Calculate average salary of each department using groupingBy and averagingDouble
//        Map<String, Double> departmentAverageSalary = employees.stream()
//                .collect(Collectors.groupingBy(
//                        Employee::getDepartment, // Key mapper: Department name
//                        Collectors.averagingDouble(Employee::getSalary) // Calculate average salary
//                ));
//
//        // Print the average salary of each department
//        System.out.println("Average salary of each department:");
//        departmentAverageSalary.forEach((department, avgSalary) ->
//                System.out.println(department + " : " + avgSalary));
//
//                System.out.println("*****************************************");
//
//
//
//
//
//
//
////   Query 3.8 : Get the details of youngest male employee in the product development department?
//
//
//        Optional<Employee> youngestMaleInProductDev = employees.stream()
//                .filter(emp -> emp.getGender().equalsIgnoreCase("Male"))
//                .filter(emp -> emp.getDepartment().equalsIgnoreCase("Product Development"))
//                .reduce((emp1, emp2) -> emp1.getAge() < emp2.getAge() ? emp1 : emp2);
////     using min()     .min((emp1, emp2) -> Integer.compare(emp1.getAge(), emp2.getAge()));
//
//        youngestMaleInProductDev.ifPresent(emp -> {
//            System.out.println("Details of the youngest male employee in Product Development:");
//            System.out.println("ID: " + emp.getId());
//            System.out.println("Name: " + emp.getName());
//            System.out.println("Age: " + emp.getAge());
//            System.out.println("Gender: " + emp.getGender());
//            System.out.println("Department: " + emp.getDepartment());
//            System.out.println("Year of Joining: " + emp.getYearOfJoining());
//            System.out.println("Salary: " + emp.getSalary());
//        });
//
//
//        System.out.println("*****************************************");
//
//
//
//
////     Query 3.9 : Who has the most working experience in the organization?
//
//
//        Optional<Employee> mostExperiencedEmployee = employees.stream()
//                        .reduce((emp1, emp2) -> emp1.getYearOfJoining() < emp2.getYearOfJoining() ? emp1 : emp2);
//
//        mostExperiencedEmployee.ifPresent(emp -> {
//            System.out.println("Employee with the most working experience:");
//            System.out.println(emp); // Assuming Employee class has a proper toString() method
//        });
//
//        System.out.println("*****************************************");
//
//
//
////        Query 3.10 : How many male and female employees are there in the sales and marketing team?
//
//        // Counting male and female employees in Sales and Marketing
//        Map<String, Long> genderCounts = employees.stream()
//                .filter(emp -> emp.getDepartment().equalsIgnoreCase("Sales and Marketing"))
//                .collect(Collectors.groupingBy(Employee::getGender, Collectors.counting()));
//
//
//        System.out.println("Number of male employees in Sales and Marketing: " + genderCounts.getOrDefault("Male", 0L));
//        System.out.println("Number of female employees in Sales and Marketing: " + genderCounts.getOrDefault("Female", 0L));
//
//        System.out.println("*****************************************");
//
//
//
//
//
////        Query 3.11 : What is the average salary of male and female employees?
//
//
//        Map<String, Double> genderCounts2 = employees.stream()
//                .collect(Collectors.groupingBy(Employee::getGender,  Collectors.averagingDouble(Employee::getSalary)));
//
//
//        System.out.println("Average salary of Men and Female");
//        genderCounts2.forEach((gender, avgSalary) ->
//                System.out.println(gender + " : " + avgSalary));
//
//        System.out.println("*****************************************");
//
//
//
//
////        Query 3.12 : List down the names of all employees in each department?
//
//
//        // Group employees by department and collect names into a list
//        Map<String, List<String>> employeesByDepartmnt = employees.stream()
//                .collect(Collectors.groupingBy(
//                        Employee::getDepartment,
//                        Collectors.mapping(Employee::getName, Collectors.toList())
//                ));
//
//        for (Map.Entry<String, List<String>> entry : employeesByDepartmnt.entrySet()) {
//            String department = entry.getKey();
//            List<String> names = entry.getValue();
//            System.out.println("Department: " + department);
//            names.forEach(name -> System.out.println("- " + name));
//            System.out.println(); // To separate departments
//
//            System.out.println("*****************************************");
//        }
//
////   Query 3.13 : What is the average salary and total salary of the whole organization?
//
////        Avg and total salary of employees
//
//            DoubleSummaryStatistics employeeSalaryStatistics = employees.stream()
//                    .collect(Collectors.summarizingDouble(Employee::getSalary));
//
//            System.out.println("Average Salary = "+employeeSalaryStatistics.getAverage());
//
//            System.out.println("Total Salary = "+employeeSalaryStatistics.getSum());
//
////        getCount(): Returns the count of the values.
////        getSum(): Returns the sum of the values.
////        getMin(): Returns the minimum value.
////        getMax(): Returns the maximum value.
////        getAverage(): Returns the average of the values.
//
//        System.out.println("*****************************************");
//
//
//
//
////        Query 3.14 : Separate the employees who are younger or equal to 25 years from those employees who are older than 25 years.
//
//
//        Stream<Employee> empLessThan25 = employees.stream().filter(i -> i.getAge() <= 25);
//        System.out.println("Employees whose age is less then 25");
//        empLessThan25.forEach(emp -> System.out.println(emp.getName()));
//
//
//
//        Stream<Employee> empgreaterThan25 = employees.stream().filter(i -> i.getAge() >= 25);
//
//        System.out.println("Employees whose age is greater then 25");
//
//        empgreaterThan25.forEach(emp -> System.out.println(emp.getName()));
//
//
//                              //or
//
//        Map<Boolean, List<Employee>> collect4 = employees.stream().collect(Collectors.partitioningBy(e -> e.getAge() >= 25));
//
//        System.out.println("******************************************");
//
//
//
//
////        Query 3.15 : Who is the oldest employee in the organization? What is his age and which department he belongs to?
//
//        Optional<Employee> oldestEmployee = employees.stream()
//                .max((emp1, emp2) -> Integer.compare(emp1.getAge(), emp2.getAge()));
//
//
//     //   Optional<Employee> oldestEmployee = employees.stream().reduce((emp1, emp2) -> emp1.getAge() > emp2.getAge() ? emp1 : emp2);
//
//        oldestEmployee.ifPresent(emp -> {
//            System.out.println("Oldest Employee:");
//            System.out.println("Name: " + emp.getName());
//            System.out.println("Age: " + emp.getAge());
//            System.out.println("Department: " + emp.getDepartment());
//        });
//
//
////        or
//
//        Optional<Employee> oldestEmployeeWrapper = employees.stream()
//                .max(Comparator.comparingInt(Employee::getAge));
//        Employee oldestEmploye = oldestEmployeeWrapper.get();
//
//        System.out.println("Name : "+oldestEmploye.getName());
//
//        System.out.println("Age : "+oldestEmploye.getAge());
//
//        System.out.println("Department : "+oldestEmploye.getDepartment());
//
//        System.out.println("******************************************");
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
////    question
////    convert first character of each word to Upper Case in the String  "welcome to java streams api"
//
//    String input = "welcome to java streams api";
//
//        String[] stringArray = input.split(" ");
//        Stream<String> stream = Arrays.stream(stringArray);
//        String collect1 = stream.map(e -> e.substring(0, 1).toUpperCase().concat(e.substring(1))).collect(Collectors.joining(" "));
//
//        System.out.println(collect1);
//
//
//        System.out.println("-----------------------------");
//
//
//
////        Sorting based on salary
//
//        employees.stream()
//                .sorted(Comparator.comparing(Employee::getSalary))
//                .forEach(e -> System.out.println(e));
//
//
////        peek() function in streams
//
////
////        public class Main {
////            public static void main(String[] args) {
////                final List<Integer> list = new ArrayList<>(Arrays.asList(1, 2, 3, 4, 5));
////
////                final List<Integer> ans = list.stream()
////                        .filter(value -> value % 2 == 0)
////                        .peek(value -> System.out.println("Filtered " + value))
////                        .map(value -> value * 10)
////                        .collect(Collectors.toList());
////
////                System.out.println(Arrays.toString(ans.toArray()));
////            }
////        }
////
////
////        Output:
////        Filtered 2
////        Filtered 4
////                [20, 40]
//
//
//
//        System.out.println("-----------------------------");
//
//
//        // flatMap function

//        When to Use flatMap()
//
//        Use when:
//
//        List<List<T>>
//        List<Arrays>
//        Nested collections
//        String → words
//        Words → characters

//        System.out.println("flatMap function");
//
//        List<Integer>  evens = Arrays.asList(2,4,6);
//        List<Integer>  odds = Arrays.asList(1,3,5);
//        List<Integer>  primes = Arrays.asList(1,3,5,7);
//
//        List<Integer> numbers = Stream.of(evens, odds, primes)
//                .flatMap(list -> list.stream())
//                .collect(Collectors.toList());
//
//        System.out.println(numbers);
//
//
//
//        System.out.println("-----------------------------");
//
//
//
////A Predicate is a functional interface that represents a function, which takes an Object and returns a boolean.
//        Predicate<Integer> isEven = n -> n % 2 == 0;
//
//        List<Integer> evenNumbers = numbers.stream()
//                .filter(isEven)   // filter uses Predicate here
//                .collect(Collectors.toList());

        System.out.println(evenNumbers);
//
//        System.out.println("-----------------------------");
//
//
////   find freq of each character in a string
//
//        String input1 = "characterfrequency";
//
//////        Stream<Character> characterStream = input1.chars().mapToObj(c -> (char) c).;
////        System.out.println(characterStream);
//        Map<Character, Long> frequencyMap = input1.chars()
//                .mapToObj(c -> (char) c)
//                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
//
//        frequencyMap.forEach((k, v) -> System.out.println("Character: " + k + ", Frequency: " + v));
//
//
//        System.out.println("-----------------------------");
//
//
////        Find freq of each element in a list
//
//        List<String> stationeryList = Arrays.asList(
//                "Pen", "Eraser", "Note Book", "Pen", "Pencil", "Stapler", "Note Book", "Pencil"
//        );
//
//        Map<String, Long> stationeryCountMap = stationeryList.stream()
//                .collect(Collectors.groupingBy(
//                        Function.identity(),      // Group by the element itself (e.g., "Pen", "Eraser") ..Function.identity(): This is a method reference that returns the element itself, making it the key in the map.
//                        Collectors.counting()     // Count the occurrences of each element
//                ));
//
//        System.out.println(stationeryCountMap);
//
//
//        System.out.println("-----------------------------");
//
////  How do you sort the given list of decimals in reverse order?
//
//        List<Double> decimalList = Arrays.asList(12.45, 23.58, 17.13, 42.89, 33.78, 71.85, 56.98, 21.12);
////   Assending
//        List<Double> collect3 = decimalList.stream().sorted().collect(Collectors.toList());
////   Decending
//        List<Double> collect2 = decimalList.stream().sorted(Comparator.reverseOrder()).collect(Collectors.toList());
//          System.out.println(collect3);
//
//        System.out.println("-----------------------------");
//
//
//
//        Given a list of strings, join the strings with ‘[‘ as prefix, ‘]’ as suffix and ‘,’ as delimiter?
//
//
//        List<String> listOfStrings = Arrays.asList("Facebook", "Twitter", "YouTube", "WhatsApp", "LinkedIn");
//
//        String joinedString = listOfStrings.stream().collect(Collectors.joining(", ", "[", "]"));
//
//        System.out.println(joinedString);
//
//
//        System.out.println("-----------------------------");
//
//// Given a list of integers, find maximum and minimum of those numbers?
//
//
//        List<Integer> listOfIntegers = Arrays.asList(45, 12, 56, 15, 24, 75, 31, 89);
//
//        int max1 = listOfIntegers.stream()
//                .max((a, b) -> a - b)
//                .get();
//
////        1st approach
//
//        Integer mV = listOfIntegers.stream().max((x1,x2)->x2.compareTo(x1)).get();
//        System.out.println("Maximum value: " + mV);
//        Integer miV = listOfIntegers.stream().min((x1, x2) -> x1 > x2 ? x2 : x1).get();
//        System.out.println("Maximum value: " + miV);
//
////        2nd ApproaACH
//
//        IntSummaryStatistics intSummaryStatistics = listOfIntegers.stream()
//                .mapToInt(Integer::intValue)
//                .summaryStatistics();
//        // Get the maximum value
//        int maxVal = intSummaryStatistics.getMax();
//
//        // Get the minimum value
//        int minVal = intSummaryStatistics.getMin();
//
//        // Print the results
//        System.out.println("Maximum value: " + maxVal);
//        System.out.println("Minimum value: " + minVal);
//
//
////  3rd Approach
//
//        // Finding the maximum value using reduce
////        Optional<Integer> max = numbers.stream()
////                .reduce(Integer::max);
////
////        // Finding the minimum value using reduce
////        Optional<Integer> min = numbers.stream()
////                .reduce(Integer::min);
////
////        // Print the results
////        max.ifPresent(value -> System.out.println("Maximum value: " + value));
////        min.ifPresent(value -> System.out.println("Minimum value: " + value));
//
//
//
//// 4th Approach
//
////        Custom Comparators: The lambda (x1, x2) -> x2.compareTo(x1), (x1, x2) -> x1.compareTo(x2)
////        Built-in Comparators: Comparator.reverseOrder(), Comparator.naturalOrder()
//
//        Integer x = listOfIntegers.stream().max(Comparator.naturalOrder()).get();
//        Integer y = listOfIntegers.stream().min(Comparator.naturalOrder()).get();
//
//        System.out.println("Maximum value: " + x);
//        System.out.println("Minimum value: " + y);
//
//        System.out.println("-----------------------------");
//
//
////        How do you merge two unsorted arrays into single sorted array using Java 8 streams?
//
//
//        int[] array1 = {5, 2, 9, 1};
//        int[] array2 = {8, 3, 7, 6};
//
//        // Merge and sort the arrays using streams
//        int[] mergedSortedArray = IntStream.concat(Arrays.stream(array1),Arrays.stream(array2))
//                .sorted()
//                .toArray();
//// if u need only unique elements then
//        int[] c = IntStream.concat(Arrays.stream(array1), Arrays.stream(array2)).sorted().distinct().toArray();
//
//        // Print the result
//        System.out.println(Arrays.toString(mergedSortedArray));
//
//
//        System.out.println("-----------------------------");
//
//
//
////        How do you get three maximum numbers and three minimum numbers from the given list of integers?
//
//
//        List<Integer> listOfIntegers1 = Arrays.asList(45, 12, 56, 15, 24, 75, 31, 89);
//
//        //3 minimum Numbers
//
//        System.out.println("-----------------");
//
//        System.out.println("Minimum 3 Numbers");
//
//        System.out.println("-----------------");
//
//        listOfIntegers1.stream().sorted().limit(3).forEach(System.out::println);
//
//        //3 Maximum Numbers
//
//        System.out.println("-----------------");
//
//        System.out.println("Maximum 3 Numbers");
//
//        System.out.println("-----------------");
//
//        listOfIntegers.stream().sorted(Comparator.reverseOrder()).limit(3).forEach(System.out::println);
//
//
//        System.out.println("-------------------------------");
//
//
////Java 8 program to check if two strings are anagrams or not?
//
//        String s1 = "RaceCar";
//        String s2 = "CarRace";
//
//        s1 = Stream.of(s1.split("")).map(String::toUpperCase).sorted().collect(Collectors.joining());
//
//        s2 = Stream.of(s2.split("")).map(String::toUpperCase).sorted().collect(Collectors.joining());
//
//        if (s1.equals(s2))
//        {
//            System.out.println("Two strings are anagrams");
//        }
//        else
//        {
//            System.out.println("Two strings are not anagrams");
//        }
//
//
//        System.out.println("--------------------------------------------");
//
//
////        Find sum of all digits of a number in Java 8?
//
//        int i = 15623;
//
//        Integer sumOfDigits = Stream.of(String.valueOf(i).split("")).collect(Collectors.summingInt(Integer::parseInt));
//
//        System.out.println(sumOfDigits);
//
//        // 2nd approach
//        int sum = Arrays.stream(String.valueOf(i).split(""))   // Stream<String> of digits
//                .mapToInt(Integer::parseInt)           // Convert to int
//                .sum();
//
//        //3rd approach
//        int sum2 = String.valueOf(i)
//                .chars()
//                .map(ch -> ch - '0')
//                .sum();
//
//        System.out.println("--------------------------------------------");
//
//
////Find second largest number in an integer array?
//
//        List<Integer> listOfIntegers2 = Arrays.asList(45, 12, 56, 15, 24, 75, 31, 89);
//
//        Integer secondLargestNumber = listOfIntegers2.stream().sorted(Comparator.reverseOrder()).skip(1).findFirst().get();
//
//        System.out.println(secondLargestNumber);
//
//
//        System.out.println("--------------------------------------------");
//
//
////        Given a list of strings, sort them according to increasing order of their length?
//
//        List<String> l1 = Arrays.asList("Java", "Python", "C#", "HTML", "Kotlin", "C++", "COBOL", "C");
//
//        l1.stream().sorted(Comparator.comparingInt(String::length)).forEach(System.out::println);
//
//        // alternate way
//        List<String> sortedList = l1.stream()
//                .sorted((s11, s12) -> Integer.compare(s11.length(), s12.length()))
//                // .sorted((s11,s22)->s11.length() - s22.length())
//                .collect(Collectors.toList());
//
//
//// Sort strings by length in descending order
//        List<String> sortedStrings = l1.stream()
//                .sorted(Comparator.comparingInt(String::length).reversed())
//                .collect(Collectors.toList());
//        System.out.println(sortedStrings);
//
//
//        System.out.println("--------------------------------------------");
//
//        //Given an integer array, find sum and average of all elements?
//        Integer [] a = new Integer[] {45, 12, 56, 15, 24, 75, 31, 89};
//        IntSummaryStatistics intSummaryStatistics1 = Stream.of(a).mapToInt(Integer::intValue).summaryStatistics();
//      //After applying mapToInt(Integer::intValue), you now have an IntStream that contains the primitive int values .
//        System.out.println(intSummaryStatistics1.getSum());
//
//        IntSummaryStatistics stats1 = Arrays.stream(a)
//                .collect(Collectors.summarizingInt(Integer::intValue));
//
//        System.out.println("Sum: " + stats1.getSum());
//        System.out.println("Average: " + stats1.getAverage());
//
//        //but in case int array
//        int[] nums = {5, 10, 15, 20, 25};
//
//        // Using IntSummaryStatistics to get sum and average
//        IntSummaryStatistics stats = Arrays.stream(nums).summaryStatistics();
//
//        // Getting sum and average
//        long sum1 = stats.getSum();
//        double average = stats.getAverage();
//
//        // Print the results
//        System.out.println("Sum: " + sum1);
//        System.out.println("Average: " + average);
//
//
//
////        Stream.of(): Can create a stream from individual elements or an array.
////        Arrays.stream(): Only creates a stream from an array.
//
//
////        How do you find common elements between two arrays?
//
//        System.out.println("--------------------------------------------");
//
//        List<Integer> list1 = Arrays.asList(71, 21, 34, 89, 56, 28);
//
//        List<Integer> list2 = Arrays.asList(12, 56, 17, 21, 94, 34);
//
//        list1.stream().filter(list2::contains).forEach(System.out::println);
//
//             //or
//        List<Integer> commonElements = list1.stream()
//                .flatMap(n -> list2.stream()
//                        .filter(n::equals))
//                .distinct()
//                .collect(Collectors.toList());
//
//        System.out.println("--------------------------------------------");
//
//
//
////Reverse each word of a string using Java 8 streams?
//
//        String str = "Java Concept Of The Day";
//
//        String reversedStr = Arrays.stream(str.split(" "))
//                .map(word -> new StringBuffer(word).reverse())
//                .collect(Collectors.joining(" "));
//
//        System.out.println(reversedStr);
//
//        System.out.println("--------------------------------------------");
//
//
////How do you find sum of first 10 natural numbers?
//
//        int sum11 = IntStream.range(1, 11).sum();
//        System.out.println(sum11);
//
//        Stream.iterate(1,l -> l+1).limit(10).reduce(0,(c1,d1)->c1+d1);
//
//        System.out.println("--------------------------------------------");
//
//
//
//        int[] array = new int[] {5, 1, 7, 3, 9, 6};
//        // Reverse the array using streams
//        int[] reversedAry = IntStream.range(0, array.length)    // Step 1: Create a stream of indices
//                .map(index -> array[array.length - 1 - index])  // Step 2: Map each index to the corresponding element in reverse order
//                .toArray();              // Step 3: Collect to int[]
//
//
//
//        // Print the reversed array
//        System.out.println(Arrays.toString(reversedAry));
//
//        System.out.println("--------------------------------------------");
//
//
//
////Print first 10 even numbers
//
//        IntStream.rangeClosed(1, 10).map(j -> j * 2).forEach(System.out::println);
//        Stream.iterate(2, n -> n + 2) // start from 2, keep adding 2
//                .limit(10)
//                .forEach(System.out::println);
//        System.out.println("--------------------------------------------");
//
//
////How do you find the most repeated element in an array?
//
//        List<String> listOfStrings1 = Arrays.asList("Pen", "Eraser", "Note Book", "Pen", "Pencil", "Pen", "Note Book", "Pencil");
//
//        Map<String, Long> elementCountMap = listOfStrings1.stream()
//                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
//
//        Map.Entry<String, Long> mostFrequentElement = elementCountMap.entrySet().stream().max(Map.Entry.comparingByValue()).get();
//
//        System.out.println("Most Frequent Element : "+mostFrequentElement.getKey());
//
//        System.out.println("Count : "+mostFrequentElement.getValue());
//
//
//        System.out.println("--------------------------------------------");
//
//        //Palindrome program using Java 8 streams
//
//        String s3 = "ROTATOR";
//        // Reverse the string using IntStream
//        String reversed = IntStream.range(0, s3.length())
//                .map(n -> s3.length() - 1 - n)
//                .mapToObj(s3::charAt)
//                .map(String::valueOf)
//                .collect(Collectors.joining());
//
//        System.out.println(reversed); // Output: ROTATOR
//
//
////        alternate approach
//
//        String reversed2 = IntStream.range(0, s3.length())
//                .map(l -> s3.length() - 1 - l)  // Map index to the reverse index
//                .mapToObj(l -> String.valueOf(s3.charAt(l)))  // Convert character at index l to String
//                .collect(Collectors.joining());  // Collect characters into a single string
//
//        boolean isPalindrome = IntStream.range(0, s3.length() / 2)
//                .allMatch(i1 -> s3.charAt(i1) == s3.charAt(s3.length() - i1 - 1));
//
//        System.out.println(s3 + " is palindrome? " + isPalindrome);
//
//
//        boolean isPalindrome2 = s3.equals(
//                new StringBuffer(s3).reverse().toString()
//        );
//
//        System.out.println(s3 + " is palindrome? " + isPalindrome2);
//
//
//
//
//        System.out.println("--------------------------------------------");
//
//
//        // Given a list of strings, find out those strings which start with a number?
//
//        List<String> listOfS = Arrays.asList("One", "2wo", "3hree", "Four", "5ive", "Six");
//
//        listOfS.stream().filter(element -> Character.isDigit(element.charAt(0))).forEach(System.out::println);
//
//
//        System.out.println("--------------------------------------------");
//
//
////        How do you extract duplicate elements from an array?
//        List<Integer> list = Arrays.asList(111, 222, 333, 111, 555, 333, 777, 222);
//
//        // Extract duplicates
//        Set<Integer> duplicates = list.stream()
//                .collect(Collectors.groupingBy(i1 -> i1, Collectors.counting())) // Group by element and count occurrences
//                .entrySet().stream() // Convert map entries to stream
//                .filter(entry -> entry.getValue() > 1) // Filter entries where count is greater than 1
//                .map(Map.Entry::getKey) // Extract the key (element)
//                .collect(Collectors.toSet()); // Collect results to a Set
//
//        //or
//
//        Set<Integer> uniqueElements = new HashSet<>();
//        Set<Integer> duplicateElements = listOfIntegers.stream().filter(i2 -> ! uniqueElements.add(i2)).collect(Collectors.toSet());
//
//        // Print the result
//        System.out.println(duplicates);
//
//
//        System.out.println("--------------------------------------------");
//
//
////Print duplicate characters in a string?
//
//
//        String inputString = "Java Concept Of The Day".replaceAll("\\s+", "").toLowerCase();
//
//        Set<String> uniqueChars = new HashSet<>();
//
//        Set<String> duplicateChars =
//                Arrays.stream(inputString.split(""))
//                        .filter(ch -> ! uniqueChars.add(ch))
//                        .collect(Collectors.toSet());
//
//        System.out.println(duplicateChars);
//
//
//        System.out.println("--------------------------------------------");
//
//
////Find first non-repeated character in a string?
//
//
//        String inptStr = "Java Concept Of The Day".replaceAll("\\s+", "").toLowerCase();
//
//        Map<String, Long> charCountMap =
//                Arrays.stream(inptStr.split(""))
//                        .collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()));
//
//        String firstNonRepeatedChar = charCountMap.entrySet()
//                .stream()
//                .filter(entry -> entry.getValue() == 1)
//                .map(entry -> entry.getKey())
//                .findFirst()
//                .get();
//
//        System.out.println(firstNonRepeatedChar);
//
//        System.out.println("--------------------------------------------");
//
////Fibonacci series
//
//
//        Stream.iterate(new int[]{0, 1}, fib -> new int[]{fib[1], fib[0] + fib[1]})
//                .limit(10)  // Limit to the first 10 Fibonacci numbers
//                .map(fib -> fib[0])  // Extract the first element of each pair
//                .forEach(System.out::println);  // Print each Fibonacci number
//
//        System.out.println("--------------------------------------------");
//
//
//        //First 10 odd numbers
//
//
//        Stream.iterate(new int[] {1, 3}, f -> new int[] {f[1], f[1]+2})
//                .limit(10)
//                .map(f -> f[0])
//                .forEach(i4 -> System.out.print(i4+" "));
//
//        //or
//
//        List<Integer> first10OddNumbers =
//                Stream.iterate(1, n -> n + 2)   // Start from 1 and keep adding 2 to get the next odd number
//                        .limit(10)               // Limit the stream to the first 10 elements
//                        .collect(Collectors.toList());  // Collect the results into a list
//
//        System.out.println(first10OddNumbers);
//
//        //or
//
//        List<Integer> first10OddNumber =
//                IntStream.range(0, 10)         // Generate a range of integers from 0 to 9
//                        .map(n -> 2 * n + 1)  // Transform each integer into its corresponding odd number
//                        .boxed()              // Convert each int to Integer (to collect into a List)
//                        .collect(Collectors.toList());  // Collect the results into a list
//
//        System.out.println(first10OddNumber);
//
//
//        System.out.println("--------------------------------------------");
//
//
////How do you get last element of an array?
//
//        List<String> listOfStrings2 = Arrays.asList("One", "Two", "Three", "Four", "Five", "Six");
//
//        String lastElement2 = listOfStrings2.stream().skip(listOfStrings2.size()-1).findFirst().get();
//
//        System.out.println(lastElement2);
//
//        //or
//
//        String ls = listOfStrings2.stream()
//                .reduce((first, second) -> second).get();
//        System.out.println(ls);
//
//        System.out.println("--------------------------------------------");
//
//
//        //Find the age of a person in years if the birthday has given?
//
//        // Example birthday
//        String birthdayString = "1990-08-15";  // YYYY-MM-DD format
//
//        // Convert the birthday string to LocalDate
//        LocalDate birthday = LocalDate.parse(birthdayString);
//
//        // Get the current date
//        LocalDate today = LocalDate.now();
//
//        int age = Period.between(birthday, today).getYears();
//        System.out.println(age);





//        Convert the first character of each word to Upper Case in the String "welcome to java streams api".
        String s =  "welcome to java streams api";
        String collect = Arrays.stream(s.split(" ")).map(e -> String.valueOf(e.charAt(0)).toUpperCase() + e.substring(1, e.length())).collect(Collectors.joining());

        System.out.println(collect);

    }
}

/*





//    reduce method example

//    import java.util.List;
//import java.util.Optional;
//
//public class ReduceExample {
//    public static void main(String[] args) {
//        List<Integer> numbers = List.of(1, 2, 3, 4, 5);
//
//        // Compute the sum of all numbers
//        int sum = numbers.stream()
//                .reduce(0, (a, b) -> a + b);
//
//        System.out.println(sum); // Output: 15
//
//        // Using Optional for reduction
//        Optional<Integer> max = numbers.stream()
//                .reduce((a, b) -> a > b ? a : b);
//
//        max.ifPresent(System.out::println); // Output: 5
//    }
//}


  /*
//Iterate method

        Stream.iterate(0,element -> element+1)
        .filter(i -> i%2 == 0).limit(10);
       */