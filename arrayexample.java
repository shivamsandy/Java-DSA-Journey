class arrayexample{
    void demoarray(){
         int[][] ages={{1,2,3},{4,5,6},{7,8,9}};
        System.out.print(ages[0][0]);
        System.out.print(ages[0][1]);
        System.out.print(ages[0][2]);

        System.out.print(ages[1][0]);
        System.out.print(ages[1][1]);
        System.out.print(ages[1][2]);

        System.out.print(ages[2][0]);
        System.out.print(ages[2][1]);
        System.out.print(ages[2][2]);
        System.out.println();
    }
    void demoarray2(){
        int[]ages={34,45,56};
        System.out.print(ages[0]);
        System.out.print(ages[1]);
        System.out.print(ages[2]);
        System.out.println();
    }
public static class  arrayex {
    void printarray(){
        System.out.print("array : ");
        System.out.println();
        int []ages={45,66,78,88,99,76};
        for(int i=0;i<=ages.length;i++){
            System.out.print(ages[i]);
            System.out.println();
        }

    }
} 
  public static void main(String[] args) {
    arrayexample obj=new arrayexample();
    obj.demoarray();
    obj.demoarray2();
    arrayex obj1=new arrayex();
    obj1.printarray();
    }
}