package Test;

public class Test{
    public static void main(String[] args){
        Integer a = 200;
        Integer b = 200;
        System.out.println(a==b);
        System.out.println(a);
        System.out.println(b);
        Integer c = 100;
        Integer d = 100;
        System.out.println(c==d);
        System.out.println(c);
        System.out.println(d);

        String s = "15";
        a = (int)s;
        a = 15;
        float e = (float)a;
        a = Integer.parseInt(s);
    }


    public static void print(int[] arr){
        for(int i : arr)
            System.out.print(i+" ");
        System.out.println();
    }
}
