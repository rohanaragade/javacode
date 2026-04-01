@FunctionalInterface
interface SportsPerson {
    String fav(String name, String team);
}

public class ReturnLambda {
    public static void main(String[] args) {
        SportsPerson s1 = (name,team)->{
            return name+" -- "+team;
            }
        ;

        String result = s1.fav("Dhoni", "India");
        System.out.println(result);


        SportsPerson s2 = (name,team)->{
            String ans = "The fav player is "+name+" and he is from";
            return ans+" "+team;
            }
        ;

        String result1 = s2.fav("Kohli", "India");
        System.out.println(result1);
    }
}
