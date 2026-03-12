package annotationconfiguration.entity;

import annotationconfiguration.configuration.Appcofig;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.stereotype.Component;

@Data
@NoArgsConstructor
@AllArgsConstructor

@Component
public class Student {
   //    @Value("101")
   @Value("${id}")

   private int id;

   @Value("${name}")
//    @Value(value = "ABC")
   private String name;

   public static void main(String[] args) {
      ApplicationContext applicationContext = new AnnotationConfigApplicationContext(Appcofig.class);
      Student student = applicationContext.getBean(Student.class);
      System.out.println(student);
   }

}
