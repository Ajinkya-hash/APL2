public class Main
{
	public static void main(String[] args) {
		Add a1= new Add(); //creating obj of class Add
		int result = a1.sum(3,9);
		System.out.println(result);
		
		for(int i=1;i<11;i++){
		    result=2*i;
		    System.out.println("2*"+i+"="+result);
		}
	}
}

