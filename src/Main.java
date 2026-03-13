import Student.Student;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
    // to see how IntelliJ IDEA suggests fixing it.
    List<Student> students = new ArrayList<>();

    Student s1 = new Student(20, "Indu");
    Student s2 = new Student(12, "Indu");
    Student s3 = new Student(25, "Indu");

    students.add(s1);
    students.add(s2);
    students.add(s3);

    Comparator<Student> comparator = (Student o1, Student o2) -> o1.age > o2.age?1:-1;

    //below lines can be written as above as it is lambda expression
//    Comparator<Student> comparator = new Comparator<Student>() {
//        public int compare(Student o1, Student o2) {
//            if (o1.age > o2.age) {
//                return 1;
//            } else {
//                return -1;
//            }
//        }
//
//    };
//

            Collections.sort(students,comparator);
            for(
        Student student :students)

        {
            System.out.println(student);
        }
    }



