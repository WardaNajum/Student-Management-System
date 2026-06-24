package w;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		ArrayList<Student>students = new ArrayList<>();
		
		while(true){
			System.out.println("1.add Student");
			System.out.println("2.view Student");
			System.out.println("3.delete Student ");
			System.out.println("4.search student");
			System.out.println("5.Exit");
			System.out.println(".choose");
			int choice = sc.nextInt();
			sc.nextLine();
			if(choice==1) {
				System.out.println("roll");
				int roll = sc.nextInt();
				sc. nextLine();
				System.out.println("name");
				String name = sc.nextLine();
				students.add(new Student(roll,name));
				
			}
			else if(choice==2) {
				 if(students.isEmpty()) {
	                    System.out.println("No students!");
	                } else {
	                    System.out.println(" All Students ");
	                    for(Student s : students) {
	                        System.out.println("Roll: " + s.roll + " | Name: " + s.name);
	                    }
	                }
	            }
			else if(choice == 3) {
                System.out.print("Enter Roll to search: ");
                int roll = sc.nextInt();
                
                boolean found = false;
                for(Student s : students) {
                    if(s.roll == roll) {
                        System.out.println(" Found! Name: " + s.name);
                        found = true;
                        break;
                    }
                }
                if(!found) {
                    System.out.println(" Not found!");
                }
            }
			else if(choice == 4) {
                System.out.print("Enter Roll to delete: ");
                int roll = sc.nextInt();
                
                boolean found = false;
                for(int i = 0; i < students.size(); i++) {
                    if(students.get(i).roll == roll) {
                        students.remove(i);
                        System.out.println(" Deleted!");
                        found = true;
                        break;
                    }
                }
                if(!found) {
                    System.out.println(" Not found!");
                }
            }
			 else if(choice == 5) {
	                System.out.println("Bye! ");
	                break;
	            }
			 else {
	                System.out.println("Invalid choice!");
	            }
	        }
		 sc.close();
			
			}
		
			
		}
		
	

	

     
		
			
		
		
		
	

	


