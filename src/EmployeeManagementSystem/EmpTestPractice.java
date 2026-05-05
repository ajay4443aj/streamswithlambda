package EmployeeManagementSystem;

import java.util.*;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class EmpTestPractice {
    public static void main(String[] args) {

//        Link u can follow for understanding streams better
//        https://medium.com/thefreshwrites/java-8-stream-api-interview-questions-and-answers-dd559ebffb35


//  INTERVIEW Questrions On Streams  Link
//        https://javaconceptoftheday.com/java-8-interview-sample-coding-questions/






//        Accessing empList from EmployeeData class

        List<Employee> employees = EmployeeData.getEmployees();




// Query 3.1 : How many male and female employees are there in the organization?

        // Count the number of male employees

        Map<String, Long> maleAndFemaleCount = employees.stream().collect(Collectors.groupingBy(Employee::getGender, Collectors.counting()));

        maleAndFemaleCount.forEach((gender,count) -> System.out.println(gender+": "+count));


        System.out.println("********************************************************************************");



//        Query 3.2 : Print the name of all departments in the organization?

        List<String> departments = employees.stream().map(Employee::getDepartment).collect(Collectors.toList());

        departments.forEach(d->System.out.println(d));

        System.out.println("********************************************************************************");

//        Query 3.3 : What is the average age of male and female employees?


        Map<String, Double> empAvgAges = employees.stream().collect(Collectors.groupingBy(Employee::getGender, Collectors.averagingInt(Employee::getAge)));

        empAvgAges.forEach((gender,avgAge) -> System.out.println("Avg age of "+gender+" employees: "+avgAge));



        System.out.println("********************************************************************************");



//        Query 3.4 : Get the details of highest paid employee in the organization?


        Optional<Employee> highestPaidEmp = employees.stream().reduce((e1, e2) -> e1.getSalary() > e2.getSalary() ? e1 : e2);

        highestPaidEmp.ifPresent(e->System.out.println(e));

        // If u want to find the highest salary

       employees.stream().map(Employee::getSalary).reduce((s1,s2)->s1>s2?s1:s2).ifPresent(s->System.out.println("Highest salary: "+s));

        System.out.println("********************************************************************************");



//        Query 3.5 : Get the names of all employees who have joined after 2015?

        List<Employee> empJoinedAfter2015 = employees.stream().filter(e1 -> e1.getYearOfJoining() > 2015).collect(Collectors.toList());
        empJoinedAfter2015.forEach(e->System.out.println(e));

        System.out.println("********************************************************************************");




//        Query 3.6 : Count the number of employees in each department?

        Map<String, Long> countOfEmpInEachDep = employees.stream().collect(Collectors.groupingBy(Employee::getDepartment, Collectors.counting()));
        countOfEmpInEachDep.forEach((dep,count)->System.out.println(dep+""+count));


        //        in case of null values

        Map<String, Long> countOfEmpInEachDep1 = employees.stream().collect(Collectors.groupingBy(e->e.getDepartment()==null?"UNKNOWN":e.getDepartment(), Collectors.counting()));
        countOfEmpInEachDep1.forEach((dep,count)->System.out.println(dep+""+count));




        System.out.println("********************************************************************************");







//     Query 3.7 : What is the average salary of each department?

        Map<String, Double> avgSalOfEachDep = employees.stream().collect(Collectors.groupingBy(e->e.getDepartment()==null?"UNKNOWN":e.getDepartment(), Collectors.averagingDouble(Employee::getSalary)));
        avgSalOfEachDep.forEach((dep,count)->System.out.println(dep+" "+count));



        System.out.println("********************************************************************************");







//   Query 3.8 : Get the details of youngest male employee in the product development department?


        Optional<Employee> youngMaleEmpInPd = employees.stream().filter(e -> "Product Development".equalsIgnoreCase(e.getDepartment())&& "Male".equalsIgnoreCase(e.getGender())
        ).reduce((e1, e2) -> e1.getAge() > e2.getAge() ? e2 : e1);

        youngMaleEmpInPd.ifPresent(e->System.out.println(e));
        System.out.println("********************************************************************************");




//     Query 3.9 : Who has the most working experience in the organization?

        Optional<Employee> seniorExpEmp = employees.stream().reduce((e1, e2) -> e1.getYearOfJoining() > e2.getYearOfJoining() ? e2 : e1);

        seniorExpEmp.ifPresent(e->System.out.println(e));


        System.out.println("**********************************************************");



//        Query 3.10 : How many male and female employees are there in the sales and marketing team?

        Map<String, Long> malendFemaleInSm = employees.stream().filter(e -> "Sales And Marketing".equalsIgnoreCase(e.getDepartment())).collect(Collectors.groupingBy(Employee::getGender, Collectors.counting()));
        malendFemaleInSm.forEach((gender,count)->System.out.println(gender+" "+count));

        System.out.println("********************************************************************************");





//        Query 3.11 : What is the average salary of male and female employees?


        Map<String, Double> avgSalOfMndF = employees.stream().collect(Collectors.groupingBy(Employee::getGender, Collectors.averagingDouble(Employee::getSalary)));
        avgSalOfMndF.forEach((gender,avgSal)->System.out.println(gender+" "+avgSal));
        System.out.println("********************************************************************************");




//        Query 3.12 : List down the names of all employees in each department?

        Map<String, List<String>> empInDep = employees.stream().collect(Collectors.groupingBy(Employee::getDepartment, Collectors.mapping(Employee::getName, Collectors.toList())));
        empInDep.forEach((dep,listOfEmp)->System.out.println(dep+" "+listOfEmp));

        System.out.println("********************************************************************************");


//   Query 3.13 : What is the average salary and total salary of the whole organization?

        DoubleSummaryStatistics salStat = employees.stream().collect(Collectors.summarizingDouble(Employee::getSalary));

        System.out.println("Total salaries  :"+salStat.getSum());
        System.out.println("avg of salaries  :"+salStat.getAverage());

        System.out.println("********************************************************************************");




//        Query 3.14 : Separate the employees who are younger or equal to 25 years from those employees who are older than 25 years.

        Map<String, List<String>> empLtOrGt25 = employees.stream().collect(Collectors.groupingBy(e -> e.getAge() > 25 ? "GT 25" : "LT or EQL 25", Collectors.mapping(Employee::getName, Collectors.toList())));

        empLtOrGt25.forEach((age,empList)->System.out.println(age+ "  "+empList));
                                  //or
        Map<Boolean, List<Employee>> collect = employees.stream().collect(Collectors.partitioningBy(e -> e.getAge() > 25));
        collect.forEach((GT25,list)->
        { System.out.println(GT25);
            list.forEach(System.out::println);

        });

        System.out.println("********************************************************************************");




//        Query 3.15 : Who is the oldest employee in the organization? What is his age and which department he belongs to?


        Optional<Employee> oldestEmp = employees.stream().reduce((e1, e2) -> e1.getAge() > e2.getAge() ? e1 : e2);
        oldestEmp.ifPresent(e->System.out.println(e));

//        or

        Optional<Employee> oldEmp = employees.stream().max((e1, e2) -> Integer.compare(e1.getAge(), e2.getAge()));

                oldEmp.ifPresent(e->System.out.println(e));
        System.out.println("********************************************************************************");























//    question
//    convert first character of each word to Upper Case in the String  "welcome to java streams api"

    String input = "welcome to java streams api";

        String modStg = Arrays.stream(input.split(" ")).map(s -> s.substring(0, 1).toUpperCase().concat(s.substring(1, s.length())))
                .collect(Collectors.joining(" "));


        System.out.println(modStg);

        System.out.println("********************************************************************************");


//        Sorting based on salary

        List<Double> sortedSal = employees.stream().map(Employee::getSalary).sorted().collect(Collectors.toList());
       System.out.println(sortedSal);

        List<Employee> sortedEmp = employees.stream().sorted(Comparator.comparing(Employee::getSalary)).collect(Collectors.toList());

       // List<Employee> sortedEmp = employees.stream().sorted(Comparator.comparing(Employee::getSalary).reversed()).collect(Collectors.toList());
        System.out.println(sortedEmp);
        System.out.println("********************************************************************************");

//        peek() function in streams

//
//        public class Main {
//            public static void main(String[] args) {
//                final List<Integer> list = new ArrayList<>(Arrays.asList(1, 2, 3, 4, 5));
//
//                final List<Integer> ans = list.stream()
//                        .filter(value -> value % 2 == 0)
//                        .peek(value -> //System.out.println("Filtered " + value))
//                        .map(value -> value * 10)
//                        .collect(Collectors.toList());
//
//                //System.out.println(Arrays.toString(ans.toArray()));
//            }
//        }
//
//
//        Output:
//        Filtered 2
//        Filtered 4
//                [20, 40]



        //System.out.println("-----------------------------");


        // flatMap function
        //System.out.println("flatMap function");

        List<Integer>  evens = Arrays.asList(2,4,6);
        List<Integer>  odds = Arrays.asList(1,3,5);
        List<Integer>  primes = Arrays.asList(1,3,5,7);

        List<Integer> flatList = Stream.of(evens, odds, primes).flatMap(list -> list.stream()).collect(Collectors.toList());

        System.out.println(flatList);
        System.out.println("********************************************************************************");



        //System.out.println("-----------------------------");



//A Predicate is a functional interface that represents a function, which takes an Object and returns a boolean.
        Predicate<Integer> isEven = n -> n % 2 == 0;
//        List<Integer> evenNumbers = numbers.stream()
//                .filter(isEven)   // filter uses Predicate here
//                .collect(Collectors.toList());

        //System.out.println(evenNumbers);

        //System.out.println("-----------------------------");


//   find freq of each character in a string

        String input1 = "characterfrequency";

        Map<String, Long> freq = Arrays.stream(input1.split("")).collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));

        freq.forEach((letter,count)->System.out.println(letter+"  "+count));

        //System.out.println("-----------------------------");


