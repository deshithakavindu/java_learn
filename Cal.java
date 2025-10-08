   class Cal {


     private int add(int a, int b) {


         int total = a + b;
         return total;

     }

     public void playmusic() {
         System.out.println("playing music...");

     }

     public String getMeAPen(int cost) {
         if (cost >= 10) {
             return "pen";
         }else {
             return "Nothing";
         }
     }



}

