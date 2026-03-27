package in.nic.learn_springboot;

import org.springframework.stereotype.Service;

@Service
public class CoreService {
    private final FileService fileService;
    public CoreService(FileService fileService){
        this.fileService=fileService;

        System.out.println("Core Service Created");
    }
}
