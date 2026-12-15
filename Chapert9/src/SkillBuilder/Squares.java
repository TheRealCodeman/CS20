package SkillBuilder;

public class Squares {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] squareList = new int[5];
		for (int i = 0; i < 5; i ++) 
		{
			squareList[i] = (int) Math.pow(i, 2);
		}
		System.out.print("Value of each index:\n");
		for (int i = 0; i < 5; i++) 
		{
			System.out.println("    " + squareList[i]);
		}

	}

}
