import java.util.Optional;

public class OptionalClassAray {
    public static void main(String[] args) {
        Integer num[] = new Integer[5];
        num[2]= 90;
        System.out.println(num[2]);

        // Optional<Integer> no = Optional.of(num[3]);
        // if(no.isPresent()){
        //     System.out.println(no.get());
        // }else{
        //     System.out.println(no.orElse(89));
        // }

     Optional<Integer> no = Optional.ofNullable(num[1]);
        if(no.isPresent()){
            System.out.println(no.get());
        }else{
            System.out.println(no.orElse(89));
        }

    }
}
