package com.work.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;

import com.work.Model.CustomerUserDetails;
import com.work.Model.User;
import com.work.dao.UserRepository;

public class CustomerUserDetailService implements UserDetailsService{


    @Autowired
    private UserRepository userRepository;
	 @Override
	    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
		 String email2="gg";
		 System.out.println("reached here " +email+""+email2);
	        User user = userRepository.findByEmail(email);
	        if (user == null) {
	            throw new UsernameNotFoundException("User not found with email: " + email);
	        }
	        System.out.println("Password: " + user.getPassword());
	        return new CustomerUserDetails(user);
	    }
}
