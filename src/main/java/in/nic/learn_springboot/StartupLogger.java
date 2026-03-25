package in.nic.learn_springboot;

import org.springframework.stereotype.Component;

@Component
public class StartupLogger {
    public StartupLogger(){
        System.out.println("Bean Created - Startup Logger");
    }
}
