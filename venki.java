class Odoo{
    String LinkUrl(String url){
        return url;
    }
}

public class venki{
    public static void main(String args[]){
        System.out.println("First time using GIT in vsCode");
        Odoo od = new Odoo();
        String ans = od.LinkUrl("ODOO.com.in");
        System.out.println(ans);
    }
}