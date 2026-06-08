public class OopsBasic{
   static class Product{
        String name;
        Integer price;
        Integer stock;
    }
    public static void main(String args[]){
        Product mug=new Product();
        Product shampoo=new Product();
        mug.name="Ceremic";
        mug.price=19;
        mug.stock=2;
        System.out.println(mug.name);
        shampoo.name="Clinic plus";
        shampoo.price=23;
        shampoo.stock=34;
        System.out.println(shampoo.name);
    }
}