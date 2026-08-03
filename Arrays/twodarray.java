// import java.util.*;
// class twodarray{
//     public static void main(String args[]){
//         Scanner sc  = new Scanner(System.in);
//         int n=sc.nextInt();  //rows
//         int m=sc.nextInt();  //columns
        
//         int[][] a=new int[n][m];
//          for(int i=0; i<n; i++){
//             for(int j=0; j<m; j++){
//                 a[i][j]=sc.nextInt();
//             }
//          }
//          for(int i=0; i<n; i++){
//             for(int j=0; j<m; j++){
//                 System.out.print(a[i][j] + " ");
//             }
//             System.out.println();

//          }
         
//     }
// }


import java.util.*;
class twodarray{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("enter the value of n:");
        int n = sc.nextInt(); //rows
        System.out.print("enter the value of m:");
        int m = sc.nextInt();  //colms
         
        int[][]a = new int[n][m]; //declaration of matrix

        for(int i=0; i<n; i++){
            for(int j=0; j<m; j++){
                a[i][j] = sc.nextInt();  //input of matrix
                    
                }
                }
                System.out.print("enter the value of x:");
                int x = sc.nextInt();
                
                for(int i=0 ;i<n; i++){
                    for(int j=0; j<m ;j++){
                        if(a[i][j]==x){
                            System.out.print("number is found( "+ i +", "+ j +") ");
                        }
                    }
                }
            }
        }






    