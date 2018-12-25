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
public class GetCountries1{ @Autowired
ResponseService responseService;private static final String endpointId = "3";@CrossOrigin
@PostMapping(path = "9873764895.e/get/countries/")
public ResponseEntity<String> getResponse() { Response resp = responseService.findActiveResponse(endpointId, true);return new ResponseEntity<String>(resp.getMessage(), HttpStatus.OK);	}}