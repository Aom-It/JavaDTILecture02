package th.ac.sau.dti;

public class DtiMain {
    public static void main() {
        //การสร้าง obj / instance of class มี2 วิธี
        //วัธีที่ 1 2 ชั้นตอน
        Square obj1; // ประกาศชื่อ obj, define , instance
        obj1 = new Square(); //เอาชื่อประกาศมาสร้างเป็น obj/instance ด้วย new

        //วิธีที่ 2 ขั้นตอนเดียว
        Square obj2 = new Square();

        obj1.widths = 10;
        obj1.longs = 20;
        obj1.calSquareArea();
        obj1.showSquareArea();


        obj1.widths = 150;
        obj1.longs = 250;
        obj1.calSquareArea();
        obj1.showSquareArea();


        obj2.widths = 11;
        obj2.longs = 22;
        obj2.calSquareArea();
        obj2.showSquareArea();

    }
}
