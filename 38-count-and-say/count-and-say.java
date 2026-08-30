class Solution {
    public String countAndSay(int n) {

        String res = "1";

        if(n==1){
            return res;
        }

        for(int i=2;i<=n;i++){

            StringBuilder sb = new StringBuilder();
            int count=1;
            char prev = res.charAt(0);

            for(int j=1;j<res.length();j++){
                char curr = res.charAt(j);

                if(curr==prev){
                    count++;
                }else{
                    sb.append(count).append(prev);
                    prev =curr;
                    count=1;
                }
            }
            sb.append(count).append(prev);

            res= sb.toString();



        }

        return res;
        
    }
}