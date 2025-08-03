class Swapvowels{
    public static void main(String[] args) {
        String s="ghori";
        char chars[]=s.toCharArray();
        int left=0;
        int right=s.length()-1;
        String vowels="AEIOUaeiou";
        while(left<right){
            if(vowels.indexOf(chars[left]) == -1){
                left++;
            }
            else if(vowels.indexOf(chars[right])== -1){
                right--;

            }
            else{
                char temp=chars[left];
                chars[left]=chars[right];
                chars[right]=temp;
                left++;
                right--;
            }
        }
        System.out.println(chars);
    }
}