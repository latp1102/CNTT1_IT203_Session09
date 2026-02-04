public class b1 {
    static class Person{
        private String name;
        private int age;
        public Person(String name, int age){
            this.name = name;
            this.age = age;
        }
        public void display(){
            System.out.println("Họ tên: " + name);
            System.out.println("Tuổi: " + age);
        }
    }
    static class Student extends Person{
        private String id;
        private double avg;
        public Student(String name, int age, String id, double avg){
            super(name, age);
            this.id = id;
            this.avg = avg;
        }
        @Override
        public void display(){
            super.display();
            System.out.println("Id: " + id);
            System.out.println("Điểm TB: " + avg);
        }
        public static void main(String[] args) {
            Student s1 = new Student("A", 20, "SV002", 9.0);
            s1.display();
        }
    }
}
