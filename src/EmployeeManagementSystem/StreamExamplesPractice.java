package EmployeeManagementSystem;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class StreamExamplesPractice {
    /*
    // Stream operations
    1)Source / Stream Creation
    2) intermediate operations: filter(),map(),sorted()
    3) terminal operations: foreach(),collect(),reduce(),count(),match()
    4) shot-circuit operations: findFirst(),findAny(),anyMatch(), allMatch(),noneMatch()

    stream creation :

    -> using collections                     list_ref.stream()
    -> using array class                     Arrays.stream(array_ref)
    -> static factory methods                Stream.of(), Stream.empty(),Stream.generate(Math::random).limit(10)
       on Stream class                       Stream.iterate(0,i - > i+3).limit(10), Stream.builder().build();

    */



    public static void main(String[] args) {
        List<String> list = Arrays.asList("PETER", "SATURN", "JOHN","SAHARA", "ARAB", "CANCAN");

        List<String> s1 = list.stream().filter(s -> s.startsWith("S")).collect(Collectors.toList());
        s1.forEach(System.out::println);
//        String s2 = list.stream().filter(s -> s.startsWith("S")).findAny().orElse(null);


        List<Employee> employees = EmployeeData.getEmployes();
        Employee employee = employees.stream().filter(e -> "John Doe".equalsIgnoreCase(e.getName())).findAny().orElse(null);
        System.out.println(employee);

        //convert stream of emp to stream of strings

        List<String> collect = employees.stream().map(Employee::getName).collect(Collectors.toList());
        collect.forEach(System.out::println);


        //count
        long count = employees.stream().filter(e -> "FEMALE".equalsIgnoreCase(e.getGender())).count();
        System.out.println(count);

        //sum
        Double reduce = employees.stream().map(Employee::getSalary).reduce(0.0, (sum, salary) -> sum + salary);
        System.out.println(reduce);
        Double reduce1 = employees.stream().map(Employee::getSalary).reduce(0.0, Double::sum);
        System.out.println(reduce1);
        Integer sum1 = employees.stream().filter(e -> "MALE".equalsIgnoreCase(e.getGender()) && e.getAge() < 50)
                .map(Employee::getAge).reduce(0, (sum, element) -> sum + element);
        System.out.println("SUM :"+sum1);


        //colllectors method
        Double sumOnly = employees.stream().collect(Collectors.summingDouble(Employee::getSalary));
        Double avgOnly = employees.stream().collect(Collectors.averagingDouble(Employee::getSalary));
        System.out.println(sumOnly);
        System.out.println(avgOnly);

        // if u need all actions then
        DoubleSummaryStatistics summaryStatistics  = employees.stream().collect(Collectors.summarizingDouble(Employee::getSalary));
        System.out.println(summaryStatistics.getSum());
        System.out.println(summaryStatistics.getAverage());
        System.out.println(summaryStatistics.getMax());
        System.out.println(summaryStatistics.getMin());
        System.out.println(summaryStatistics.getCount());


        // MAX(), MIN()
        Double maxsal = employees.stream().map(Employee::getSalary).reduce((s3, s2) -> s3 > s2 ? s3 : s2).orElse(null);

        Double maxSalary = employees.stream().map(Employee::getSalary).reduce((s3, s2) -> s3 > s2 ? s3 : s2).stream().findAny().orElse(null);
        System.out.println(maxSalary);
        Employee maxSlaryEmp = employees.stream().max((e1, e2) ->  e1.getSalary() > e2.getSalary() ?  1: -1).get();
        System.out.println(maxSlaryEmp);
        Employee minSlaryEmp = employees.stream().min((e1, e2) ->  e1.getSalary() > e2.getSalary() ?  1: -1).get();
        System.out.println(minSlaryEmp);

        Employee employee1 = employees.stream()
                .max(Comparator.comparing(Employee::getSalary))
                .get();


        //filter and convert to set
        Set<Employee> collect1 = employees.stream().filter(e -> e.getSalary() > 50000)
                .collect(Collectors.toSet());
        System.out.println(collect1);



        // convert list to map
        Map<Integer, String> personMap = employees.stream()
                .collect(Collectors.toMap(Employee::getId, Employee::getName));
        System.out.println(personMap);

        //iterate method

        Stream<Integer> limit = Stream.iterate(0, element -> element + 1).limit(10);
        limit.forEach(System.out::println);


        //Arrays
        String [] fruits = {"Mango","Grapes","berry","orange","Banana"};
        String[] array2 = Arrays.stream(fruits).map(s -> s.toUpperCase()).toArray(String[]::new);
        System.out.println(Arrays.toString(array2));

        String[] filteredFruits = Arrays.stream(fruits).filter(e -> e.length() > 5).toArray(String[]::new);
        System.out.println(Arrays.toString(filteredFruits));

        int [] ages = { 22,33,44,55,66};
        Arrays.stream(ages);
        System.out.println(Arrays.stream(ages).count());
        System.out.println(Arrays.stream(ages).sum());
        System.out.println(Arrays.stream(ages).count());
        System.out.println(Arrays.stream(ages).average());
        System.out.println(Arrays.stream(ages).max());
        System.out.println(Arrays.stream(ages).min());

        // or
        IntSummaryStatistics intSummaryStatistics = Arrays.stream(ages).summaryStatistics();



        List<Integer> age = new ArrayList<>(Arrays.asList(22, 33, 44, 55));

        System.out.println(age.stream().mapToInt(Integer::intValue).sum());
        System.out.println(age.stream().mapToInt(Integer::intValue).count());
        System.out.println(age.stream().mapToInt(Integer::intValue).max());
        System.out.println(age.stream().mapToInt(Integer::intValue).min());
        System.out.println(age.stream().mapToInt(Integer::intValue).average());



        // concatinate
        String [] message = {"WELOCME","TO","INDIA","AJAY"};
        String concatinatedString = Arrays.stream(message).reduce("", (a, b) -> a+b);
        System.out.println(concatinatedString);

        // conv String to stream
        IntStream chars = "bjwufbwifwff_@4214".chars();

        Stream<String> split = Stream.of("bjwufbwifwff_@4214".split(""));

        // conv stream to list
        String [] message1 = {"WELOCME","TO","INDIA","AJAY"};
        List<String> collect2 = Arrays.stream(message1).filter(s -> s.length() > 5).collect(Collectors.toList());

        //conv stream to array
        Object[] lowerArray = Arrays.stream(message1).map(s -> s.toLowerCase()).toArray();
        String[] lowerArray1 = Arrays.stream(message1).map(s -> s.toLowerCase()).toArray(String[]::new);

        System.out.println(Arrays.toString(lowerArray1));



       //sorted
        String [] countries = {"AMERICA","JAPAN","INDIA","UK","AFRICA"};
        Arrays.stream(countries).sorted().map(c -> c.toLowerCase()).forEach(System.out::println);


        // anyMatch(), allMatch(), noneMatch(), findFirst()

        boolean a = Arrays.stream(countries).anyMatch(e -> e.startsWith("A"));
        boolean b = Arrays.stream(countries).allMatch(e -> e.startsWith("A"));
        boolean c = Arrays.stream(countries).noneMatch(e -> e.startsWith("A"));


        String a1 = Arrays.stream(countries).filter(e -> e.startsWith("A")).findFirst().get();
        System.out.println(a1);
        String a2 = Arrays.stream(countries).filter(e -> e.startsWith("A")).findAny().get();
        // In a sequential stream (default), findAny() will typically return the first matching element it encounters — so it looks like findFirst().
       // In a parallel stream, findAny() is free to return any matching element, not necessarily the first one

        //Parallel stream

        List<Integer> numbers = List.of(1, 2, 3, 4, 5, 6,7,8,9);
        Integer[] array = numbers.parallelStream().filter(n -> n % 2 == 0).toArray(Integer[]::new);
        int[] array1 = numbers.parallelStream().filter(n -> n % 2 == 0).mapToInt(Integer::intValue).toArray();



        //Streams are lazyly availuated

        Stream<Integer> lazyStream = numbers.stream().filter(i ->
        {
            System.out.println("filter :" + i);
            return i % 2 == 0;
        }).map(i ->
        {
            System.out.println("Map :" + i);
            return i * 2;
        });

        for(int j=1;j<=3;j++)
        {
            try {
                Thread.sleep(1000);
            }
            catch(InterruptedException e){
                e.printStackTrace();
            }
        }
        System.out.println("-------------calling the collect method--------------");

        List<Integer> lazStr = lazyStream.collect(Collectors.toList());
        lazStr.forEach(System.out::println);


      // anyMatch, allMatch, noneMatch

        boolean anyMatchVal = numbers.stream().anyMatch(i -> i > 5);
        boolean allMatchVal = numbers.stream().allMatch(i -> i > 5);
        boolean noneMatchVal = numbers.stream().noneMatch(i -> i > 5);
        System.out.println("-------------  anyMatch method--------------"+ anyMatchVal);
        System.out.println("-------------  allMatch method--------------"+ allMatchVal);
        System.out.println("-------------  noneMatch method--------------"+  noneMatchVal);


    // redure method

        numbers.stream().reduce((i1,i2) -> i1>i2 ? i1 : i2).ifPresent(i -> System.out.println("-MAX :-"+ i));

        Integer sum = numbers.stream().reduce(0, (i1, i2) -> i1 + i2);
        System.out.println("--SUM--"+sum);

    // max
        Optional<String> max = Arrays.stream(countries).max((i1, i2) -> i1.compareTo(i2));
        System.out.println("maxCountryLength :"+max.get());



        // groupingBy
        Map<Boolean, List<Integer>> collect3 = numbers.stream()
                .collect(Collectors.groupingBy(i -> i % 2 == 0));

        collect3.forEach((isEven, lis) ->
                System.out.println((isEven ? "Even" : "Odd") + " " + lis));


         // joining

        String joiningString = Arrays.stream(countries).filter(con -> "INDIA".equalsIgnoreCase(con)).collect(Collectors.joining(",", "I love my ", " jai hindh"));

        System.out.println(joiningString);

        // concatination

        List<Integer> list1 = Arrays.asList(1, 2, 3, 4);
        List<Integer> list2 = Arrays.asList(5, 6, 7, 8);
        Stream<Integer> concat = Stream.concat(list1.stream(), list2.stream());

           concat.forEach(l -> System.out.println(l));

           
         // flatMap

        Integer[][] tdNumbers = {{1,2},{3,4},{5,6}};

        Arrays.stream(tdNumbers).flatMap(set -> Arrays.stream(set)).forEach(System.out::println);

       //map gives Stream<Integer>, flatMap, mapToInt gives IntStream, mapToDouble gives DoubleStream, mapToLong gives LongStream


        //parametrized sorted method
        List<String> words = Arrays.asList("apple", "banana", "kiwi", "orange", "pear");

        // Using stream and a lambda expression to sort strings by their length
        List<String> sortedWordsByLength = words.stream()
                .sorted((str1, str2) -> str2.length() - str1.length())  // Lambda to compare by length
                .collect(Collectors.toList());
          System.out.println(sortedWordsByLength);

        List<String> sortedWordsByLength2 = words.stream()
                .sorted((str1, str2) -> Integer.compare(str1.length(), str2.length()))  // Custom comparator
                .collect(Collectors.toList());
        System.out.println(sortedWordsByLength2);


        List<String> sortedWordsByLength3 = words.stream()
                .sorted(Comparator.comparing(s -> s.length()))  // Comparator using length
//                .sorted(Comparator.comparing(String::length))
                .collect(Collectors.toList());
        System.out.println(sortedWordsByLength3);



        List<String> alphabets = Arrays.asList("a", "b", "z", "x", "m");
        Optional<String> maxAlphabet = alphabets.stream()
                .max((e,f)-> e.compareTo(f));
//                 .max(Comparator.naturalOrder());
                //.max(Comparator.comparing(String::valueOf));

        List<String> collect4 = words.stream().filter(w -> w.length() > 3).peek(System.out::println)
                .map(m -> m.toUpperCase()).collect(Collectors.toList());


        //SKIP
        // i/p :- 1,2,3,4   o/p:-
        // Print the maximum value
        maxAlphabet.ifPresent(maximum -> System.out.println("Max alphabet: " + maximum));


        String maxAlphabet2 = alphabets.stream()
                .reduce((str1, str2) -> str1.compareTo(str2) > 0 ? str1 : str2)
                .orElseThrow(() -> new NoSuchElementException("List is empty"));

        // Print the maximum value
        System.out.println("Max alphabet: " + maxAlphabet2);


      //peek

       list1.stream().skip(2).forEach(System.out::println);


        // sort map

        Map<Integer,String> bikes = new HashMap<>();

        bikes.put(1,"TVS");
        bikes.put(2,"BAJAJ");
        bikes.put(3,"HONDA");
        bikes.put(4,"TATA");

        bikes.entrySet().stream().sorted(Comparator.comparing(Map.Entry::getValue))
                .forEach(bike -> System.out.println("Bike_id: "+bike.getKey() + " Bike_name: " +bike.getValue()));


        //Streams can't be reused
        Stream<String> stream = list.stream();

        Optional<String> any = stream.findAny();
         System.out.println(any);
    //    Optional<String> first = stream.findFirst(); //java.lang.IllegalStateException: stream has already been operated upon or closed
    //    System.out.println(first);



      // range

        OptionalInt rangeSum1 = IntStream.range(1, 4).reduce((A, B) -> (A + B));
        System.out.println(rangeSum1);
        int rangeSum2 = IntStream.range(1, 4).reduce(10, (C, D) -> (C + D));
        System.out.println(rangeSum2);

        System.out.println("------------------------------------------");



        //groupingBy , partitioningBy

        List<Employee> emp = EmployeeData.getEmployees();
        Map<Integer, List<Employee>> collect5 = emp.stream().collect(Collectors.groupingBy(Employee::getAge));

        collect5.forEach((AGE, EMP) -> {
            System.out.println("Age: " + AGE);
            EMP.forEach(e1 -> System.out.println(e1));
        });

        Map<Boolean, List<Employee>> collect6 = emp.stream().collect(Collectors.partitioningBy(e -> e.getAge() > 30));
        collect6.forEach((AGE, EMP) -> {
            System.out.println("Age: " + AGE);
            EMP.forEach(e1 -> System.out.println(e1));
        });

        System.out.println("------------------------------------------");

   // parallel method

    //   employees.stream().filter(e -> e.getAge() > 30).parallel().sorted().map(e->e.getName()).forEach(System.out::print  ``ln);//.forEach(System.out::println);

        employees.stream()
                .filter(e -> e.getAge() > 30)
                .parallel()
                .sorted(Comparator.comparing(Employee::getName))
                .map(e -> e.getName())
                .forEach(System.out::println);

        // collectors joining method

        String countriesString = Arrays.stream(countries).collect(Collectors.joining(", "));

        System.out.println(countriesString);



    }



/*
Java provided new additional package java.util.stream as part of Java 8
This package consists of classes,interfaces and enums which enables functional style prog

Traditional java external iteration
eg:  List<String> maleStudents = new ArrayList<>();
for(Student student : students){
if(student.getGender == "Male"){
maleStudents.add(student.getName);
}
}


Streams internal iteration
eg:  students.stream().map(Student::getGender)
     .filter(gender -> gender.equalsIgnoreCase("Male"))
     .collect(Collectors.toList( n ));
 */



}
