class Student {

 

    String name;

    int age;

 

    Student(String name, int age) {

        this.name = name;

        this.age = age;

    }

 

    void display() {

        System.out.println("Name: " + name);

        System.out.println("Age: " + age);

    }

}

 

public class Main {

 

    public static void main(String[] args) {

 

        Student s1 = new Student("Harshan", 19);

        Student s2 = new Student("Rohit", 20);

        Student s3 = new Student("Ram Charan", 19);

 

        s1.display();

        s2.display();

        s3.display();

    }

}

Main.class file:

public class Main {

   public Main() {

   }

 

   public static void main(String[] var0) {

      Student var1 = new Student("Harshan", 19);

      Student var2 = new Student("Rohit", 20);

      Student var3 = new Student("Ram Charan", 19);

      var1.display();

      var2.display();

      var3.display();

   }

}

