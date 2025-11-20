package comparatorcomparable;

public class Employee implements Comparable {
    private int id;
    private String name;
    private int age;

    public Employee(int id, String name, int age) {
        this.id = id;
        this.name = name;
        this.age = age;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", age=" + age +
                '}';
    }

    @Override
    public int compareTo(Object o) {
//        Employee e = (Employee) o;
//        if(this.getId() == e.getId()){
//            return 0;
//        }else if(this.getId() > e.getId()){
//            return -1;
//        }else {
//            return 1;
//        }
       // return Integer.compare(this.id, o.id);
        return 0;
    }
}
