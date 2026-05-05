package EmployeeManagementSystem;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Temp {

    public static void main(String[] args) {
        List<Integer> evensN = Stream.iterate(0, element -> element + 1).peek(System.out::println)
                .filter(i1 -> i1 % 2 == 0).limit(10).collect(Collectors.toList());

        System.out.println(evensN);

//        0/p:-
//        0
//        1
//        2
//        3
//        4
//        5
//        6
//        7
//        8
//        9
//        10
//        11
//        12
//        13
//        14
//        15
//        16
//        17
//        18
//                [0, 2, 4, 6, 8, 10, 12, 14, 16, 18]

    }
}
