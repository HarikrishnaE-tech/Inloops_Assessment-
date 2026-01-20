public class DuplicateDetector {


    public static  void main(String [] args){
        String[] usernames={"admin", "user1", "guest", "admin", "staff"};

        System.out.println(DuplicateDetector.duplicateValidate(usernames));


    }
   public static String  duplicateValidate(String[] usernames){
        for(int i=0;i<usernames.length;i++){
            for(int j=i+1;j<usernames.length;j++){
                if(usernames[i].equals(usernames[j])){
                    return "Duplicate Found"+" "+usernames[i];
                }
            }
        }
        return "no duplicate found";
   }




}
