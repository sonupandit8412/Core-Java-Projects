package mix;

class Solution{
	   
	   public static void main(String[]args){
		   int[] numbers = {10,20,30,40,50,60};
		   int baseLine = 45;
	       displayBelowAndAboveBaseLine(numbers,baseLine);
	   }

	   static void displayBelowAndAboveBaseLine(int[] numbers,int baseLine){
	       int greaterThanBaseLine = 0;
		   int lesserThanBaseLine = 0;

		   for(int index = 0; index < numbers.length; index++){ 
			   if(baseLine > numbers[index]){
				   lesserThanBaseLine += 1;
			   }

			   if(baseLine < numbers[index]){
				   greaterThanBaseLine += 1;
			   }
	       }

		   System.out.printf("Above baseline %d : %d and Below baseline %d : %d",baseLine,greaterThanBaseLine,baseLine,lesserThanBaseLine);
		   System.out.println();
	   }
	}