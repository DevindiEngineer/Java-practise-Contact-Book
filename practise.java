import java.util.*;
class Student{
		private String id;
		private String name;
		private int prfMarks;
		private int dbmsMarks;
		
		Student(){
			
		}
		
		Student(String id,String name,int prfMarks,int dbmsMarks){
			this.id=id;
			this.name=name;
			this.prfMarks=prfMarks;
			this.dbmsMarks=dbmsMarks;
		}
		
		public String toString(){
			return id+"\t"+name+"\t"+prfMarks+"\t"+dbmsMarks;
		}
		
		public boolean equals(String id){
			return this.id.equalsIgnoreCase(id);		
		}
		
		public void setPrfMarks(int prfMarks){
			this.prfMarks=prfMarks;
		}
		public void setDbmsMarks(int dbmsMarks){
			this.dbmsMarks=dbmsMarks;
		}
		
		public double average(){
			return (prfMarks+dbmsMarks)/2.0;
		}
}

//=============================Demo.java======================================

class Demo{
	public static Student [] studentArray=new Student[]{
		new Student("S001","Dew",98,98),
		new Student("S002","Wicky",100,100),
		new Student("S003","Roo",95,95),
	};
	
	public static void addStudent(){
		Scanner input=new Scanner(System.in);
		System.out.print("Input student Id : ");
		String id=input.nextLine();
		System.out.print("Input student Name : ");
		String name=input.nextLine();
		System.out.print("Input PRF Marks : ");
		int prfMarks=input.nextInt();
		System.out.print("Input DBMS Marks : ");
		int dbmsMarks=input.nextInt();
		
		incrementArrays();
		Student s1=new Student(id,name,prfMarks,dbmsMarks);
		studentArray[studentArray.length-1]=s1;
		
	}
	
	private static void incrementArrays(){
		Student [] tempStudentArray= new Student[studentArray.length+1];
		
		for (int i = 0; i <studentArray.length; i++){
			tempStudentArray[i]=studentArray[i];
		}
		studentArray=tempStudentArray;
		
	}
	public static void printStudentsDetails(){
		System.out.println("ID\tName\tPRF\tDBMS");
		System.out.println("============================");
		for (int i = 0; i <studentArray.length; i++)
		{
			System.out.println(studentArray[i].toString());
		}
		
	}
	
	public static void deleteStudent(){
		Scanner input=new Scanner(System.in);
		System.out.print("Input student ID : ");
		String id=input.nextLine();
		int index=searchStudent(id);
		if(index>=0){
			for (int i = index; i < studentArray.length-1; i++)
			{
				studentArray[i]=studentArray[i+1];
			}
			Student[] tempStudentArray=new Student[studentArray.length-1];
			for (int i = 0; i <tempStudentArray.length; i++)
			{
				tempStudentArray[i]=studentArray[i];
			}
				studentArray=tempStudentArray;
		}
		printStudentsDetails();		
	}
	
	public static void updateStudentMarks(){
		Scanner input=new Scanner(System.in);
		System.out.print("Input student ID : ");
		String id=input.nextLine();
		int index=searchStudent(id);
		if(index>=0){
			System.out.print("Input PRF Marks : ");
			int prfMarks=input.nextInt();
			System.out.print("Input DBMS Marks : ");
			int dbmsMarks=input.nextInt();
			studentArray[index].setPrfMarks(prfMarks);
			studentArray[index].setDbmsMarks(dbmsMarks);
			
		}
		printStudentsDetails();
	}
	
	public static int searchStudent(String id){
		for (int i = 0; i < studentArray.length; i++)
		{
			if(studentArray[i].equals(id)){
				return i;
			}
		}
		return -1;	
	}
	
	public static void findBestStudent(){
		Student [] tempStudentArray=new Student[studentArray.length];
		for (int i = 0; i < studentArray.length; i++)
		{
			tempStudentArray[i]=studentArray[i];
		}
		//sorting
		for (int i = 0; i <tempStudentArray.length-1; i++)
		{
			for (int j = 0; j < tempStudentArray.length-1; j++)
			{
				if(tempStudentArray[j].average()<tempStudentArray[j+1].average()){
					Student tempStudent=tempStudentArray[j];
					tempStudentArray[j]=tempStudentArray[j+1];
					tempStudentArray[j+1]=tempStudent;
			}
			
		}
	  }		
	  		System.out.println("\nID\tName\tPRF\tDBMS");
		System.out.println("============================");
		for (int i = 0; i <studentArray.length; i++)
		{
			System.out.println(tempStudentArray[i].toString());
		}	
	}
	
	public static void main(String [] args){
		printStudentsDetails();
		findBestStudent();
	}
}
