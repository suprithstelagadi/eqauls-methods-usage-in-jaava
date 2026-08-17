package equals;

public class Pen {
    int a;
    String name;

    Pen(int a , String name){
        this.a = a;
        this.name = name;
    }

    @Override
    public boolean equals(Object obj){

        if(obj instanceof Pen){
            Pen p = (Pen)obj;

            if(this.a == p.a){
                return true;
            }
       
        }

        return false;
    }


    public static void main(String[] args) {
        Pen p1 = new Pen(1, "black");

        Pen p2 = new Pen(2, "blue");

          Pen p3 = new Pen(2, "blue");
            Pen p4 = new Pen(3, "red");

          System.out.println(  p1.equals(p4)  );   //1 == 3   ans false


          System.out.println(p2.equals(p3));   // 2 ==2 true

    }
}
