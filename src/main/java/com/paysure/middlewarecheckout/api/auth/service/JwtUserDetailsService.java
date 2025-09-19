package com.paysure.middlewarecheckout.api.auth.service;

import com.paysure.middlewarecheckout.model.main.Merchant;
import com.paysure.middlewarecheckout.repository.main.MerchantRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class JwtUserDetailsService implements UserDetailsService {

	@Autowired
	MerchantRepository merchantRepository;

//	UserService userService;
//	private static final Logger logger = LoggerFactory.getLogger(GbiknamiddlewareApplication.class);
	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
//	public UserDetails loadUserByUsername(long userId) throws UsernameNotFoundException {
//		userService = new UserServiceImpl(userRepository);
//		var newUser = new AuthenticateUserDto();
//		newUser.username = username;
		System.out.println(username);
//		User us = userService.findByEmailAlt(username);
		Merchant us = merchantRepository.findByApiApp(username);
		System.out.println("==++==++==");
		if(us == null)
		{
			System.out.println("======");
			System.out.println(us);
			throw new UsernameNotFoundException("User not found with username: " + username);
		}else
		{
			System.out.println("++==++");
			System.out.println(us.getApiApp());
//			return new org.springframework.security.core.userdetails.User(us.getEmail(), us.getPasswordHash() + us.getPasswordSalt(),
//					new ArrayList<>());
			return new org.springframework.security.core.userdetails.User(us.getApiApp(), us.getTestPrivateKey(),
					new ArrayList<>());
		}
	}

}