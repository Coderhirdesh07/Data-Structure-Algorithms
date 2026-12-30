package systemdesign;

public class SimpleFactory {
    public static void main(String[] args) {
        String type = "standard";

        BurgerFactory f1  = new BurgerFactory();

        Burger burger = f1.createBurger(type);

        burger.prepare();

    }

     abstract static class Burger{

         abstract void prepare();
     }

    static class BasicBurger extends  Burger{
        @Override
        void prepare(){
            System.out.println("Preparing basic burger with bun, patty and ketchup");
        }
    }

   static class StandardBurger extends  Burger{
        @Override
        void prepare(){
            System.out.println("Preparing standard burger with bun, cheese, patty and lettuce");
        }

    }

    static class PremiumBurger extends  Burger{
        @Override
        void prepare(){
            System.out.println("Preparing premium burger with gourmet bun, cheese, premium patty , lettuce and secret sauce");
        }

    }


    static class BurgerFactory{
        public Burger createBurger(String type){
            if(type == "basic"){
                return new BasicBurger();
            }
            else if(type == "standard"){
                return new StandardBurger();
            }
            else if(type == "premium"){
                return new PremiumBurger();
            }
            else{
                System.out.println("Invalid Burger type!!");
                return  null;
            }
        }
    }
}
