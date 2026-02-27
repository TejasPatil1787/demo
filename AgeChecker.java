import java.util.Scanner;

class AgeChecker{

	void checkAgeCategory(int age){
		
		if(age > 0 && age <=18){
			System.out.println("You are minor.");
		} else if(age > 18 && age <=60){
			System.out.println("You are an adult.");	
		}else{
			System.out.println("You are senior citizen.");	

		}
	}

   	public static void main(String[] args){
				
	System.out.println("Enter your age.");	

	Scanner sc = new Scanner(System.in);
	int ageNum = sc.nextInt();

	AgeChecker agechecker = new AgeChecker();
	 agechecker.checkAgeCategory( ageNum);
	
	

	}

}


