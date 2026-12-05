class Solution {
    public String resultingString(String s) {
        
        
        
       StringBuilder sb = new StringBuilder(""); // we will treat sb as stack 

       for(char ch:s.toCharArray()){

        if(sb.length()>0){

            int top = sb.charAt(sb.length()-1); // we know element remove from top of stack 

            int diff = Math.abs(ch-top);

            if(diff==1 || diff==25){
                sb.deleteCharAt(sb.length()-1); // remove the top character from stack 

                continue;
            }

        }

        sb.append(ch);

       }

       return sb.toString();






//         for(int i=0;i<s.length()-1;i++){
            
//              while(s.charAt(i)-'a'+1 == s.charAt(i+1)-'a'    || s.charAt(i)-'a' == s.charAt(i+1)-'a'+1 ){
                 
//                  s= s.substring(0,i) + s.substring(i+2);
                 
//                  if(s.length()==1){
//                   return s;
//                  }
                 
//                  i=0;
// }
// }
        
//         return s;
        
       
        
    }
}