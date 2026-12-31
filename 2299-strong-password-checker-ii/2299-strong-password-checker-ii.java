class Solution {
    public boolean strongPasswordCheckerII(String password) {
       int digit =1, lc=1, up=1, sc=1;
       for(int i =0;i<password.length();i++){
         char c=password.charAt(i);
        if(c >='0' && c <='9'){
            digit=0;
        }
        else if(c >='a'&& c <='z'){
            lc=0;
         }
        else if(c >='A'&& c <='Z'){
            up=0;
         }
        else{
            sc=0;
         }
       }
      
       if(password.length()<8){
        return false;
       }
       for(int i =0;i<password.length()-1;i++){
        if(password.charAt(i)==password.charAt(i+1)){
            return false;
        }
       }
       int result =digit+lc+up+sc;
       if(result == 0){
        return true;
       }else{
        return false;
       }
    }

}
