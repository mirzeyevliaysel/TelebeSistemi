public class Class {
    public static void main(String[] args) {
        int[] arr ={ 35,5,15,45,95,65,75};
        int cem = 0;
        for(int i = 0; i<arr.length; i++ ){
            cem+=arr[i];
        }
        double ortalama = (double) cem/ arr.length;
        System.out.println(ortalama);


        int max = arr[0];
        int min = arr[0];
        for( int eded : arr){
            if(eded < min) min=eded;
            if(eded>max ) max=eded;
        }
        System.out.println(min);
        System.out.println(max);
    }

}


