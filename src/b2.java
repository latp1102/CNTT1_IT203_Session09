public class b2 {
    static class Aimal{
        public void sound(){
            System.out.println("hello");
        }
    }
    static class Dog extends Aimal{
        @Override
        public void sound(){
            System.out.println("Dog");
        }
    }
    static class Cat extends Aimal{
        @Override
        public void sound() {
            System.out.println("Cat");
        }
    }
    public static void main(String[] args) {
        Aimal a1 = new Dog();
        a1.sound();
        Aimal a2 = new Cat();
        a2.sound();
    }
}
