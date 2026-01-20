package info.thailand;

public class myclass04 {
    //member of class
    //data member
    //method member

    //constructor เขียนเหมือน method แต่ชื่อเดีบวกะชทาอตลาส และไม่มี ReturnType -------
    //แต่ยังคงมี Access modifier อยู่
    //กรณีที่ 1 class ที่มี constructor มากกว่า 1 ตัว เราเรียกว่า overloading constructor
    myclass04(){
        System.out.println("4444");
    }

    public myclass04(int x){
        System.out.println("bbbb");
    }

    //inner class--------
    class eiei{

    }
}