//        Find freq of each element in a list

        List<String> stationeryList = Arrays.asList(
                "Pen", "Eraser", "Note Book", "Pen", "Pencil", "Stapler", "Note Book", "Pencil"
        );

        Map<String, Long> freqOfStr = stationeryList.stream().collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
             freqOfStr.forEach((str,frequ)->System.out.println(str+" "+frequ));



        System.out.println("********************************************************************************");

//  How do you sort the given list of decimals in reverse order?


        List<Double> decimalList = Arrays.asList(12.45, 23.58, 17.13, 42.89, 33.78, 71.85, 56.98, 21.12);

        List<Double> sortedList = decimalList.stream().sorted(Comparator.reverseOrder()).collect(Collectors.toList());

        System.out.println(sortedList);

        System.out.println("********************************************************************************");


//        Given a list of strings, join the strings with ‘[‘ as prefix, ‘]’ as suffix and ‘,’ as delimiter?


        List<String> listOfStrings = Arrays.asList("Facebook", "Twitter", "YouTube", "WhatsApp", "LinkedIn");


        String modStr = listOfStrings.stream().collect(Collectors.joining(",", "[", "]"));

        System.out.println(modStr);

// Given a list of integers, find maximum and minimum of those numbers?


        List<Integer> listOfIntegers = Arrays.asList(45, 12, 56, 15, 24, 75, 31, 89);

        Optional<Integer> max = listOfIntegers.stream().reduce((d1, d2) -> d1 > d2 ? d1 : d2);
        Optional<Integer> min = listOfIntegers.stream().reduce((d1, d2) -> d1 > d2 ? d2 : d1);

        System.out.println(max.orElse(null));
        System.out.println(min.orElse(null));

        IntSummaryStatistics intSummaryStatistics = listOfIntegers.stream().mapToInt(Integer::intValue).summaryStatistics();
        System.out.println(intSummaryStatistics.getMax());

        Optional<Integer> max1 = listOfIntegers.stream().max((d1, d2) -> d1.compareTo(d2));
        System.out.println(max1.orElse(null));

        System.out.println("********************************************************************************");

