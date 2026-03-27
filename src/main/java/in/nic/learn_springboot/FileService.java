package in.nic.learn_springboot;

import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;

@Lazy
@Service
public class FileService {
    private final AService aService;

    public FileService(AService aService){
        this.aService=aService;
        System.out.println("File Service Created");
    }
}
