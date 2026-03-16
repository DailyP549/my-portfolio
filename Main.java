package Logic;
import Logic.Builder.B;

public class Main {
    public static void main(String[] args) {
        
Builder builder1 = new Builder();
Builder builder2 = new Builder();   
Builder builder3 = new Builder();
//BuilderContract builder4 = new Builder();
builder1.display();
builder1.setName("builder1");
builder2.setName("builder2");
builder3.setName("builder3");

CostumerContract contract1 = new Contract();
Costomer Customer = new Costomer();
Customer.setBuilder(builder2);
Customer.getBuilder().build(2);

B b1= new B();
b1.setName("b1");










    }
}
