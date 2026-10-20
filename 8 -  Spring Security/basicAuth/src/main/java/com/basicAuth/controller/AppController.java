package com.basicAuth.controller;
import com.basicAuth.model.Users;
import com.basicAuth.repo.UserDetailsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;
@RestController
public class AppController {
    @Autowired
    private UserDetailsRepository userDetailsRepository;
    @Autowired
    private PasswordEncoder passwordEncoder;
    @PostMapping("/home/admin")
    @PreAuthorize("hasRole('ADMIN')")
    public String admin(){ return "post request hit to home by admin has permission to read write and delete"; }
    @GetMapping("/home/user")
    @PreAuthorize("hasRole('USER')")
    public String user(){ return "get request hit to home by user has permission to read only"; }
    @PostMapping("/home/writer")
    @PreAuthorize("hasAuthority('DATA_WRITE')")
    public String writer(){
        return "post request hit to home by admin has to check write permission";
    }
    @GetMapping("/home/reader")
    @PreAuthorize("hasAuthority('DATA_READ')")
    public String reader(){ return  "get request hit to home by user has permission to read only or writer has permissions read, write, and delete to check read ability"; }
    @DeleteMapping("/home/delete")
    @PreAuthorize("hasAuthority('DATA_DELETE')")
    public String delete(){
        return "delete request hit to home by admin to check delete permission";
    }
    @PostMapping("/add")
    public String save(@RequestBody Users users){
        users.setPassword(passwordEncoder.encode(users.getPassword()));
//        return userDetailsRepository.save(users);
        userDetailsRepository.save(users);
        return "Saved";
    }
}
