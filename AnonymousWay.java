@FunctionalInterface

interface functionalInter{
    void fanMovie(String name);

}

public class AnonymousWay {

    public static void main(String[] args) {
        functionalInter f1 = new functionalInter() {
            public void fanMovie(String name){
                System.out.println("My fav movie is: "+name);
            } 
        };

        f1.fanMovie("Animal");
        
    }
}
