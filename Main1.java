package Logic;

public class Main {
    public static void main(String[] args) {
        Builder builder1 = new Builder();
        Builder builder2 = new Builder();
        // Builder builder3 = new Builder(); // Commented out in original image

        // BuilderContract builder = new Builder(); // Commented out in original image

        builder1.setName("builder1");
        builder2.setName("builder2");
        // builder.setName("builder"); // Commented out in original image

        // CostumerContract contract1 = new Contract(); // Commented out in original image

        Costomer Customer = new Costomer();
        Customer.setBuilder(builder2);
        Customer.getBuilder().build(2);
    }
}package Logic;

public class Costomer extends CostomerContract {
    Builder builder;
    // String builder; // Commented out in original image

    Builder getBuilder() {
        return this.builder;
    }

    void setBuilder(Builder builder) {
        this.builder = builder;
    }

    // int choice; // Commented out in original image
    void build(int choice) {
        if (choice == 1) {
            System.out.println("building 1BHK");
        } else if (choice == 2) {
            System.out.println("building 2BHK");
        } else if (choice == 3) {
            System.out.println("building 3BHK");
        } else {
            System.out.println("empty land");
        }
    }
}package Logic;

public class Builder extends BuilderContract {
    String name;

    String getName() {
        return this.name;
    }

    void setName(String name) {
        this.name = name;
    }
}package Logic;

public class Builder extends BuilderContract {
    String name;

    String getName() {
        return this.name;
    }

    void setName(String name) {
        this.name = name;
    }
}package Logic;

abstract class CostomerContract {
    abstract Builder getBuilder();
    abstract void setBuilder(Builder builder);
    abstract void build(int choice);
}package Logic;

abstract class BuilderContract {
    abstract String getName();
    abstract void setName(String name);
}

