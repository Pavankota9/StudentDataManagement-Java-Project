package studentdatabaseapp;

import java.util.Scanner;

public class Student {
  private String firstName;
  private String lastName;
  private String gradeYear;
  private String studentID;
  private String courses = null;
  private int tuitionBalance= 0;
  private static int costOfCourse = 600;
  private static int id =1001;
	//constructor prompt user to enter Student's name and year
	
	public Student() {
		Scanner in = new Scanner(System.in);
		System.out.println("enter student firstname: ");
		this.firstName = in.nextLine();
		
		System.out.println("enter student lastname: ");
		this.lastName = in.nextLine();
		
		System.out.println("1 - Freshmen\n2 - sophmore\n3 - junior\n4 = senior\n enter student classlevel: ");
		this.gradeYear = in.nextLine();
		
		
		setStudentID();
		System.out.println(firstName+ " "+lastName + " " +gradeYear+ " "+studentID);
	}
	
	//GENERARTE A ID 
	private void setStudentID() {
		id++;
		this.studentID= gradeYear + "" +id;
		
	}
	
	//enroll in courses
	public void enroll() {
		do {
		System.out.println("enter course to enroll (Q to quit): ");
		Scanner in = new Scanner(System.in);
		String course=in.nextLine();
		if(!course.equals("Q")) {
			courses = courses+"\n" +course;
			tuitionBalance = tuitionBalance +costOfCourse; 
		}
		else {
			System.out.println("Break!");
			break;
			
		}
		}while(1 !=0);
		System.out.println("Enrolled IN:" + courses);
		System.out.println("Tuition balance :"+tuitionBalance);
	
	}
	
	//view balance
	public void viewBalance() {
		System.out.println("Your balance is : $" +tuitionBalance);
	}
	
	//pay tuition
	
	public void payTuition() {
		System.out.println("Enter your payment: ");
		Scanner in = new Scanner(System.in);
		int payment = in.nextInt();
		
		tuitionBalance = tuitionBalance - payment;
		System.out.println("Thank you for the payment : "+ payment);
		viewBalance();
	}
	
	
	//show status
	public String toString() {
		return "Name: " +firstName +" "+lastName + 
				"\ncourses Enrolled:" +courses + 
				
		        "\nBalance: " +tuitionBalance;
	}
	
	
}
