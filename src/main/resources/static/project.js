/**


 * 
 */



$( document ).ready(function() {
	
	setProjectsList();
	/* var userId = getCookie("userId");
	 var projectId = getCookie("projectId");

	 $('input[name=projectId]').val(projectId);
	 $('input[name=userId]').val(userId);

	 
	 console.log("userId" + userId);
	 $.ajax({
		  type: "GET",
		  url: "/users/"+userId+"/projects",
		  contentType : "application/json",
		  //data: JSON.stringify(data),
		  success: function(data) {
			  console.log(data.length);
			 //$('#projects').empty();
				//$('#project_drop').append('<option value=""> Select Project </option>');
			 // var projects = $('#projects');
				//console.log('projects : ' + projects);
				
				for (var i=0;  i<data.length ; i++){
					console.log("data :: " + data[i].name);
					//$('#project_drop').append('<option value='+ data[i].id+'  id='+ data[i].id+'>'+ data[i].name +'</option>');
					$("#projects").append('<li><a href="#"  onclick="viewProject('+ data[i].id +')">'+ data[i].name +'</a></li>')
				}
			 },
		  dataType: 'json'
		});	*/
	 
$("#createProject").click( function() {
	
	var projectName = $('input[name=project_name]').val();
	var projectDiscription = $('textarea[name=project_description]').val();
	 var userId = getCookie("userId");
	console.log('userId' + userId);
	var data = {"name": projectName  , "description": projectDiscription };
	 $.ajax({
	  type: "POST",
	  url: "/users/"+userId+"/projects",
	  contentType : "application/json",
	  data: JSON.stringify(data),
	  success: function(project) { 
 		  //jsonOld = JSON.parse(project);
		 // console.log(jsonOld);
		 // $("#info").html(jsonOld.message);  
		  $("#projects").append('<li id="project'+project.id+'"><a href="#" onclick="viewProject('+ project.id +', \''+ project.name +'\', '+ project.deployed +')">'+ project.name +'</a></li>');
		 },
	  dataType: 'json'
	}); 
});

/*$("#project_drop").change( function() {
	
	var projectId = $('#project_drop').val();
	console.log('projectId' + projectId);
	
	 document.cookie = "projectId="+ projectId;	
	 setTimeout(window.location.href="/endpoint.html", 4000);
});*/
});
/*
function viewProject(projectId) {
		console.log('projectId : ' + projectId); 
	 document.cookie = "projectId="+ projectId;	
	 setTimeout(window.location.href="/endpoint.html", 4000);
	
}
*/