package EmployeeManagementSystem;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;


public class EmployeeData {

        public static List<Employee> getEmployes() {

            Employee l1 = new Employee(1, "John Doe", 25, "Male", "IT", 2018, 60000);

            Employee l2 =  new Employee(2, "Jane Smith", 30, "Female", "HR", 2016, 75000);
            Employee l3 =        new Employee(3, "Alice Johnson", 35, "Female", "Finance", 2015, 90000);
            Employee l4 =        new Employee(4, "Bob Brown", 40, "Male", "IT", 2010, 95000);
            Employee l5 =        new Employee(111, "Jiya Brein", 35, "Female", "HR", 2011, 25000.0);
            Employee l16 =        new Employee(266, "Sanvi Pandey", 26, "Female", "Product Development", 2015, 28900.0);
            Employee l7=       new Employee(211, "Jasna Kaur", 27, "Female", "Infrastructure", 2014, 15700.0);
            Employee l8 =        new Employee(200, "Jaden Dough", 38, "Male", "Security And Transport", 2015, 11000.5);
            Employee l9 =       new Employee(188, "Wang Liu", 31, "Male", "Product Development", 2015, 34500.0);
            Employee l10 =       new Employee(155, "Nima Roy", 27, "Female", "HR", 2013, 22700.0);
            Employee l11 =       new Employee(199, "Amelia Zoe", 27, "Female", "Sales And Marketing", 2016, 11500.0);

            Arrays.asList(l1,l2);

            return new ArrayList<>(Arrays.asList(
                    new Employee(1, "John Doe", 25, "Male", "IT", 2018, 60000),
                    new Employee(2, "Jane Smith", 30, "Female", "HR", 2016, 75000),
                    new Employee(3, "Alice Johnson", 35, "Female", "Finance", 2015, 90000),
                    new Employee(4, "Bob Brown", 40, "Male", "IT", 2010, 95000),
                    new Employee(111, "Jiya Brein", 35, "Female", "HR", 2011, 25000.0),
                    new Employee(266, "Sanvi Pandey", 26, "Female", "Product Development", 2015, 28900.0),
                    new Employee(211, "Jasna Kaur", 27, "Female", "Infrastructure", 2014, 15700.0),
                    new Employee(200, "Jaden Dough", 38, "Male", "Security And Transport", 2015, 11000.5),
                    new Employee(188, "Wang Liu", 31, "Male", "Product Development", 2015, 34500.0),
                    new Employee(155, "Nima Roy", 27, "Female", "HR", 2013, 22700.0),
                    new Employee(199, "Amelia Zoe", 27, "Female", "Sales And Marketing", 2016, 11500.0)
            ));
        }



    }


