package basic;

public class InputDemo {

        public static void main(String[] args) {
            String name = args[0];
            int age=Integer.parseInt(args[1]);
            double salary = Double.valueOf(args[2]);
            System.out.println("name" + name);
            System.out.println("age" + age);
            System.out.println("salary" + salary);

        }

}
