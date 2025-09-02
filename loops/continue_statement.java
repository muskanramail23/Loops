package loops;
// labels are giving name to our loop
// in this code myloop is label
public class continue_statement {
    public static void main(String[] args) {
        int num ;
        for(num = 1 ; num < 50 ; num++){
            if(num % 3 == 0){
                continue ;
            }
            System.out.println(num);
     }
//        int num = 1;
//        while(num <= 50 ){
//            if(num % 3 == 0){
//                num++;
//               continue;
//                }
//            System.out.println(num);
//            num++;
        }
    }
