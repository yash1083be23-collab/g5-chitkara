public class engine{

   String name;
   

   engine(String name){
      this.name=name;
      

   }


   public void enginename(){
      System.out.println("it's from engine"+this.name);

      
   }
   @Override
    public String toString() {
        return this.name;
}}