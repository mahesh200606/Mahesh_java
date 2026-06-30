public class UpdateReturnPerson {
    static class Person {
        String name;
        int age;
        Person(String n,int a) {
            name=n;
            age=a;
        }
    }
    static Person update(Person p) {
        p.age++;
        return p;
    }
    public static void main(String[] args) {
        Person p=update(new Person("Kiran",20));
        System.out.println(p.name+" "+p.age);
    }
}
