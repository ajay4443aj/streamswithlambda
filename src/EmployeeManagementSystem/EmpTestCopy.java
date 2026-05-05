package EmployeeManagementSystem;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class EmpTestCopy {
    public static void main(String[] args) {
//        Link u can follow for understanding streams better
//        https://medium.com/thefreshwrites/java-8-stream-api-interview-questions-and-answers-dd559ebffb35


//  INTERVIEW Questrions On Streams  Link
//        https://javaconceptoftheday.com/java-8-interview-sample-coding-questions/


        /*




//        Accessing empList from EmployeeData class

        List<Employee> employees = EmployeeData.getEmployees();


        List<Employee> male = employees.stream().filter(e -> e.getGender().equalsIgnoreCase("Male")).collect(Collectors.toList());

       // male.forEach(record ->System.out.println(record));

        List<Employee> female = employees.stream().filter(e -> e.getGender().equalsIgnoreCase("Female")).collect(Collectors.toList());

       // female.forEach(record ->System.out.println(record));

        Map<String, Long> collect = employees.stream().collect(Collectors.groupingBy(Employee::getGender, Collectors.counting()));

        // collect.forEach(Map.Entry(String, List<Employee>));
       System.out.println(collect);


         employees.stream().map(Employee::getDepartment)
                 .distinct().forEach(System.out::println);


        Map<String, Double> collect1 = employees.stream().collect(Collectors.groupingBy(Employee::getGender, Collectors.averagingDouble(Employee::getAge)));

        System.out.println(collect1);


        Optional<Employee> reduce = employees.stream().reduce((employee, employee2) -> employee.getSalary() > employee2.getSalary() ? employee : employee2);

       reduce.ifPresent(emp ->
               System.out.println("Name : "+emp.getName()));
        //Optional<Double> max = employees.stream().map(Employee::getSalary).max();

        Optional<Employee> collect2 = employees.stream().collect(Collectors.maxBy(Comparator.comparingDouble(Employee::getSalary)));


        List<Employee> list =employees.stream().filter(e -> e.getYearOfJoining() > 2015).toList();

        list.forEach(emp -> System.out.println(emp.getName()));


        System.out.println("-------------------------------------");


        Map<String, Long> collect3 = employees.stream().collect(Collectors.groupingBy(Employee::getDepartment, Collectors.counting()));

        System.out.println(collect3);

        System.out.println("-------------------------------------");


        Map<String, Double> collect4 = employees.stream().collect(Collectors.groupingBy(Employee::getDepartment, Collectors.averagingDouble(Employee::getSalary)));

        System.out.println(collect4);

        System.out.println("-------------------------------------");


        Optional<Employee> reduce1 = employees.stream().filter(e -> e.getDepartment().equalsIgnoreCase("Product Development") && e.getGender().equalsIgnoreCase("Male"))
                .reduce((e1, e2) -> e1.getSalary() > e2.getSalary() ? e1 : e2);
        //.min(Comparator.comparingInt(Employee::getAge));

        System.out.println(reduce1.get());

        System.out.println("-------------------------------------");


        Optional<Employee> reduce2 = employees.stream().reduce((e1, e2) -> e1.getYearOfJoining() > e2.getYearOfJoining() ? e2 : e1);
        System.out.println(reduce2.get());

        Optional<Employee> first = employees.stream().sorted(Comparator.comparingInt(Employee::getYearOfJoining)).findFirst();
        System.out.println(first.get());

        System.out.println("-------------------------------------");


        Map<String, Long> salesAndMarketing = employees.stream().filter(e -> e.getDepartment().equalsIgnoreCase("Sales And Marketing"))
                .collect(Collectors.groupingBy(Employee::getGender, Collectors.counting()));
        System.out.println(salesAndMarketing);

        System.out.println("-------------------------------------");


        Map<String, List<Employee>> collect5 = employees.stream().collect(Collectors.groupingBy(Employee::getDepartment, Collectors.toList()));
        Map<String, List<Employee>> collect17 = employees.stream().collect(Collectors.groupingBy(Employee::getDepartment));

        collect5.forEach((department, employeeList) -> {
            System.out.println("Department: " + department);
            employeeList.forEach(employee -> System.out.println(employee));
        });

        System.out.println("-------------------------------------");

        Double collect6 = employees.stream().collect(Collectors.averagingDouble(Employee::getSalary));

        System.out.println(collect6);

        DoubleSummaryStatistics collect7 = employees.stream().collect(Collectors.summarizingDouble(Employee::getSalary));


        System.out.println("Avg :"+ ""+collect7.getAverage());
        System.out.println("Total :"+ ""+collect7.getSum());



        System.out.println("-------------------------------------");


        Optional<Employee> reduce3 = employees.stream().reduce((e1, e2) -> e1.getAge() > e2.getAge() ? e1 : e2);

        System.out.println(reduce3.get());

        Optional<Employee> first1 = employees.stream().sorted(Comparator.comparingInt(Employee::getAge).reversed()).findFirst();
        System.out.println(first1.get());

        System.out.println("-------------------------------------");



        List<Integer> listOfIntegers = Arrays.asList(71, 18, 42, 21, 67, 32, 95, 14, 56, 87);


        List<Integer> evens = listOfIntegers.stream().filter(i -> i % 2 == 0).collect(Collectors.toList());

        System.out.println(evens);

        Map<Boolean, List<Integer>> collect8 = listOfIntegers.stream().collect(Collectors.partitioningBy(i -> i % 2 == 0));

        Set<Map.Entry<Boolean, List<Integer>>> entrySet = collect8.entrySet();

//        entrySet.forEach(entry -> {
//            System.out.println(entry.getKey());   // true or false
//            System.out.println(entry.getValue()); // list of integers
//        });

        for(Map.Entry<Boolean,List<Integer>> element : entrySet)
        {
            if(element.getKey() == true)
            {
                System.out.println("even numbers");
                System.out.println(element.getValue());
            }
            else {

                    System.out.println("odd numbers");
                    System.out.println(element.getValue());

            }
        }

        System.out.println("-------------------------------------");


        List<Integer> collect9 = listOfIntegers.stream().distinct().collect(Collectors.toList());
        System.out.println(collect9);


        System.out.println("-------------------------------------");

        String inputString = "Java Concept Of The Day";
        String [] str = inputString.split("");
        //List<String> list1 = Arrays.asList(str);

        Map<String, Long> collect10 = Arrays.stream(str).collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));


        System.out.println(collect10);

        System.out.println("-------------------------------------");



        List<String> stationeryList = Arrays.asList("Pen", "Eraser", "Note Book", "Pen", "Pencil", "Stapler", "Note Book", "Pencil");
        Map<String, Long> collect11 = stationeryList.stream().collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));

        System.out.println(collect11);


        System.out.println("-------------------------------------");
        List<Double> decimalList = Arrays.asList(12.45, 23.58, 17.13, 42.89, 33.78, 71.85, 56.98, 21.12);
        List<Double> list1 = decimalList.stream().sorted(Comparator.reverseOrder()).toList();
        System.out.println(list1);

        System.out.println("-------------------------------------");
        List<String> listOfStrings = Arrays.asList("Facebook", "Twitter", "YouTube", "WhatsApp", "LinkedIn");

        String collect12 = listOfStrings.stream().collect(Collectors.joining("; ", "[", "]"));
        System.out.println(collect12);
        System.out.println("-------------------------------------");


        List<Integer> listOfIntegerss = Arrays.asList(45, 12, 56, 15, 24, 75, 31, 89);

        List<Integer> list2 = listOfIntegerss.stream().filter(i -> i % 5 == 0).toList();

        System.out.println(list2);
        System.out.println("-------------------------------------");
        List<Integer> listOfInteger = Arrays.asList(45, 12, 56, 15, 24, 75, 31, 89);

        Optional<Integer> first2 = listOfInteger.stream().sorted(Comparator.reverseOrder()).findFirst();
        System.out.println(first2.get());


        System.out.println("-------------------------------------");
        int[] a = new int[] {4, 2, 7, 1};

        int[] b = new int[] {8, 4, 9, 5,1};


        int[] array = IntStream.concat(Arrays.stream(a), Arrays.stream(b)).distinct().sorted().toArray();
        System.out.println(Arrays.toString(array));
        System.out.println("-------------------------------------");

        String s1 = "RaceCar";
        String s2 = "CarRace";
        String[] split1 = s1.split("");
        String[] split2 = s2.split("");
        String result1 = Arrays.stream(split1).sorted().collect(Collectors.joining());
                 System.out.println(result1);
        String result2 = Arrays.stream(split2).sorted().collect(Collectors.joining());
        System.out.println(result2);

        if(result2.equals(result1))
      {
          System.out.println("anagrams");
      }
      else
      {
          System.out.println("NOT anagrams");

      }

        System.out.println("-------------------------------------");


        int i = 15623;
        String[] split = String.valueOf(i).split("");
        DoubleSummaryStatistics collect14 = Arrays.stream(split).collect(Collectors.summarizingDouble(Integer::parseInt));
        System.out.println(collect14.getSum());

        System.out.println("-------------------------------------");

        List<String> listOfStrings1= Arrays.asList("Java", "Python", "C#", "HTML", "Kotlin", "C++", "COBOL", "C");


        List<String> list5 = listOfStrings1.stream().sorted((l1, l2) -> Integer.compare(l1.length(), l2.length())).toList();
        System.out.println(list5);

        listOfStrings.stream().sorted(Comparator.comparing(String::length)).forEach(System.out::println);

        System.out.println("-------------------------------------");
        List<Integer> l1 = Arrays.asList(71, 21, 34, 89, 56, 28);

        List<Integer> l2 = Arrays.asList(12, 56, 17, 21, 94, 34);



        System.out.println("-------------------------------------");


        String str1 = "Java Concept Of The Day";

        String[] split3 = str1.split(" ");


        List<StringBuffer> list6 = Arrays.stream(split3).map(word -> new StringBuffer(word).reverse()).toList();
        System.out.println(list6);

        System.out.println("-------------------------------------");

        IntSummaryStatistics intSummaryStatistics = IntStream.range(1, 11).summaryStatistics();

        System.out.println(intSummaryStatistics.getSum());
        System.out.println("-------------------------------------");

        int[] array1= new int[] {5, 1, 7, 3, 9, 6};

        int[] array2 = IntStream.rangeClosed(1, array1.length).map(ind -> array1[array1.length - ind]).toArray();
        System.out.println(Arrays.toString(array2));

        System.out.println("-------------------------------------");

        String str2 = "ROTATOR";

        String collect15 = Arrays.stream(str2.split(" ")).map(element -> new StringBuffer(element).reverse()).map(StringBuffer::toString).collect(Collectors.joining(""));
        //above method is not really needed as we r trying to rev a single word

        String revStr = Arrays.stream(str2.split("")).reduce("", (a1, b1) -> b1 + a1);


        if(str2.equalsIgnoreCase(collect15))
      System.out.println("pali");
  else
      System.out.println("not a pali");

        System.out.println("-------------------------------------");

        List<String> list01 = Arrays.asList("One", "2wo", "3hree", "Four", "5ive", "Six");

        list01.stream().filter(s-> Character.isDigit(s.charAt(0)));

        System.out.println("-------------------------------------");

        List<Integer> duplist = Arrays.asList(111, 222, 333, 111, 555, 333, 777, 222);


        Map<Integer, Long> collect16 = duplist.stream().collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));

        List<Map.Entry<Integer, Long>> list7 = collect16.entrySet().stream().filter(rec -> rec.getValue() > 1).toList();

        for(Map.Entry<Integer,Long> ele : list7)
        {
            System.out.println(ele.getKey()+" "+ele.getValue());

        }

        System.out.println("-------------------------------------");


        String inputStr = "Java Concept Of The Day";


        Map<Character, Long> charCountMap =
                inputStr.toUpperCase().replaceAll("\\s+", "").chars()
                        .mapToObj(c -> (char) c)
                        .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));

        Optional<Map.Entry<Character, Long>> first3 = charCountMap.entrySet().stream().filter(rec -> rec.getValue() > 1).findFirst();

        System.out.println(first3.get().getKey());

//        for(Map.Entry<Character,Long> ele : list8)
//        {
//            System.out.println(ele.getKey()+" "+ele.getValue());
//
//        }

        //System.out.println(charCountMap);


        System.out.println("-------------------------------------");

        int[] array3 = IntStream.range(1, 21).filter(odd -> odd % 2 != 0).toArray();

        System.out.println(Arrays.toString(array3));

        System.out.println("-------------------------------------");


        Stream.iterate(new int[] {0,1},f -> new int[]{f[0],f[0]+f[1]})
                .limit(10)
                .map(f->f[0])
                .toList();


        System.out.println("-------------------------------------");


      //  Note:- while using  sorting on custom objects like emloyees then we have to
        //  make sure based on what we r going to do sorting
      //    eg-      .sorted(Comparator.comparingInt(Employee::getAge)
         //          sorted(Comparator.comparingInt(Employee::getYearOfJoining)


        // if u want to sort string elemen ts with their lengths
        //        sorted(Comparator.comparing(String::length))
        //        sorted((l1, l2) -> Integer.compare(l1.length(), l2.length()))


         */




    }
}