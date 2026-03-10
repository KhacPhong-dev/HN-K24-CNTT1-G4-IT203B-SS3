package datetime;
import java.time.*;
import java.util.*;
import java.util.stream.Stream;

public class Main {
    public static void main(String[] args) {
        Date date = new Date();
        System.out.println(date);

        LocalDate today = LocalDate.now();
        LocalTime time = LocalTime.now();
        LocalDateTime datetime = LocalDateTime.now();
        ZonedDateTime zonedDateTime = ZonedDateTime.now();
        System.out.println("Today: " + today);
        System.out.println("Time: " + time);
        System.out.println("DateTime: " + datetime);
        System.out.println("ZonedDateTime: " + zonedDateTime);

        LocalDate bornIn = LocalDate.of(2006, 3, 4);
        Period age = Period.between(bornIn, today);
        System.out.println("Age: " + age.getYears() + " years, " + age.getMonths() + " months, " + age.getDays() + " days");
        LocalDate nextDate = bornIn.plusDays(100);
        System.out.println(nextDate);


        Optional<Integer> op1 = Optional.empty();
        Optional<Integer> op2 = Optional.of(10);
        Optional<Integer> op3 = Optional.ofNullable(null);

        if (op3.isPresent()) {
            System.out.println(op3.get());
        }
        //lấy trực tiếp giá trị nếu nó tồn tại hoặc bị 1 giá trị chỉ định
        Integer value = op3.orElse(100);
        Integer value2 = op3.orElseThrow(() -> new RuntimeException("Giá trị không tồn tại"));        // lấy trực tiếp giá trị hoắ ném ngoại lệ


        //ví dụ
        List<Integer> randomList = Stream.generate(()-> new Random().nextInt(401) - 200).limit(10).toList();

        Integer max = randomList.stream().max(Integer::compareTo).orElse(Integer.MIN_VALUE);
        //tìm ra giá trị đầu tiên chia hết cho 3 trong dnah sách
        Integer firstDivisibleBy3 = randomList.stream().filter(value1 -> value1 % 3 == 0).findFirst().orElse(null);
    }
}
