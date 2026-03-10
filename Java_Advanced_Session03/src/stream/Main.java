package stream;

import java.sql.SQLOutput;
import java.util.*;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class Main {
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>();
        list.add(1);
        list.add(2);
        list.add(3);

        for (Integer value : list) {
            if (value == 2) {
                list.remove(value);
            }
        }
        System.out.println(list);


        Iterator<Integer> iterator = list.iterator();
        while (iterator.hasNext()) {
            Integer value = iterator.next();
            if (value == 2) {
                iterator.remove();
            }
        }
        System.out.println(list);

        // tạo stream : array, collection
        int[] arr = {1, 2, 3, 4, 5};
        IntStream streamInt = Arrays.stream(arr);
        Stream<Integer> stream2 = list.stream();
        // thao tác trung gian: sorted, filter, map, flatMap, distinct, limit
        IntStream stream3 = streamInt.filter(value -> value % 2 == 0);

        // Thao tác đầu cuối: sum, forEach, reduce, count, findFirst, findAny, collect, min, max, average, anyMatch, allMatch, noneMatch
        OptionalDouble average = stream3.average();
        System.out.println("Avg: " + average.getAsDouble());
        // ví dụ:
        // Tạo 1 list 1000 số nguyên ngẫu nhiên từ -200 đến 200
        //1. lọc và in các số nguyên dương ra màn hình
        //2. loại bỏ các số trùng lặp
        //3. sắp xếp các số theo thứ tự từ lớn đến bé
        //4. tính min max
        //5, tính tổng của tất cả các phần tử
        //6. kiểm tra giá trị n nhập vào có tồn tại trong danh sách không
        //7. chuyển các số âm thành số đối của nó
        List<Integer> randomList = Stream.generate(()-> new Random().nextInt(401) - 200).limit(1000).toList();
        //1
        randomList.stream().filter(value -> value > 0).forEach(integer -> System.out.print(integer + ", "));
        //2
        List<Integer> distinctList = randomList.stream().distinct().toList();
        System.out.println("\ndistinctList: " + distinctList);
        //3
        randomList.stream().sorted(Comparator.reverseOrder()).forEach(integer -> System.out.print(integer + ", "));
        //4
        Integer min = randomList.stream().min(Comparator.comparingInt(o -> o)).get();
        Integer max = randomList.stream().max(Comparator.comparingInt(o -> o)).get();
        System.out.println("\nmin: " + min);
        System.out.println("max: " + max);
        //5
        Integer sum = randomList.stream().reduce(0, Integer::sum);
        System.out.println("sum: " + sum);
        //6
        boolean isExist = randomList.stream().anyMatch(value -> value == 100);
        System.out.println("Số 100 có tồn tại trong danh sách không? " + isExist);
        //7
        List<Integer> mapInteger = randomList.stream().map(value -> value < 0 ? -value : value).toList();
        System.out.println("mapInteger: " + mapInteger);
    }
}
