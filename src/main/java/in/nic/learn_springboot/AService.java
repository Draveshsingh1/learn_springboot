package in.nic.learn_springboot;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Service;
@Scope("prototype")
@Service
public class AService {
    public AService(){
        System.out.println("AService created");
    }
}
