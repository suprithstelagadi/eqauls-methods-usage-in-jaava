package equals;

public class Pancard {
    String pnum;
    String name;

    public Pancard(String pnum, String name) {
        this.pnum = pnum;
        this.name = name;

    }

    public boolean equals(Object obj) {
        if (obj instanceof Pancard) {
            Pancard pn = (Pancard) obj;

            if (this.pnum.equalsIgnoreCase(pn.pnum)) {
                return true;
            }
        }

        return false;
    }

    public static void main(String[] args) {
        Pancard p1 = new Pancard("wesana123", "sana");

        Pancard p2 = new Pancard("weraju1323", "raju");

        Pancard p3 = new Pancard("wesam1234", "sam");

        Pancard p4= new Pancard("wesana123", "sana");

        System.out.println(p1.equals(p4));   // true wesana123 == wesana123  


        System.out.println(p2.equals(p3));  // false  weraju1323   == wesam1234

    }
}