//        How do you merge two unsorted arrays into single sorted array using Java 8 streams?


        int[] array1 = {5, 2, 9, 1};
        int[] array2 = {8, 3, 7, 6};

        List<Integer> mergedSorted = IntStream.concat(Arrays.stream(array1), Arrays.stream(array2)).boxed()
                .sorted().collect(Collectors.toList());


        System.out.println(mergedSorted);

        System.out.println("********************************************************************************");


//        How do you get three maximum numbers and three minimum numbers from the given list of integers?


        List<Integer> listOfIntegers1 = Arrays.asList(45, 12, 56, 15, 24, 75, 31, 89);

        List<Integer> min3 = listOfIntegers1.stream().sorted().limit(3).collect(Collectors.toList());
        System.out.println(min3);
        List<Integer> max3 = listOfIntegers1.stream().sorted(Comparator.reverseOrder()).limit(3).collect(Collectors.toList());
        System.out.println(max3);

//Java 8 program to check if two strings are anagrams or not?

        String s1 = "RaceCar";
        String s2 = "CarRace";

        String s11 = Arrays.stream(s1.split("")).sorted().collect(Collectors.joining(""));
        String s22 = Arrays.stream(s2.split("")).sorted().collect(Collectors.joining(""));

        System.out.println(s11.equalsIgnoreCase(s22) ? "Anagrams" : "Not Anagrams");


        System.out.println("********************************************************************************");


//        Find sum of all digits of a number in Java 8?

        int i = 15623;

     Integer sum = Arrays.stream((String.valueOf(i)).split("")).map(s -> Integer.parseInt(s)).reduce(0, (a, b) -> a + b);
     System.out.println(sum);

        int sum1 = String.valueOf(i).chars().map(c -> c - '0').sum();
        System.out.println(sum1);
        System.out.println("********************************************************************************");

