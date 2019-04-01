package com.r360.tools.mockserver.service;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.r360.tools.mockserver.model.Endpoint;
import com.r360.tools.mockserver.repository.mysql.EndpointRepository;

@Service
public class EndpointServiceImpl implements EndpointService {
	
	
	@Autowired
	EndpointRepository endpointRepository;
	
	 @Value("${sub.src.path}")
	 private String srcPath;
	
	/* **********Project Endpoint********** */
	
	public Endpoint saveEndpoint(Endpoint endpoint){
		return endpointRepository.save(endpoint);
	}
	
	@Override
	public List<Endpoint> findAll(Long projectId)
	{
		return endpointRepository.findByProjectId(projectId);
	}
	
	public void delete(Long id) {
		endpointRepository.deleteById(id);
	}
	
	public Boolean deployEndpoint(Long endpointId, String userId) throws IOException {
		boolean result = true;
		
		Endpoint endpoint = endpointRepository.findById(endpointId).orElse(null);
		
		File srcFile = createSource(endpoint, userId);

		if(!srcFile.exists()) {
			result = false;
		}
		
		return result;
	}

	
private File createSource(Endpoint endpoint, String userId) throws IOException {
		
    	String className = endpoint.getEndPointName() +userId + endpoint.getProject().getId();
    	//String path = "/" + userId + "/" + endpoint.getProject().getId();
    	String path = "/" + endpoint.getProject().getId();
    	if(endpoint.getUrl().startsWith("/")) {
    		path = path + endpoint.getUrl();
    	}
    	else {
    		path = path + "/" + endpoint.getUrl();
    	}
    	
    	 File sourceFolder = new File(srcPath+"/src/main/java/com/r360/tools/mockserver/rest");
    	 sourceFolder.mkdirs();

    	 File sourceFile = new File(sourceFolder, className+".java");
    	
        // sourceFile.deleteOnExit();
         String method =  "";
         String methodtype[] = endpoint.getHeaders().split(",");
        
         
         String mType = methodtype[0].split("=")[1];
         switch(mType) 
         {    
         case "POST":    
        	 method = "@PostMapping";
          break;  //optional  
         case "GET":    
        	 method = "@GetMapping";
          break;  //optional  
         
         case "PUT":    
        	 method = "@PutMapping";
          break;
         case "DELETE":    
        	 method = "@DeleteMapping";
          break;
         default:     
        	 method = "@GetMapping";
             break;
         }
         
         
         // generate the source code, using the source filename as the class name
         String classname = sourceFile.getName().split("\\.")[0];
         String sourceCode = "package com.r360.tools.mockserver.rest;"
         		+ "import org.springframework.beans.factory.annotation.Autowired;\n" + 
         		"import org.springframework.http.HttpStatus;\n" + 
         		"import org.springframework.http.ResponseEntity;\n" + 
         		"import org.springframework.web.bind.annotation.DeleteMapping;\n" + 
         		"import org.springframework.web.bind.annotation.GetMapping;\n" + 
         		"import org.springframework.web.bind.annotation.PathVariable;\n" + 
         		"import org.springframework.web.bind.annotation.PostMapping;\n" + 
         		"import org.springframework.web.bind.annotation.PutMapping;\n" + 
         		"import org.springframework.web.bind.annotation.RequestBody;\n" + 
         		"import org.springframework.web.bind.annotation.RestController;\n" +
         		"import org.springframework.web.bind.annotation.CrossOrigin;" + 
         		"import com.r360.tools.mockserver.rest.Response;\n" + 
         		"import com.r360.tools.mockserver.rest.ResponseService;"
         		+         		"@RestController\n" 
         		+ "public class " + classname + "{ " + 
         		//"(\""+ endpoint.getUrl()  +"\")\r\n" 
         		"@Autowired\n" + 
         		"ResponseService responseService;"+
         		"private static final String endpointId = \"" + endpoint.getId() + "\";"+ 
         		"@CrossOrigin "+
         		 "\r\n" + method + "(path = \""+ path + "\")\r\n" +
         				"public ResponseEntity<String> getResponse() { " +
         				"String message = \"\";"+
         				"Response resp = responseService.findActiveResponse(endpointId, true);"+
         				"if(resp!=null){"+
         				"message = resp.getMessage();"
         				+ "}"
         				+ "else"
         				+ "{ "
         				+ "message = \"No Response Found \";"
         				+ "}"
         				+"return new ResponseEntity<String>(message, HttpStatus.OK); "
         				+ "	}"
         				+ "}";
  

         FileWriter writer = new FileWriter(sourceFile);
         writer.write(sourceCode);
         writer.close();
         return sourceFile;
    
	}
}
