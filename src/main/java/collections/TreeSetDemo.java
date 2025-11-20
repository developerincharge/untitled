package collections;

import java.util.Comparator;
import java.util.Iterator;
import java.util.TreeSet;

class Student1 implements Comparable {
    int sid;
    String sname;
    String scity;
    float marks;
    Student1(int sid, String sname, String scity, float marks) {
        this.sid = sid;
        this.sname = sname;
        this.scity = scity;
        this.marks = marks;
    }
    @Override
    public String toString() {
        return "Student1 [sid=" + sid + ", sname=" + sname + ", scity=" + scity + ", marks=" + marks + "]";
    }
    public int compareTo(Object o) {
        Student s = (Student) o;
        if (this.marks == s.marks) {
            return 0;
        }
        else if(this.marks > s.marks) {
            return 1;
        } else {
            return -1;
        }
    }
}
// We are creating a Comparator in the basis of Student marks.
class StudentMarks implements Comparator {
    public int compare(Object o1, Object o2) {
        Student1 s1 = (Student1) o1;
        Student1 s2 = (Student1) o2;
        if (s1.marks > s2.marks) {
            return 1;
        }
        else if(s1.marks == s2.marks) {
            return 0;
        } else {
            return -1;
        }
    }
}
class StudentName implements Comparator {
    public int compare(Object o1, Object o2) {
        Student1 s1 = (Student1) o1;
        Student1 s2 = (Student1) o2;
        if (s1.sname.charAt(0) > s2.sname.charAt(0)) {
            return 1;
        }
        else if(s1.sname.charAt(0) == s2.sname.charAt(0)) {
            return 0;
        } else {
            return -1;
        }
    }
}
public class TreeSetDemo {
    public static void main(String[] args) {
        // CreatingTreeSet with a comparator which stores the element on the basis of StudentMarksComparator
        TreeSet set = new TreeSet(new StudentMarks());
        set.add(new Student1(101, "Vivek", "Noida", 89));
        set.add(new Student1(102, "Rahul", "Delhi", 78));
        set.add(new Student1(103, "Neha", "Kanpur", 123));
        set.add(new Student1(104, "Amit", "Nagpur", 789));
        System.err.println("----Student Details in Aecending Order on the basis of Student Marks----");
        Iterator iterator = set.iterator();
        while (iterator.hasNext()) {
            System.out.println(iterator.next());
        }
        // CreatingTreeSet with a comparator which stores the element on the basis of StudentNameComparator
        TreeSet set1 = new TreeSet(new StudentName());
        set1.add(new Student1(101, "Vivek", "Noida", 89));
        set1.add(new Student1(102, "Rahul", "Delhi", 78));
        set1.add(new Student1(103, "Neha", "Kanpur", 123));
        set1.add(new Student1(104, "Amit", "Nagpur", 789));
        System.err.println("----Student Details in Aecending Order on the basis of Student Name First Letter ASCII CODE----");
        Iterator iterator1 = set1.iterator();
        while (iterator1.hasNext()) {
            System.out.println(iterator1.next());
        }
    }
}
