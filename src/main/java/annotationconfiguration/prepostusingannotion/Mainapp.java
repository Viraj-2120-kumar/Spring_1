package annotationconfiguration.prepostusingannotion;

import annotationconfiguration.configuration.Appcofig;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Mainapp {

    public static void main(String[] args) {

        AnnotationConfigApplicationContext context =
                new AnnotationConfigApplicationContext(Appcofig.class);

        vehicle v = context.getBean(vehicle.class);

        System.out.println("Bean is ready to use");

        context.close();
    }
}