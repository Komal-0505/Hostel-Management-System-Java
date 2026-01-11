public class Student {
    int id;
    String name;
    String course;
    int roomNo;

    public Student(int id, String name, String course, int roomNo) {
        this.id = id;
        this.name = name;
        this.course = course;
        this.roomNo = roomNo;
    }

    public void displayStudent() {
        System.out.println(id + "\t" + name + "\t" + course + "\tRoom: " + roomNo);
    }
}
