package annotationconfiguration.prepostusingannotion;

import org.springframework.stereotype.Component;
import javax.annotation.PostConstruct;
import javax.annotation.PreDestroy;

@Component
public class vehicle {

    public vehicle(){
        System.out.println("Vehicle Constructor");
    }

    @PostConstruct
    public void moving(){
        System.out.println("Vehicle is moving");
    }

    @PreDestroy
    public void accident(){
        System.out.println("Thank god , No lives Lost");
    }
}