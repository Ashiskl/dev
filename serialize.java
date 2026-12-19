
import java.io.*;

class Student implements Serializable {
    private static final long serialVersionUID = 1L;

    int id;
    String name;

    Student(int id, String name) {
        this.id = id;
        this.name = name;
    }
}

public class serialize {
    public static void main(String[] args) throws Exception {

        Student s1 = new Student(101, "Ashis");

        ObjectOutputStream out = new ObjectOutputStream(
            new FileOutputStream("student.txt")
        );

        out.writeObject(s1);
        out.close();

        System.out.println("Data stored in student.txt");

        ObjectInputStream in = new ObjectInputStream(
            new FileInputStream("student.txt")
        );

        Student s2 = (Student) in.readObject();
        in.close();

        System.out.println("ID: " + s2.id);
        System.out.println("Name: " + s2.name);
    }
}
