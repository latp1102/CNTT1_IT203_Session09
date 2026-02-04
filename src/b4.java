public class b4 {
    public static class Animal{
        public void sound(){
            System.out.println("Animal");
        }
    }
    public static class Dog extends Animal{
        @Override
        public void sound(){
            System.out.println("Dog");
        }
        public void run(){
            System.out.println("Doggo");
        }
    }
    public static void main(String[] args) {
        Animal animal = new Dog();
        animal.sound();
        if(animal instanceof Dog){
            Dog dog = (Dog) animal;
            dog.run();
        }

    }
}
