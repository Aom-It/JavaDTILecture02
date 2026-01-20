//Access Modifier of class -> default,public
//Access Modifier of member -> default,public,private,protected
package info.thailand;

public class myclass01 {
    //องค์ประกอบของคลาส member of class มี 2 อย่าง ---------------
    //data member (data,field,attribute,property) = ตัวแปรประเภทหนึ่ง
    int dataA = 0;
    public int dataB = 0;
    private int dataC = 0;
    protected int dataD = 0;

    //method member //ฟังก์ชันแบบหนึ่ง ---------------
    void met1() {
        int score = 0;//ตัวแปร
    }

    public void met2(){ }
    private void met3(){ }
    protected void met4(){ }
}
