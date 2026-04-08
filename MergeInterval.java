import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class MergeInterval{
    public static void main(String[] args) {
        int arr[][]={{1,5},{2,4},{3,9}};
        Arrays.sort(arr,(a,b)->a[0]-b[0]);
        List<int[]> result=new ArrayList<>();
        for(int[] curr: arr){
            if(result.isEmpty()){
                result.add(curr);
            }else{
                int[] last=result.get(result.size()-1);
                if(curr[0]<=last[1]){
                    last[1]=Math.max(curr[1], last[1]);
                }else{
                    result.add(curr);
                }
            }
        }
        for(int[] inter:result){
            System.out.println(inter[0]+" "+inter[1]);
        }
        
    }
}