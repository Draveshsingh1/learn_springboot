package in.nic.learn_springboot;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {
    @Autowired
    private UserRepo userRepo;

    public void printUsersWithOrders() {

        List<User> users =userRepo.findAll();

        for (User user : users) {
            System.out.println("User: " + user.getName());

            // This line triggers N+1 problem
            System.out.println("Orders count: " + user.getOrders().size());
        }
    }

    public List<User> getUserList() {
        return userRepo.findAll();
    }
}