//Find second largest number in an integer array?

        List<Integer> listOfIntegers2 = Arrays.asList(45, 12, 56, 15, 24, 75, 31, 89);

        Optional<Integer> secondLar = listOfIntegers2.stream().sorted(Comparator.reverseOrder()).skip(1).findFirst();
        secondLar.ifPresent(System.out::println);
        System.out.println("********************************************************************************");



//        Given a list of strings, sort them according to increasing order of their length?

        List<String> l1 = Arrays.asList("Java","Z", "Python", "C#", "HTML", "Kotlin", "C++", "COBOL", "C");

        //lexixographic order
        List<String> lexico = l1.stream().sorted(Comparator.reverseOrder()).collect(Collectors.toList());
        System.out.println(lexico);

        List<String> sortByLen = l1.stream().sorted((str1, str2) -> Integer.compare(str1.length(), str2.length())).collect(Collectors.toList());
        System.out.println(sortByLen);

        List<String> sortByLenNdlexi = l1.stream().sorted(Comparator.comparingInt(String::length).thenComparing(Comparator.naturalOrder()
        )).collect(Collectors.toList());
        System.out.println(sortByLenNdlexi);

// Sort by length descending, then lexicographically ascending
        List<String> sorted = l1.stream()
                .sorted(
                        Comparator.comparingInt(String::length) // primary: length ascending
                                .reversed()                 // reverse → length descending
                                .thenComparing(Comparator.naturalOrder()) // secondary: lex ascending
                )
                .collect(Collectors.toList());

        System.out.println(sorted);



        System.out.println("********************************************************************************");

        //Given an integer array, find sum and average of all elements?
        Integer [] a = new Integer[] {45, 12, 56, 15, 24, 75, 31, 89};

        IntSummaryStatistics collect1 = Arrays.stream(a).collect(Collectors.summarizingInt(Integer::intValue));
                           // or
        IntSummaryStatistics intSummaryStatistics1 = Arrays.stream(a).mapToInt(Integer::intValue).summaryStatistics();

        System.out.println(intSummaryStatistics1.getSum()+"  "+intSummaryStatistics1.getAverage());


        //but in case int array
        int[] nums = {5, 10, 15, 20, 25};

        IntSummaryStatistics intSummaryStatistics2 = Arrays.stream(nums).summaryStatistics();
        System.out.println(intSummaryStatistics2.getSum()+"  "+intSummaryStatistics2.getAverage());





//        Stream.of(): Can create a stream from individual elements or an array.
//        Arrays.stream(): Only creates a stream from an array.


//        How do you find common elements between two arrays?

        //System.out.println("--------------------------------------------");

        List<Integer> list1 = Arrays.asList(71, 21, 34, 89, 56, 28);

        List<Integer> list2 = Arrays.asList(12, 56, 17, 21, 94, 34);


        List<Integer> commonEle = list1.stream().filter(list2::contains).collect(Collectors.toList());

        System.out.println(commonEle);



        System.out.println("********************************************************************************");



//Reverse each word of a string using Java 8 streams?

        String str = "Java Concept Of The Day";

        String rev = Arrays.stream(str.split(" ")).map(s -> new StringBuffer(s).reverse()).collect(Collectors.joining(" "));

        System.out.println(rev);

        System.out.println("********************************************************************************");

//How do you find sum of first 10 natural numbers?


        int sumOfNat = IntStream.range(1, 11).sum();

        System.out.println(sumOfNat);

        System.out.println("********************************************************************************");


        int[] array = new int[] {5, 1, 7, 3, 9, 6};
        // Reverse the array using streams

        int[] revArray = IntStream.range(0, array.length).map(index -> array[array.length - 1 - index]).toArray();

        System.out.println(Arrays.toString(revArray));

        int[] reversed = IntStream.iterate(array.length-1, i1 -> i1 >= 0, i1 -> i1-1)
                .map(i1 -> array[i1])
                .toArray();


        System.out.println("********************************************************************************");



//Print first 10 even numbers

      IntStream.range(1,11).map(e->e*2).forEach(System.out::println);

        System.out.println("********************************************************************************");


