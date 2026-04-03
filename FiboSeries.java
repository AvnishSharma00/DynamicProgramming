public class FiboSeries {
    public static int FiboSeries(int n){
        if(n==1 || n==0){
            return 1;
        }
        int num[]=new int[n+1];
         num[0]=0;
         num[1]=1;
         for(int i=2;i<num.length;i++){
             num[i]=num[i-1]+num[i-2];
         }
         return num[n];

    }
    public static void main(String[] args) {
        System.out.println(FiboSeries(10));
    }
}
