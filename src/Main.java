import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        // Chuỗi phương thức hoạt động trơn tru
        int tong = new A().setInt(10).plus(1,2);

        System.out.println(tong);
        A a = new A().setInt(10);
        a.display();
    }
}

class A {
    int a;

    A setInt(int a){
        this.a = a;
        return this;
    }

    void display(){
        System.out.println(a);
    }

    int plus(int a, int b){
        return this.a + a+b;
    }
}