// super
public class Main {
    public static void main(String[] args) {
        Person person = new Person("aaa", 19);
        System.out.println(person.toString());
        Student s = new Student("Xiao Ming", 12, 89);
        System.out.println(s.toString());
        System.out.println(person.toString());
        System.out.println("Hello Git");
        System.out.println("Hello Git2");
        System.out.println("Hello Git33");
        System.out.println("master test");
        System.out.println("Hello Git44");
        System.out.println("push Test");
        System.out.println("push Test2");
        System.out.println("pull Test");
    }
}

class Person {
    protected String name;
    protected int age;

    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    @Override
    public String toString() {
        return "Person{" +
                "name='" + name + '\'' +
                ", age=" + age +
                '}';
    }
}

class Student extends Person {
    protected int score;

    public Student(String name, int age, int score) {
        super(name, age); // 调用父类的构造方法Person(String, int)
        this.score = score;
    }

    public int getScore() {
        return score;
    }

    public void setScore(int score) {
        this.score = score;
    }

    @Override
    public String toString() {
        return "Student{" +
                "score=" + score +
                ", name='" + name + '\'' +
                ", age=" + age +
                '}';
    }
}
