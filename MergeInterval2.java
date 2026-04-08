import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class MergeInterval2 {
    public static void main(String[] args) {
        int arr[][]={{1,3},{2,5},{4,9}};
        List<int[]> result=new ArrayList<>();
        Arrays.sort(arr,(a,b)->a[0]-b[0]);
        for(int[] a:arr){
            if(result.isEmpty()){
               result.add(a);
            }else{
                 int[] last=result.get(result.size()-1);
                 if(a[0]<last[1]){
                    last[1]=Math.max(a[1],last[1]);
                 }else{
                    result.add(a);
                 }
            }
        }
        for(int res[]:result){
            System.out.println(res[0]+" "+res[1]);
        }

    }
}
