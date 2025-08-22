package com.durga;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.jdbc.core.JdbcTemplate;

import com.durga.resource.ConfigFile;

public class App 
{
    public static void main( String[] args )
    {
        ApplicationContext context = new AnnotationConfigApplicationContext(ConfigFile.class);
        
       JdbcTemplate temp =  context.getBean(JdbcTemplate.class);
       
//       double marks = 80.6;
//       int rollno = 102;
//      
//     
//       String update = "update student set marks = ? where rollno = ?"; 
//       
//      int count =  temp.update(update,marks,rollno);
//      
//      if(count>0) {
//    	  
//    	  System.out.println("Student Details Updated");
//      }
//      else
//      {
//    	  System.out.println("Student Details not Updated");
//      }
       
       //------------------Deletion-----------------------
       
       int rollno = 102; 
       String delete = "delete from student where rollno=?";
       
       int count = temp.update(delete,rollno);
       
       if(count>0) {
    	   
    	   System.out.println("Student Details Deleted");
       }
       
       else
       {
    	   System.out.println("Student Details not Deleted");
       }
    }
}
