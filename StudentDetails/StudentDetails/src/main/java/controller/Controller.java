
package controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.*;

import model.User;

@RestController
@RequestMapping("/User")
public class Controller {

    List<User> users = new ArrayList<>();

     
    @PostMapping
    public String addUser(@RequestBody User user) {
        users.add(user);
        return "Added successfully";
    }

     
    @GetMapping
    public List<User> getAllUsers() {
        return users;
    }
 
    @GetMapping("/{id}")
    public User getUserById(@PathVariable int id) {
        for (User u : users) {
            if (u.getId() == id) {
                return u;
            }
        }
        return null;  
    }

 
    @PutMapping("/{id}")
    public String updateUser(@PathVariable int id, @RequestBody User user) {
        for (User u : users) {
            if (u.getId() == id) {
                u.setName(user.getName());
                u.setCollege(user.getCollege());
                u.setCourse(user.getCourse());
            
                u.setFees(user.getFees());
                u.setPhoneno(user.getPhoneno());
                return "Updated Successfully";
            }
        }
        return "User not found";
    }
 
    @DeleteMapping("/{id}")
    public String deleteUser(@PathVariable int id) {
        for (User u : users) {
            if (u.getId() == id) {
                users.remove(u);
                return "Deleted Successfully";
            }
        }
        return "User not found";
    }
}
