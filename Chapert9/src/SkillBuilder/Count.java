package SkillBuilder;

import java.util.Scanner;

public class Count 
{
	
	public static void main(String[] args) 
	{
		Scanner scanner = new Scanner(System.in);
		System.out.print("Countdown:\n");
		
		for (int i = 9; i >= 0; i--)
		{
			System.out.println("\t" + i);
		}
		
		scanner.close();
	}

}
