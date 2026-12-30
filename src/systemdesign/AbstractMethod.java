package systemdesign;

public class AbstractMethod {

    public static void main(String[] args) {

        String burgerType = "basic";
        String breadType  = "cheese";

       MealFactory mealFactory = new KingBurger();

       Burger burger = mealFactory.createBurger(burgerType);
       GarlicBread garlicBread = mealFactory.createGarlicBread(breadType);

       burger.prepare();
       garlicBread.prepare();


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

    abstract static class GarlicBread{
       abstract void prepare();
    }

    static class BasicGarlicBread extends GarlicBread{

        @Override
        void prepare() {
            System.out.println("Preparing basic garlic bread with butter and garlic");
        }
    }

    static class CheeseGarlicBread extends GarlicBread{
        @Override
        void prepare() {
            System.out.println("Preparing cheese garlic bread with extra cheese and butter");
        }
    }


    static class BasicWheatGarlicBread extends GarlicBread{

        @Override
        void prepare() {
            System.out.println("Preparing basic garlic bread with butter and garlic");
        }
    }

    static class CheeseWheatGarlicBread extends GarlicBread{
        @Override
        void prepare() {
            System.out.println("Preparing cheese garlic bread with extra cheese and butter");
        }
    }



    abstract static class MealFactory{
        abstract Burger createBurger(String type);
        abstract GarlicBread createGarlicBread(String type);
    }

    static class SinghBurger extends MealFactory {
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

        @Override
        GarlicBread createGarlicBread(String type) {
            if(type == "basic"){
                return new BasicGarlicBread();
            }
            else if(type == "cheese"){
                return new CheeseGarlicBread();
            }
            else{
                System.out.println("Invalid Garlic Bread type!!");
                return  null;
            }
        }
    }

    static class KingBurger extends MealFactory {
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

        @Override
        GarlicBread createGarlicBread(String type) {
            if(type == "basic"){
                return new BasicWheatGarlicBread();
            }
            else if(type == "cheese"){
                return new CheeseWheatGarlicBread();
            }
            else{
                System.out.println("Invalid Garlic Bread type!!");
                return  null;
            }
        }
    }
}
