package core.compare;

//  using comparable instead of comparator
class MyStudent implements Comparable<MyStudent> {
    int rollNo;
    String name;

    MyStudent() {}  // no-arg constructor for comparator

    MyStudent(int rollNo, String name) {
        this.rollNo = rollNo;
        this.name = name;
    }

    @Override
    public int compareTo(MyStudent o) {
        return this.name.compareTo(o.name);
    }
}
