

public class LastWordLength_nologic {

    public static void main(String[] args) {
        String str = "Hello Jc";
        String[] ch = str.split(" ");
        String right = ch[ch.length - 1];

        System.out.println(right.length());

    }

}