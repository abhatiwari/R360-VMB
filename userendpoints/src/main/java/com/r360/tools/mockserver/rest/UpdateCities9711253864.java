package com.r360.tools.mockserver.rest;import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.CrossOrigin;import com.r360.tools.mockserver.rest.Response;
import com.r360.tools.mockserver.rest.ResponseService;@RestController
public class UpdateCities9711253864{ @Autowired
ResponseService responseService;private static final String endpointId = "2";@CrossOrigin 
@PostMapping(path = "/971125386/4/update/cities/")
public ResponseEntity<String> getResponse() { String message = "";Response resp = responseService.findActiveResponse(endpointId, true);if(resp!=null){message = resp.getMessage();}else{ message = "No Response Found ";}return new ResponseEntity<String>(message, HttpStatus.OK); 	}}