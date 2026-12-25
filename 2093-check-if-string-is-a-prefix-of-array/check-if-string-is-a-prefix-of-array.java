class Solution {
    public boolean isPrefixString(String s, String[] words) {
        StringBuilder ans=new StringBuilder();
        for(String word : words ){
            ans.append(word);
            if(ans.toString().equals(s)){
                return true;
            }
        }
        return false;
    }
}