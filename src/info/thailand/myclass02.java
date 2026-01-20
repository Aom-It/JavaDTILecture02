package info.thailand;

public class myclass02 {
    //ประเภทของmethod(เหมือนประเภทของฟังก์ชัน)
    //no parameter no return
    public void metA(){
        System.out.println("aaaa");
    }

    //have parameter no return
    public void metB(String fname,String lanme,int age ){
        System.out.println("ชื่อ " + fname + " " + lanme);
        System.out.println("อายุ " + age + " ปี ");
    }

    //no parameter has return
    public String metC(){
        return "wowo Wow";
    }
    //have parameter has return
    public int sum3Number(int n1, int n2, int n3){
        int sum = n1 + n2 + n3;
        return sum;
    }

}
