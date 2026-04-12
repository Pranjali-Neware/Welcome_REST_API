package in.ashokit.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class WelcomeRestController {
	
	@GetMapping("/")
	public ResponseEntity<String> index(){
		String resPayload ="Welcome to Ashok IT, This app running in Render cloud...!";
		return new ResponseEntity<String>(resPayload, HttpStatus.OK);
	}
	
	
	@GetMapping("/welcome")
	public ResponseEntity<String> getWelcomeMsessage(){
		String resPayload ="Welcome to Ashok IT";
		return new ResponseEntity<String>(resPayload, HttpStatus.OK);
	}
	
	@GetMapping("/greet")
	public String getGreetMsessage(@RequestParam String name){
		String resPayload =name+ ", Good Morning";
		return resPayload;
	}


}
