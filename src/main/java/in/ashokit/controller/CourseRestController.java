package in.ashokit.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CourseRestController {

	@GetMapping("/course")
	public ResponseEntity<String> getCourseFee(@RequestParam String cname, @RequestParam String tname) {
		String payload = cname + " by " + tname + " fees is 7000 INR";
		return new ResponseEntity<String>(payload, HttpStatus.OK);
	}
}
