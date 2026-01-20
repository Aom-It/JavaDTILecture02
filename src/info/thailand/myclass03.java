package info.thailand;

public class myclass03 {
    //overloading Method
    public static void showData(){ }

    public static void showData(int x){ }

    public static void showData(double y){ }

    public static void showData(int a , int b){ }

    public static void main(){
        showData();
        showData(30);
        showData(50.33);
    }
}
