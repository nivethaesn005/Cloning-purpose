// import java.util.Scanner;
// class Basic{
//     public static void main(String[] args){
//         Scanner sc=new Scanner(System.in);
//         String str=sc.nextLine();
//         char[] c=str.toCharArray();
//         for(int i=c.length-1; i>=0;i--){
//             System.out.print(c[i]);
//         }
//     }
// }

// import java.util.Scanner;
// class Basic{
//     public static void main(String[] args){
//         Scanner sc=new Scanner(System.in);
//         String str=sc.nextLine();
//         Boolean isPalindrome=true;
//         for(int i=0;i<str.length()/2;i++){
//             if(str.charAt(i) != str.charAt(str.length()-1-i))
//             isPalindrome=false;
//             break;
//         }
//         if(isPalindrome){
//             System.out.println("yes");
//         }
//         else{
//             System.out.println("No");
//         }
//     }
// }

// import java.util.Scanner;
// class Basic{
//     public static void main(String[] args){
//         Scanner sc=new Scanner(System.in);
//         int n=sc.nextInt();
//         int fact=1;
//         for(int i=1;i<=n;i++){
//            fact*=i;
//         }
//         System.out.println(fact);
//     }
// }

// import java.util.Scanner;
// class Basic{
//     public static void main(String[] args){
//         Scanner sc=new Scanner(System.in);
//         int num=sc.nextInt();
//         int ev=0;
//         while(num !=ev){
//             ev=ev*10+num%10;
//             num/=10;
//         }
//         System.out.println(ev);
//     }
// }

//  import java.util.Scanner;
// class Basic{
//     public static void main(String[] args){
//         Scanner sc=new Scanner(System.in);
//         String str=sc.nextLine();
//        String rev="";
//         for(int i=str.length()-1;i>=0;i--){
//             rev=rev+str.charAt(i);        }
//         System.out.println(rev);
//     }
// }
//**************************************************************************************************************//


 /*import java.util.Scanner;
class Basic{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        for(int i=5;i>=1;i--){
            for(int j=1;j<=i;j++){
                System.out.print("&"+" ");
            }
        System.out.println();
        }
    }
}
*/

//****************************************************  COUNT SMALLER ELEMENTS (RIGHT SIDE)********************************************************* */
/* 
import java.util.*;
class Basic{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        for(int i=0;i<arr.length;i++){
            int c=0;
            for(int j=i+1;j<arr.length;j++){
              if(arr[i]>arr[j]){
                c++;
              }
            }
        }
        System.out.print(c+" ");
    }
}
*/

/* 
import java.util.*;
class Basic{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        int[] a=new int[n];
        for(int i=0;i<n;i++){
            int c=0;
            for(int j=i+1;j<n;j++){
                if(arr[i]>arr[j]){
                    c++;
                }
                a[i]=c;
            }  
        }
        for(int i=0;i<n;i++){
           System.out.print(a[i]+" ");
        }
        
    }
}
*/
