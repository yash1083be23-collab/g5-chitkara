public class car{

    String maintain;
    engine enginenew;

    car(String maintain,String enginename){

        this.maintain=maintain;
        this.enginenew=new engine(enginename);

    }

    void starts(){
        System.out.println("this part is from tge cra so ....we weweeeew weweee!");
        System.out.println(this.enginenew);
    }

}