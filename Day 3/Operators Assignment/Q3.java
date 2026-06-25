public class Q3 {
    public static void main(String[] args) {
        //take two value performaning operation
         double variable_1= 66;
         double variable_2=67;
         
         double temp=0; //here storing value use these

         //swaping of number using third variable
        temp=variable_1 + variable_2;
        
        variable_1=temp-variable_1;

        variable_2= temp-variable_2;    

        System.out.println("Value fist = " + variable_1);
        System.out.println("Value second = " + variable_2);

    }
}
