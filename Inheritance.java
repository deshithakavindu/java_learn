public class Inheritance {
   int marks = 20 ;

   //private int markss =11;

    class A {
        public void show() {
            System.out.println("in A show");
        }

        public void config(){
            System.out.println("in a config");
        }
    }

    class B  extends A{
        @Override
        public void show() {
            System.out.println("in B show");
        }
    }

    public static void main(String[] args) {
        Inheritance outer = new Inheritance(); // create outer class object



        B b = outer.new B();
        b.config();// create object of inner class B
        b.show();
    }
}
