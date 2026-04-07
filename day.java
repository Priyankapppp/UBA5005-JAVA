import java.lang.StringBuilder;
public class day {
    public static void main(String[] args) {
        String str="hello";
        str += "world";
        StringBuilder d=new StringBuilder("hello");
        d.append("world");
        System.out.println(str);6                                                                                                                                                                                                                                                                                                                                                                                                                                                              
        System.out.println((d));
String s ="esther";
        s+="anand";
        StringBuilder s1=new StringBuilder("esther");
        //s1.append("anand");
        s1.insert(6,"java");
        s1.replace(6,11,"universe");
        //s1.reverse();
       String result=s1.toString();
      // s1.setCharAt(0,'A');


       char c= s1.charAt(7);
       
        System.out.println(s);

        System.out.println(result);
        System.out.println(c);
        System.out.println(s1);

    }
}