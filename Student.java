public class Student {
    private String name;
    private int age;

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

    public static void main(String[] args) {
        Student obj = new Student();

        obj.setName("pavan shakthi");
        obj.setAge(20);

        System.out.println("NAME: " + obj.getName());
        System.out.println("AGE: " + obj.getAge());
    }
}