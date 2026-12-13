class Solution {
    public String replaceDigits(String s) {

        StringBuilder sb = new StringBuilder();
        char arr[] = s.toCharArray();
        int n = arr.length;
        

        for(int i=0;i<n;i++){
            if(i%2 ==0){
                sb.append(arr[i]);
            }
            else{
                char lastChar = sb.charAt(sb.length()-1);
                sb.append((char)(lastChar + (arr[i]-'0')));
            }
        }

        return sb.toString();
        
    }
}