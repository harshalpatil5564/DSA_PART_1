public class RemoveLettersAndHyphen {
    public static void main(String[] args) {
        String s = "-787898";
        char ch[] = s.toCharArray();
for(int i=0; i<s.length(); i++){
    if((s.charAt(i)>='a')&&(s.charAt(i)<='z')||(s.charAt(i)=='-')){
continue;
    }
    else {
        System.out.print(s.charAt(i));
    }
}
    }
}
