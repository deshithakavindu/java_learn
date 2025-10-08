//encapsulation
public class Human {
    private int age;
    private String name ;

    public Human(int age, String name) {
        this.age = age;
        this.name = name;
    }

//public Human() {
      //  name="navin";
       //age=12;
    //}
   // public Human(int a , String n){
     //   age = a;
       // name = n;
    //}

    public Human(int age) {
        this.age = age;
        name ="qqqqqqqqqqqqqqqqqqqqqqqqqqqqqqqqqqqqqq";

    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        this.age = age;
    }



    public int getAge(){
        return age;
    }

}
