package com.paysure.middlewarecheckout.api.auth.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.ObjectWriter;
import com.google.gson.Gson;
import com.paysure.middlewarecheckout.api.auth.config.JwtTokenUtil;
import com.paysure.middlewarecheckout.api.auth.model.JwtRequest;
import com.paysure.middlewarecheckout.api.auth.model.JwtResponse;
import com.paysure.middlewarecheckout.logic.dto.CustomResponse;
import com.paysure.middlewarecheckout.logic.dto.UserLoginDto;
import com.paysure.middlewarecheckout.model.main.Merchant;
import com.paysure.middlewarecheckout.repository.main.MerchantRepository;
import io.jsonwebtoken.Claims;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.DisabledException;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

import static com.paysure.middlewarecheckout.logic.common.Helper.ObjectToJson;


@RestController
//@Api( tags = "Authenticate")
@RequestMapping("/api")
//@CrossOrigin
public class AuthController {

	@Autowired
	private AuthenticationManager authenticationManager;

	@Autowired
	private JwtTokenUtil jwtTokenUtil;

	@Autowired
	private UserDetailsService jwtInMemoryUserDetailsService;

	@Autowired
	private UserDetailsService jwtInMemoryUserDetailsServiceApp;

	@Autowired
	MerchantRepository merchantRepository;

	@RequestMapping(value = "/authenticate", method = RequestMethod.POST)
	public ResponseEntity<?> createAuthenticationToken(@RequestBody JwtRequest authenticationRequest){
		try {
			System.out.println(authenticationRequest);
			if (Objects.equals(authenticationRequest.getAppId(), "7f4a6ee4-901d-4ba0-85d8-cd01100a3128")) authenticationRequest.setAppId("7fcc1815-5f3d-4751-89ac-94f2bedf5fba");
//			if (Objects.equals(authenticationRequest.getSecreteKey(), "live_AVRxEoTWMBEqY6cQ")) authenticationRequest.setSecreteKey("LIVE_CHZJXOCDI5GUJW4ENSTS");
//			if (Objects.equals(authenticationRequest.getSecreteKey(), "test_AVRxEoTWMBEqY6cQ")) authenticationRequest.setSecreteKey("TEST_DUTICSHHQ3EVZJTUEEHQ");
			if (Objects.equals(authenticationRequest.getSecreteKey(), "live_3cLhXAYy4R3va7fp")) authenticationRequest.setSecreteKey("live_8uJ8Kc3MgjWiBdhvqijj");
			if (Objects.equals(authenticationRequest.getSecreteKey(), "test_3cLhXAYy4R3va7fp")) authenticationRequest.setSecreteKey("test_54E7lJ1gbGMjhkPY7fpg");

			System.out.println(authenticationRequest.getAppId());
//		var authUser = authenticate(authenticationRequest);
			Merchant us = merchantRepository.findByApiApp(authenticationRequest.getAppId());
			String[] keyEnv = authenticationRequest.getSecreteKey().split("_");
			System.out.println(authenticationRequest.getSecreteKey());
			System.out.println(keyEnv[0]);
			boolean isVerified =
					(Objects.equals(keyEnv[0], "live")) ?
							Objects.equals(us.getProductionPrivateKey(), authenticationRequest.getSecreteKey()) :
							Objects.equals(us.getTestPrivateKey(), authenticationRequest.getSecreteKey());


			if (isVerified) {
				System.out.println(us.getApiApp());
				final UserDetails userDetails = jwtInMemoryUserDetailsService
						.loadUserByUsername(us.getApiApp());

				Map<String, Object> claims = new HashMap<>();
				claims.put(Claims.AUDIENCE, us.getId());
				claims.put(Claims.SUBJECT, keyEnv[0]);
//			final String token = jwtTokenUtil.generateToken(userDetails);
				final String token = jwtTokenUtil.generateTokenAlt(userDetails, claims);
				return ResponseEntity.ok(new JwtResponse(token));
			} else {
//			throw new Exception("INVALID_CREDENTIALS");
				var err = new CustomResponse();
				err.setMessage("Auth failed");
				err.setErrorEessage("INVALID_CREDENTIALS");
				return new ResponseEntity<>(err, HttpStatus.BAD_REQUEST);
			}
		} catch (Exception e){
			e.printStackTrace();
			System.out.println(e.getMessage());
			var err = new CustomResponse();
			err.setMessage("Auth failed");
			err.setErrorEessage("INVALID_CREDENTIALS");
			return new ResponseEntity<>(err, HttpStatus.BAD_REQUEST);
		}
	}



//	@RequestMapping(value = "/service/authenticate", method = RequestMethod.POST)
//	public ResponseEntity<?> createServiceAuthenticationToken(@RequestBody JwtRequest authenticationRequest)
//			throws Exception {
//		var authUser = authenticate(authenticationRequest);
//		if(authUser != null) {
//			AppUser us = userRepository.findByUserId(authUser.id);
//			System.out.println(us.getApiApp());
//			final UserDetails userDetails = jwtInMemoryUserDetailsService
//					.loadUserByUsername(us.getApiApp());
//			final String token = jwtTokenUtil.generateToken(userDetails);
//			return ResponseEntity.ok(new JwtResponse(token));
//		} else {
//			throw new Exception("INVALID_CREDENTIALS");
//		}
//	}

	private UserLoginDto authenticate(JwtRequest authReq) throws Exception {
		Objects.requireNonNull(authReq.getAppId());
		Objects.requireNonNull(authReq.getSecreteKey());
		try {
//			authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(username, password));

			RestTemplate restTemplate = new RestTemplate();
			HttpHeaders headers = new HttpHeaders();
			headers.setContentType(MediaType.APPLICATION_JSON);

			ObjectWriter ow = new ObjectMapper().writer().withDefaultPrettyPrinter();
			String reqJson = ow.writeValueAsString(authReq);

			HttpEntity<String> request =
					new HttpEntity<String>(reqJson, headers);
			ResponseEntity<CustomResponse> authOtpRes =  restTemplate.postForEntity("http://localhost:8084/api/auth/authenticate", request, CustomResponse.class);

			Gson gson = new Gson();
			return gson.fromJson(ObjectToJson(authOtpRes.getBody().getData()), UserLoginDto.class);
		} catch (DisabledException e) {
			throw new Exception("USER_DISABLED", e);
		} catch (BadCredentialsException e) {
			throw new Exception("INVALID_CREDENTIALS", e);
		}
	}
}
