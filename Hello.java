import java.io.IOException;
import java.util.*;
import java.util.stream.Stream;


public class Hello {

//     int printName(String name ,String surname){
//        System.out.println("hello " + name +" " + surname);
// return 2;

    public static <object> void main(String[] args) throws IOException {

//        Hello hh =new Hello();
//        hh.printName("dd","aaaaaaa");

        // double f = 5.6;
        //int x = (int)f;
        //System.out.println(x);

        ///byte a = 30;
        //////byte b = 10;

        //System.out.println(a*b);
        // int num1 = 7;
        //int num2 = 5;

        //int result = num1%num2;
        // num1++; // post increment
        //++num1; //pre increment

        // int result = num1++;
        //int result = ++num1;
        //System.out.println(result);

       /* int a = 31;
        int b = 6;

        double x = 821.8;
        double y = 90.8;
        if ((!(a >=b)) || !(x>=y)){
            System.out.println(" not equal " );

        }else {

            System.out.println("equal");
        }
*/
       /* int x = 18;
         if(x>10 && x<=20)
             System.out.println("hello");

         else
             System.out.println("bye");


    }

        */
        /*
        int x = 7111;
        int y = 11;
        int z =2221;

        if (x>=y && x>=z){
            System.out.println(" x is the greater " + x);
        } else if( y>= x&&y>=z){
            System.out.println("y is the greater " + y );
        }else {
            System.out.println("Z is greater " + z);
        }

        System.out.println();


         */

        //  int  n =21233131;
        //String result = (n /2 == 0) ? "Even" : "odd";
        //System.out.println(result);

//switch
/*
        int n = 111111;

        switch (n) {
            case 1:
                System.out.println("monday");
                break;
            case 2:
                System.out.println("february");
                break;
            case 3:
                System.out.println("wednesday");
                break;
            default:
                System.out.println("enter the valid number");


        }

 */
        //for
  /* String name = "hi";
   for ( int i =0 ; i< 100; i ++){
       System.out.println(name);
   }



   */
        //nested loop
        //while for database
        /*
        int i = 1;
        while (i<4){
            System.out.println("hi" + i);
            int j = 1;
            while (j<=3){
                System.out.println("hello");
                j++;

            }
            i++;
        }
        System.out.println("BYE"+ i);
*/
//dowhile
        //int i = 6;
        //do
        //{
        // System.out.println("hi" + i);
        //i++;
        //}  while (i<=4);


        //for

       /* int i ;
        for(i=1; i<=7; i++){
            System.out.println("day " +i);
            for(int j =1; j<= 9; j++){
                System.out.println(" "+(j + 8) + " - " + (j+9));
            }
        }


        */


//    object oriented programming  (oop)

        //object - properties and behaviour

        // class
        // int a,b;
        //a =233;
        //b =3;
      /* Cal cal = new Cal();
       //int result = cal.add(a,b);
        //System.out.println(result);
        cal.playmusic();
        String result = cal.getMeAPen(222);
        System.out.println(result);

        //method overloading
        Calculator calcul = new Calculator();
        int  total = calcul.add(2,4,2);
        System.out.println(total);


        int  total2 = calcul.add(2,4);
        System.out.println(total2);

        double total3 = calcul.add(2);
        System.out.println(total3);




       */
//two dimensional array
        /*
        int num [][] = new int [3][4];



        for (int i = 0;i<num.length; i++){
            for (int j = 0; j<num[i].length; j++){
                num[i][j] = (int)(Math.random() *10);
            }
        }

        System.out.println();

    for(int[] nums : num){

        for (int t : nums){
            System.out.print(t);
        }
        System.out.println();
    }

         */

        //three dimensional
/*
        int num [][][] = new int [3][4][5];



        for (int i = 0;i<num.length; i++){
            for (int j = 0; j<num[i].length; j++){
                for (int k =0;k<num[i][j].length; k++){
                    num[i][j][k] = (int)(Math.random() *10);

                }
            }
        }


        for(int[][] nums : num){

            for (int[] t : nums){
                for (int k : t){
                    System.out.print( " " + k);
                }
                System.out.println();
            }
            System.out.println();
        }


 */
/*
        class Student {
            int rollno;
            String name;
            int marks;

        }

        Student stu = new Student();
        stu.rollno = 22;
        stu.name ="navin";
        stu.marks=83;

        Student stu1 = new Student();
        stu1.rollno = 22;
        stu1.name ="navin";
        stu1.marks=83;

        Student stu2 = new Student();
        stu2.rollno = 22;
        stu2.name ="navin";
        stu2.marks=83;

        Student student[] = new Student[3];
        student[0] = stu;
        student[1] = stu1;
        student[2] = stu2;

     Student[] students ={stu,stu1,stu2};
        for (Student all : students){
            System.out.println(all.rollno + " "+all.name +" " +all.marks);

        }


 */

        //stringbuffer
        //  StringBuffer sb =new StringBuffer("Navin");
        // sb.append(" reddy");

        //System.out.println(sb);
        //String str = sb.toString();


        // Calculator calcu = new Calculator();
        //calcu.show();
        // System.out.println(calcu.name+  " " + calcu.charge);


        //encapsulation
        //Human hu = new Human();
        //hu.setAge(12);
        //hu.setName("navin");
        //System.out.println(hu.getAge());
        //System.out.println(hu.getName());

        //constructor
        // Human hu = new Human(12,"fccc");
        //Human hu2 = new Human(18);
        // System.out.println(hu.getName() +" " + hu.getAge());

        // System.out.println(hu2.getName() +" :: " + hu2.getAge());


        //super = called a constructor of  a super class


        //new A();


        //inheritance


        // access modifiers
        //public = access  from anywhere
        //  private =
        //Inheritance inher = new Inheritance();
        //System.out.println(inher.markss);
        //

        // final
        class C {
            public final void show() {
                System.out.println("in c show");
            }

            public final void add(int a, int b) {
                System.out.println(a + b);

            }
        }

        //class AC extends  C{
/*
        public void  show(){
            System.out.println("by jhon");
        }

        public void addq(int a, int b){
            System.out.println(a+b);
        }

         }

         AC c = new AC();
         c.show();
         c.add(4,5);

 */

        class Laptop {
            String model;
            int price;


            public boolean equals(Laptop that) {

                if (this.model.equals(that.model) && (this.price == that.price))
                    return true;

                else
                    return false;
            }

        }
/*
        Laptop obj1 = new Laptop();
        obj1.model = "lenovo yoga";
        obj1.price = 100;

        Laptop obj2 = new Laptop();
        obj2.model = "lenovo yoga";
        obj2.price = 100;

        boolean result = obj1.equals(obj2);
        System.out.println(result);



 */
//typecasing
        /*
        double d = 2.3;
        int i = (int) d;


        System.out.println(i);


        class A {
            public void show() {
                System.out.println("in A show");
            }
        }

        class B extends A {
            public void show1() {
                System.out.println("in B show");
            }
        }
        //upcasting
        A obj = new B();
        obj.show();

        //downcasting
        B obj1 = (B) obj;
        obj1.show1();

        //wrapper class
        int num = 7;
        Integer num1 = num;  //autoboxing  - store primitive type  object automatically


        int num2 = num1;// auto-unboxing - take out the primitive value form the object
        System.out.println(num2);

        String str = "12";
        int num3 = Integer.parseInt(str);
        System.out.println(num3 * 2);


        int check = 4444;
        String check1 = String.valueOf(check);
        System.out.println(check);

    //abstract- method need to be in abstract class
        // cant create object  class

        class Car{

           // 7.58//public void drive();

            public void playmusic(){

                System.out.println("playing music");
            }


        }

        //Car objc = new Car();
        //objc.playmusic();
        //objc.drive();



        //innerclass
       /* class AB{

       public void show(){
           System.out.println("show in A");
       }

       class ABC{
                public void config(){
                    System.out.println("in class b  ");
                }

            }
        }

        AB ab = new AB();
        AB.ABC abc = ab.new ABC();
        ab.show();
        abc.config();


        */
/*
        abstract class  Q{
            public abstract void show();
            public abstract void config();

        }

        class W extends Q{
            @Override
            public void show() {
                System.out.println("show");

            }

            @Override
            public void config() {

            }
        }

        Q q = new W();
        q.show();


 */
        //interfaces
        /*
        interface   Q{


            int age =44;  // final and static
            String area ="mumbai";

            void show();
            void config();

        }
        interface X{
            void run();
        }

        interface Y{

        }

      class  B implements  Q, X{

             public void show(){

             }

          @Override
          public void config() {

          }

          @Override
           public void run() {

           }
     }

   Q qw = new B();
        qw.show();
        System.out.println(Q.area);  // Q is the interface not with the object




         */

        //enum
        /*
        enum  Status{
            Running,Failed,Pending,Sucess;
        }

        int i = 5;
        Status [] ss =  Status.values();
        for (Status s : ss){
            System.out.println(s + " : " + s.ordinal());
        }

        //enum with if else

      Status s = Status.Pending;

        if(s  == Status.Running){
            System.out.println("all good");
        } else if (s == Status.Failed) {
            System.out.println("Try again");
        } else if (s == Status.Pending) {
            System.out.println("please wait ");
        }else
            System.out.println("Done");


         */
        /*
        enum LLaptop{
            Mackbook(2000),Xps(2200),Surface(),Thinkpad(1800);

             private LLaptop(int price) {
                this.price = price;
                 System.out.println("in laptop" + this.name());

             }

            LLaptop() {
                this.price =2111;
            }

            public int getPrice() {
                return price;
            }

            public void setPrice(int price) {

                this.price = price;

            }

            private int price;


        }
        //LLaptop lap = LLaptop.Mackbook;
        //System.out.println( lap +" : "+ lap.getPrice());

        for (LLaptop lap : LLaptop.values()){
            System.out.println(  lap +" :  "+lap.getPrice());

        }

         */


        //@annotaion

      /*  class A {
            @Deprecated
            public void oldMethod() {
                System.out.println("This method is old");
            }
            @SuppressWarnings("unchecked")
            private void test() {
                ArrayList list = new ArrayList();  // raw type warning suppressed
            }
        }


       */
/*
        class A {
            public void show() {
                System.out.println("A show");
            }
        }

        class B extends A {
            @Override
            public void show() {
                System.out.println("B show");
            }

            public void extra() {
                System.out.println("B extra");
            }


        }


        A a = new B();
        a.show();


        //downcastingB obj1 = (B) a;
       // obj1.extra();

        // a.oldMethod();



 */


        //interfaces
       /* interface  A {
            void  show();

            int numbers = 120;
        }


        class Check implements  A{

            @Override
            public void show() {
                System.out.println("check class");
            }
        }

        A dd =  new Check();
         dd.show();
        System.out.println(dd.numbers);


        */

        //functional interfaces
//        @FunctionalInterface
//        interface  A {
//            void  show(int i , int j);
//
//        }
////
////        class Check1 implements  A{
////
////            @Override
////            public void show() {
////                System.out.println("in check1 show");
////            }
////        }
//
////        A obj = new A(){// anonymous inner class
////           public  void show(){
////               System.out.println("in show A ");
////            }
////        };
////        obj.show();
//


//        //lamda function
//        A obj = (i,j) ->{
//           int  sum = i+ j;
//            System.out.println("in show A "+ sum);
//            System.out.println("in show A " + i);
//
//        };
//        obj.show(1,3);


//        interface  A {
//
//          int  add(int i , int j);
//
//       }
//
//       A obj = new A(){
//            public  int add(int i, int j){
//
//                return i+ j;
//            }
//       };
//
//        int result = obj.add(100,100);
//        System.out.println(result);

//        interface  A {
//
//            int  add(int i , int j);
//
//        }
//
//        A obj = (i, j) -> {
//
//            return  i+j;
//        };
//
//        int result = obj.add(100,100);
//        System.out.println(result);


//        //throw
//        int i = 2;
//        int j = 0;
//        boolean error = false;
//
//
//        try {
//            j = 18 / i;
//            if (j == 0) {
//                throw new ArithmeticException("ewwwwwwwww");
//            }
//            // System.out.println(nums[2]);
//            // System.out.println(str.length());
//
//        }
//        catch (ArithmeticException e) {
//            System.out.println("cannot divide by zero " );
//            error = true;
//        }
//        catch (ArrayIndexOutOfBoundsException e) {
//            System.out.println("index out of bound");
//            error = true;
//
//        }
//        catch (Exception e) {
//            System.out.println("something went wrong: " + e);
//            error = true;
//
//        }
//
//        if (error == false) {   // only print j if no error
//            System.out.println(j);
//        }


//        class  Z {
//            public void show() {
//
//                boolean find = false;
//
//                try {
//                    Class.forName("Inheritance");
//
//                }
//                catch (ClassNotFoundException  e){
//                    System.out.println("cant find the class");
//                    find = true; //also  e.printStackrace()
//
//                }
//                if(find == false){
//                    System.out.println("class found");
//
//                }
//
//            }
//
//        }
//        Z z = new Z();
//        z.show();


//        System.out.println("enter a number");
//        InputStreamReader in = new InputStreamReader(System.in);
//        BufferedReader bf = new BufferedReader(in);


        // String nn = bf.readLine();
        // String nn = bf.readLine();
        // System.out.println(nn);

        //System.setProperty("myProp", "This is my value");

        //  Properties p = System.getProperties();
        //System.out.println("hello world" +  p.getProperty("myProp"));

        // String arg[] = {"dcdc","sdvdsv"};
        //System.out.println("hello " + arg[0]);


//        class XX{
//            static int  a;
//
//            static String name = "ssssssss";
//        }
//
//        System.out.println("helo " + XX.a );

        // final String name = "udemy";


        //System.out.println(name);


        //leet code
//        class Solution {
//            public int[] twoSum(int[] nums, int target) {
//                // Check every pair of numbers
//                for (int i = 0; i < nums.length; i++) {
//                    for (int j = i + 1; j < nums.length; j++) {
//                        if (nums[i] + nums[j] == target) {
//                            return new int[]{i, j}; // Return the indices
//                        }
//                    }
//                }
//                return new int[]{}; // If no solution (won't happen according to problem)
//            }
//        }
//
//        Solution sol = new Solution();
//        int[] nums = {2, 8, 1, 15};
//        int target = 9;
//
//
//        int[] result = sol.twoSum(nums, target);
//        System.out.println("[" + result[0] + ", " + result[1] + "]");


        //thread
//
//        class A extends Thread{
//            public void run(){
//                for (int i = 1; i <=100;i++){
//                    System.out.println("hi");
//                    try {
//                        Thread.sleep(1000);
//                    } catch (InterruptedException e) {
//                        throw new RuntimeException(e);
//                    }
//                }
//            }
//
//        }
//
//        class B extends Thread{
//            public void run(){
//                for (int i = 1; i<100;i++){
//                    System.out.println("hello");
//                    try {
//                        Thread.sleep(10);
//                    } catch (InterruptedException e) {
//                        throw new RuntimeException(e);
//                    }
//                }
//            }
//        }
//
//
//        Runnable obj1 = new A();
//        Runnable obj2 = new B();
//
//
//
//        Thread t1 = new Thread(obj1);
//        Thread t2 = new Thread(obj2);
//
//        t1.start();
//        t2.start();



//        //work with index get list instead collection
//        // can duplicate values
//      //Collection<Integer> nums = new ArrayList<Integer>();
//
//        //sorted for
//        //Collection<Integer> nums = new TreeSet<Integer>();
//
//
//        //not sorted but can't have duplicate values
//       //Set<Integer> nums = new HashSet<Integer>();
//
//
//
//        nums.add(9);
//        nums.add(92);
//        nums.add(38);
//        nums.add(81);
//        nums.add(81);
//
//
////        for (int q : nums){
////            System.out.println(q);
////        }
//
//
//        Iterator<Integer> values = nums.iterator();
//
//        while (values.hasNext()){
//            System.out.println(values.next());
//        }
//        //generics
////        for (int i =0; i<nums.size();i++){
////            System.out.println(nums.get(i));
////
////        }
////     for (int num: nums){
////    System.out.println(num);
////    }
//
//            //lambda
//           // nums.forEach(name -> System.out.println(name));
//


//MAP- collection of key and value pair
//        key  cant repeated  value can
//         keys are set values are list
//        Map <String,Integer>students = new HashMap<String,Integer>();
//        students.put("navin" ,56);
//        students.put("Harsh" ,23);
//        students.put("Sushil" ,67);
//        students.put("Kiran" ,92);
//        students.put("Harsh" ,45);
//
//        students.remove("navin");
//
//for(String key: students.keySet() ){
//    System.out.println((key+ students.get(key)));
//}

        // collection works with wrapper classes not normal
//        Comparator<Integer> com = new Comparator<>(){
//
//            @Override
//            public int compare(Integer i, Integer j) {
//                if (i%10 > j%10)
//                    return 1;
//                else
//                    return -1;
//            }
//            };
//
//        List<Integer> nums = new ArrayList<>();
//
//        nums.add(43);
//        nums.add(12);
//        nums.add(91);
//        nums.add(13);
//        nums.add(12);
//   Collections.sort(nums,com);
//   System.out.println(nums);

//
////using treeset also can use
//        Comparator<Integer> com = new Comparator<>() {
//            @Override
//            public int compare(Integer i, Integer j) {
//                // Compare based on last digit
//                if (i % 10 > j % 10)
//                    return 1;
//                else if (i % 10 < j % 10)
//                    return -1;
//                else
//                    return 0;
//            }
//        };
//
//        // ✅ Pass comparator to TreeSet
//        Collection<Integer> nums = new TreeSet<>(com);
//
//        nums.add(43);
//        nums.add(12);
//        nums.add(91);
//        nums.add(13);
//        nums.add(12);
//
//        System.out.println(nums);




//        System.out.println(nums);
//
//        Collection<Integer>sorted = new TreeSet<>(nums);
//        System.out.println(sorted);
//
//        Collection<Integer>againunsorted = new ArrayList<>(sorted);
//        Collections.shuffle((List<?>) againunsorted);
//
//        System.out.println(againunsorted);


        // string comparator

//        Comparator<String> comm = new Comparator<String>(){
//            public int compare(String s1, String s2){
//                if (s1.length() > s2.length())
//                    return 1;
//                else if (s1.length() < s2.length())
//                    return -1;
//                else
//                    return 0;
//            }
//        };

//        Collection<String> names = new TreeSet<>(comm);
//        names.add("sscss");
//        names.add("s");
//        names.add("ssssccccc");
//        names.add("ssccccccccccccccss");
//        names.add("qc");
//
//        System.out.println(names);



        //list of student for

//        class Students {
//            int age;
//            String name;
//
//            public String toString() {
//                return "Student{" +
//                        "age=" + age +
//                        ", name='" + name + '\'' +
//                        '}';
//            }
//
//            public Students(int age, String name) {
//                this.name = name;
//                this.age = age;
//            }
//        }
//
//        Comparator<Students> cc = new Comparator<Students>() {
//
//            public int compare(Students s1, Students s2) {
//                if (s1.age > s2.age)
//                    return 1;
//                else
//                    return -1;
//            }
//        };
//
//
//        List<Students> stud = new ArrayList<>();
//        stud.add(new Students(21,"Navin"));
//        stud.add(new Students(12,"chicken"));
//        stud.add(new Students(18,"das"));
//        stud.add(new Students(20,"rolex"));
//
//
//        Collections.sort(stud,cc);
//        for (Students s: stud){
//        System.out.println(s);
//        }


//        //stream api
//        List<Integer> nums =  new ArrayList<>();
//        nums.add(2);
//        nums.add(3);
//        nums.add(12);
//
//     Stream <Integer> s1 = nums.stream();
//     Stream<Integer>s2= s1.filter(n-> n%2==0);
//     Stream<Integer>s3 = s2.map(n-> n  = n*2);
//
//       s3.forEach(q -> System.out.println(q));






//LVTI - local variable type inference

        Hello hh = new Hello();
        var a = 8;


// ArrayList<Integer> obj = new ArrayList<>();
//        obj.add(2);
//        obj.add(42);
//        obj.add(55);
//        obj.add(552);
//
//        for (Integer q: obj){
//            System.out.print(q + " ");
//        }

//
//        int nums[] = new int[10];
//        for (int s : nums){
//        System.out.println(s);

//        var numsa = new int[10];
//            for (int s : numsa){
//                System.out.println(s);
//}


        //record class

    }

    //sealed class
    //final //sealed //nonsealed
    sealed class Q extends Thread implements Cloneable permits W,E{

    }

    final class W extends  Q{

    }

    final class E extends Q{

    }

    sealed interface X permits Y{

    }

    non-sealed  interface Y extends X{

    }

}