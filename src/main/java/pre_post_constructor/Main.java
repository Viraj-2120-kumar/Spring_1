package pre_post_constructor;


import org.springframework.context.ApplicationContext;
import org.springframework.context.support.AbstractApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {
    public static void main(String[] args){
        ApplicationContext context =
                new ClassPathXmlApplicationContext("post_and_pre.xml");

        Vehicle v = context.getBean("VehicleBean", Vehicle.class);

        System.out.println("Bean is ready to use");

        ((AbstractApplicationContext) context).close();   // destroy-method call hoga
    }
}
