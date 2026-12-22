// // class Solution {
// //     public boolean isPalindrome(String s) {

// //         int i = 0, j = s.length()-1;
// //         while(i<=j){
// //             if(s.charAt(i)!=s.charAt(j)){
// //                 return false;

// //             }

// //             i++;
// //             j--;
// //         }

// //         return true;
        
// //     }
// // }

// class Solution {
//     public boolean isPalindrome(String s) {

//     //     int i = 0;
//     //     int j = s.length() - 1;

//     //     while (i < j) {

//     //         // Skip non-alphanumeric characters from left
//     //         while (i < j && !Character.isLetterOrDigit(s.charAt(i))) {
//     //             i++;
//     //         }

//     //         // Skip non-alphanumeric characters from right
//     //         while (i < j && !Character.isLetterOrDigit(s.charAt(j))) {
//     //             j--;
//     //         }

//     //         // Compare after converting to lowercase
//     //         if (Character.toLowerCase(s.charAt(i)) != 
//     //             Character.toLowerCase(s.charAt(j))) {
//     //             return false;
//     //         }

//     //         i++;
//     //         j--;
//     //     }

//     //     return true;
//        if(s == null || s.length()==0){
//         return true;
//        }
//        s = s.toLowerCase();
//       for(int i = 0; i< s.length()/2; i++){
//         int start = s.charAt(i);
//         int end = s.charAt(s.length() - 1 - i);

//         if(start != end ){
//             return false;
//         }
//       }

//       return true;
//     }
// }
class Solution {
    public boolean isPalindrome(String s) {

        if(s == null || s.length() == 0){
            return true;
        }

        s = s.toLowerCase();

        StringBuilder str = new StringBuilder();

        for(int i = 0; i < s.length(); i++){
            if(Character.isLetterOrDigit(s.charAt(i))){
                str.append(s.charAt(i));
            }
        }

        s = str.toString();

        for(int i = 0; i < s.length()/2; i++){

            int start = s.charAt(i);
            int end = s.charAt(s.length() - 1 - i);

            if(start != end){
                return false;
            }
        }

        return true;
    }
}