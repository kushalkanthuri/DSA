 public class Containerwithmostwater {
    //container with most water -> find its area =lenght of min height *breadth(distance)
    public static void bruteforce_approach(int heights[]){
        //check all the possible combinations
        int max=0;
        for(int i=0;i<heights.length;i++){
            for(int j=i+1;j<heights.length;j++){
                int area=0;
                int lenght=Math.min(heights[i],heights[j]);
                int breadth=Math.abs(j-i);
                area=lenght*breadth;
                max=Math.max(area,max);
            }
        }System.out.println("Container with most water:"+max);
    }
    //two pointer approach
    public static void optimized_approach(int heights[]){
        int max=0;
        int left=0;
        int right=heights.length-1;
        while(left<=right){
            //calculate area
            int area=0;
            int lenght=Math.min(heights[left],heights[right]);
            int breadth=Math.abs(right-left);
            area=lenght*breadth;
            max=Math.max(max,area);
            //we ignore lesser heights -> it cant contain max water
            if(heights[left]<=heights[right]){
                left++;
            }
            else{
                right--;
            }

        }System.out.println("Container with max water:"+max);
    }

    public static void main(String[] args) {
        int heights[]={1,8,6,2,5,4,8,3,7};
        //bruteforce_approach(heights);
        optimized_approach(heights);

    }
    
}