//How do you find the most repeated element in an array?

        List<String> listOfStrings1 = Arrays.asList("Pen", "Eraser", "Note Book", "Pen", "Pencil", "Pen", "Note Book", "Pencil");

        Map<String, Long> mostRep = listOfStrings1.stream().collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        mostRep.forEach((stri,count)->System.out.println(stri+"  "+count));

        String mostRepeated = mostRep.entrySet().stream()
                .reduce((e1, e2) -> e1.getValue() >= e2.getValue() ? e1 : e2)
                .map(Map.Entry::getKey)
                .orElse(null);

        System.out.println("Most repeated value: "+mostRepeated);

        System.out.println("********************************************************************************");

        //Palindrome program using Java 8 streams

        String s3 = "ROTATOR";
        String revStr = IntStream.range(0, s3.length())
                .mapToObj(index -> String.valueOf(s3.charAt(s3.length() - 1 - index)))
                .collect(Collectors.joining());
        System.out.println(revStr);
        System.out.println(revStr.equals(s3)?"PALI":"NON-PALI"); // Output: ROTATOR


        String reversed = Arrays.stream(s3.split(""))
                .reduce((A, B) -> B + A)
                .orElse("");

        System.out.println("Reversed: " + reversed);

        String paliCheck = s3.equalsIgnoreCase(new StringBuffer(s3).reverse().toString()) ? "Pali" : "Not-Pali";

        System.out.println("********************************************************************************");


        // Given a list of strings, find out those strings which start with a number?

        List<String> listOfS = Arrays.asList("One", "2wo", "3hree", "Four", "5ive", "Six");


        List<String> digitStr = listOfS.stream().filter(s -> Character.isDigit(s.charAt(0))).collect(Collectors.toList());

        System.out.println(digitStr);

        System.out.println("********************************************************************************");

//        How do you extract duplicate elements from an array?
        List<Integer> list = Arrays.asList(111, 222, 333, 111, 555, 333, 777, 222);

        Map<Integer, Long> dupEle = list.stream().collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        dupEle.keySet().stream().filter(k->dupEle.get(k)>1).forEach(System.out::println);


                      // or
        Set<Integer> hashset = new HashSet<>();
        list.stream().filter(e-> ! hashset.add(e)).collect(Collectors.toList());

        System.out.println("********************************************************************************");


//Print duplicate characters in a string?


        String inputString = "Java Concept Of The Day".replaceAll("\\s+", "").toLowerCase();

        Map<String, Long> dupStr = Arrays.stream(inputString.split("")).collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        dupStr.keySet().stream().filter(k-> dupStr.get(k)>1).forEach(System.out::println);


        System.out.println("********************************************************************************");


//Find first non-repeated character in a string?


        String inptStr = "Java Concept Of The Day".replaceAll("\\s+", "").toLowerCase();
// using normal hasmap doesn't guarenty the order so use linkedHashMap

        Map<String, Long> dupStr1 = Arrays.stream(inptStr.split(""))
                .collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()));

//        Optional<String> first = dupStr1.entrySet().stream()
//                .filter(entry -> entry.getValue() == 1)
//                .map(Map.Entry::getKey)
//                .findFirst();

        Optional<String> first = dupStr1.keySet().stream().filter(k -> dupStr1.get(k) == 1).findFirst();

        System.out.println(first.orElse(null));
        System.out.println("********************************************************************************");

//Fibonacci series


       
        //System.out.println("--------------------------------------------");


        //First 10 odd numbers


        IntStream.range(0,10).map(ele->(ele*2)+1).forEach(System.out::println);

        List<Integer> first10OddNumbers =
                Stream.iterate(1, n -> n + 2)   // Start from 1 and keep adding 2 to get the next odd number
                        .limit(10)               // Limit the stream to the first 10 elements
                        .collect(Collectors.toList());
        System.out.println(first10OddNumbers);
        System.out.println("********************************************************************************");


//How do you get last element of an array?

        List<String> listOfStrings2 = Arrays.asList("One", "Two", "Three", "Four", "Five", "Six");

        System.out.println(listOfStrings2.get(listOfStrings2.size()-1));

        //Stream.iterrate() method

        List<Integer> evensN = Stream.iterate(0, element -> element + 1).peek(System.out::println)
                .filter(i1 -> i1 % 2 == 0).limit(10).collect(Collectors.toList());

        System.out.println(evensN);
    }
}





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
//        //System.out.println(sum); // Output: 15
//
//        // Using Optional for reduction
//        Optional<Integer> max = numbers.stream()
//                .reduce((a, b) -> a > b ? a : b);
//
//        max.ifPresent(//System.out::println); // Output: 5

//         we can use reduce for concatination aswell
//       stringlist.stream()
////                .reduce("", (a, b) -> a + b);
//    }
//}


  /*
//Iterate method

        Stream.iterate(0,element -> element+1)
        .filter(i -> i%2 == 0).limit(10);
       */