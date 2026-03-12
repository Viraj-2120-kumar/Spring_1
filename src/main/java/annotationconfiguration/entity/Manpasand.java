package annotationconfiguration.entity;

import annotationconfiguration.configuration.Appcofig;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.stereotype.Component;

@Component
public class Manpasand {

    @org.springframework.beans.factory.annotation.Value("100")
    private int id;

    @Value(value ="ABC")
    private String name;


    public int getId() {
        return id;
    }

    public void setId(int id){
        this.id=id;
    }
    public String getName(){
        return name;
    }

    public void setName(String name){
        this.name=name;
    }

    @Override
    public String toString(){
        return "Student{" +
                "id=" + id +
                ", name=' "+name+ '\'' +
                '}';
    }

    public static void main(String[] args){
        ApplicationContext applicationContext =
                new AnnotationConfigApplicationContext(Appcofig.class);
        Manpasand mp = applicationContext.getBean(Manpasand.class);
        System.out.println(mp);

    }
}
