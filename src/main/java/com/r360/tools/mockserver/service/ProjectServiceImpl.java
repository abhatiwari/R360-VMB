package com.r360.tools.mockserver.service;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;

import javax.tools.JavaCompiler;
import javax.tools.JavaFileObject;
import javax.tools.StandardJavaFileManager;
import javax.tools.StandardLocation;
import javax.tools.ToolProvider;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;


import com.r360.tools.mockserver.model.Endpoint;
import com.r360.tools.mockserver.model.Project;
import com.r360.tools.mockserver.repository.mysql.*;

@Service
public class ProjectServiceImpl implements ProjectService {

	@Autowired
	ProjectRepository projectRepository;
	
	@Autowired
	EndpointRepository endpointRepository;
	
	 @Value("${sub.src.path}")
	 private String srcPath;

	public Project save(Project project) {
		Project pro = projectRepository.save(project);
		
		return pro;
	}

	public Boolean deployEndpoints(Long projectId) throws IOException {
		
		boolean result = true;
		
		List<Endpoint> endpoints = endpointRepository.findByProjectId(projectId);
		Project project = findById(projectId);
		
		for(Endpoint endpoint : endpoints) {
			File srcFile = createSource(endpoint, project.getUser().getPhone());
			if(!srcFile.exists()) {
				result = false;
			}
			
		}
		
		if(result) {
			project.setDeployed(true);
			projectRepository.save(project);
		}
		
		return result;
	}
	
	
	
/*public Boolean deployEndpoint(Long endpointId) throws IOException {
		
		boolean result = true;
		
		//List<Endpoint> endpoints = endpointRepository.findByProjectId(projectId);
		Project project = findById(en);
		
		for(Endpoint endpoint : endpoints) {
			File srcFile = createSource(endpoint, project.getUser().getPhone());
			if(!srcFile.exists()) {
				result = false;
			}
			
		}
		
		if(result) {
			project.setDeployed(true);
			projectRepository.save(project);
		}
		
		return result;
	}*/
	/*
	 * try {
			generateAndDeploy(""+pro.getId());
		} catch (IOException e) {
			e.printStackTrace();
			return pro;
		}
	 * 
	 * */
	
	
	public Project findById(Long id) {
		return projectRepository.findById(id).orElse(null);
	}

	public void delete(Long id) {
		projectRepository.deleteById(id);
	}

	@Override
	public List<Project> findAll(String userId) {
		return projectRepository.findByUserPhoneOrderByTimestamp(userId);
	}
	
	

public boolean generateController (Project project) throws IOException {
		
		Endpoint endpoint = new Endpoint();
        
        endpoint.setJsonBody("name=123,test=true");
        endpoint.setHeaders("Authorization=Basic 251d5sdfdfg45fh4/sd5=, Method=POST");
        endpoint.setUrl("/getcities/2");
        endpoint.setEndPointName("Test");
        endpoint.setId(5678l);
         
        Project p = new Project();
        p.setId(5662452278l);
        endpoint.setProject(p);
        
        File sourceFile = createSource(endpoint, "12548");
        File destination = new File("template/WEB-INF/classes");
        //System.out.println(" sourceFile " + sourceFile.getAbsolutePath());
         //System.out.println(">>>>>>>>>>>>>> "+System.getProperty("java.class.path"));
         List<String> options = Arrays.asList("-classpath", System.getProperty("java.class.path")+";F:\\Abha\\Upwork\\Reward360\\Merged\\MockServer\\template\\WEB-INF\\classes\\*", "-d", destination.getPath());

         // compile the source file
        JavaCompiler compiler = ToolProvider.getSystemJavaCompiler();
         StandardJavaFileManager fileManager = compiler.getStandardFileManager(null, null, null);
         
         //System.out.println("fileManager : " + fileManager);
         if(!destination.exists()) {
        	 destination.mkdirs();
         }
         
         fileManager.setLocation(StandardLocation.CLASS_OUTPUT, Arrays.asList(destination));
         Iterable<? extends JavaFileObject> compilationUnits = fileManager.getJavaFileObjectsFromFiles(Arrays.asList(sourceFile));
        boolean result = compiler.getTask(null, null, null, options, null, compilationUnits).call();
        fileManager.close();
         
      /*   System.out.println("Compilation result : " + result);
         if(result) {
        	 
 			try {
 			 
 			ProcessBuilder pb = new ProcessBuilder("C:\\Program Files\\Java\\jdk1.8.0_151\\bin\\jar.exe", "cvf",  endpoint.getProjectId().getId() + ".war", "-C", "template", ".");
 			Process p1 = pb.start();


 			p1.waitFor();
        	   int returnValue = p1.exitValue();
        	   System.out.println("exit value : " + returnValue);

					} catch (InterruptedException e) {
						e.printStackTrace();
					}
         }*/
         
         

		return result;
	}
	
private File createSource(Endpoint endpoint, String userId) throws IOException {
		
    	String className = endpoint.getEndPointName() + endpoint.getProject().getId();
    	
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
         		//"private static final String endpointName = \"" + endpoint.getEndPointName() + "\";"+ 
         		"@CrossOrigin"+

         		 "\r\n" + method + "(path = \""+ userId +".e"+ endpoint.getUrl()  + "\")\r\n" +
         				//"public ResponseEntity<Response> getResponse() { " +
         				"public ResponseEntity<String> getResponse() { " +
         				"Response resp = responseService.findActiveResponse(endpointId, true);"+
         				"return new ResponseEntity<String>(resp.getMessage(), HttpStatus.OK);"
         				+ "	}"
         				+ "}";
  

         FileWriter writer = new FileWriter(sourceFile);
         writer.write(sourceCode);
         writer.close();
         return sourceFile;
    
	}

/*private void buildAndDeploy(String warName) {
	
   	 
		try {
		 
		//ProcessBuilder pb = new ProcessBuilder("C:\\Program Files\\Java\\jdk1.8.0_151\\bin\\jar.exe", "cvf",  warName + ".war", "-C", "template", ".");
		ProcessBuilder pb = new ProcessBuilder("gradle", "tasks");
		pb.directory(new File("userendpoints"));
		Process p1 = pb.start();

		p1.waitFor();
		int returnValue = p1.exitValue();
   	   
		if(returnValue==0) {
   		   System.out.println("User Endpoints successfully deployed !!");
   		   
   		   ProcessBuilder pb1 = new ProcessBuilder("gradle", "tasks");
   		   pb1.directory(new File("userendpoints"));
   		   Process p2 = pb.start();
   		p1.waitFor();
		 returnValue = p1.exitValue();
		 if(returnValue==0) {
			 System.out.println("Application restarted ");
		 }
   		   
   		 //  Files.copy(new Path("template/"+warName+".war"), "");
   		//Path source  = Paths.get(warName+".war");
   		//Path target = Paths.get("F:\\Abha\\tomcat7\\webapps\\"+warName+".war");

   		try {
   		    Files.copy(source, target, StandardCopyOption.REPLACE_EXISTING);
   		} catch(FileAlreadyExistsException fae) {
   		    fae.printStackTrace();
   		} catch (IOException e) {
   		    e.printStackTrace();
   		}
   		   
   	   }

				} catch (InterruptedException | IOException e) {
					e.printStackTrace();
				}
    
    
    
}*/


}