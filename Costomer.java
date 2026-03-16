package Logic;

public class Costomer {
Builder builder;

//String builder;
    //int choice;
void build(int choice){
    if(choice == 1){
    System.out.println("building  1BHK"+this.builder);
}
    else if(choice == 2){
        System.out.println("building 2BHK"+ builder);
    }
else if(choice == 3){
    System.out.println(" building 3BHK");
}
else{
    System.out.println("empty land");
}

}

  Builder getBuilder(){
    return this.builder;

 }  
  void setBuilder(String builder){
    this.builder= builder;
  }

 
}
