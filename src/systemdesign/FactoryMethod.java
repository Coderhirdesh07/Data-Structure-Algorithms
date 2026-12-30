package systemdesign;

public class FactoryMethod {
    public static void main(String[] args) {

        String type = "basic";
        BurgerFactory myFactory = new KingBurger();
        Burger burger = myFactory.createBurger(type);
        burger.prepare();

    }

    abstract static class Burger{

        abstract void prepare();
    }

    static class BasicBurger extends Burger {
        @Override
        void prepare(){
            System.out.println("Preparing basic burger with bun, patty and ketchup");
        }
    }
    static class BasicWheatBurger extends Burger {
        @Override
        void prepare(){
            System.out.println("Preparing basic burger with bun, patty and ketchup");
        }
    }

    static class StandardBurger extends Burger {
        @Override
        void prepare(){
            System.out.println("Preparing standard burger with bun, cheese, patty and lettuce");
        }
    }
    static class StandardWheatBurger extends Burger {
        @Override
        void prepare(){
            System.out.println("Preparing standard burger with bun, cheese, patty and lettuce");
        }
    }

    static class PremiumBurger extends Burger {
        @Override
        void prepare(){
            System.out.println("Preparing premium burger with gourmet bun, cheese, premium patty , lettuce and secret sauce");
        }

    }
    static class PremiumWheatBurger extends Burger {
        @Override
        void prepare(){
            System.out.println("Preparing premium burger with gourmet bun, cheese, premium patty , lettuce and secret sauce");
        }

    }

    abstract static class BurgerFactory{
        abstract Burger createBurger(String type);
    }

    static class SinghBurger extends BurgerFactory {
        @Override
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

    static class KingBurger extends BurgerFactory {
        @Override
        public Burger createBurger(String type){
            if(type == "basic"){
                return new BasicWheatBurger();
            }
            else if(type == "standard"){
                return new StandardWheatBurger();
            }
            else if(type == "premium"){
                return new PremiumWheatBurger();
            }
            else{
                System.out.println("Invalid Burger type!!");
                return  null;
            }
        }
    }
}
