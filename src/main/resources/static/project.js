/**
 * 
 */


$(document).ready(function() {

clearProjectEndpoint();
setProjectsList();

$("#createProject").click(function() {

			var projectName = $('input[name=project_name]').val();
			var projectDiscription = $('textarea[name=project_description]').val();
			var userId = getCookie("userId");
			console.log('userId' + userId);
			var data = {
				"name" : projectName,
				"description" : projectDiscription
			};
			$.ajax({
						type : "POST",
						url : "/users/" + userId + "/projects",
						contentType : "application/json",
						data : JSON.stringify(data),
						success : function(project) {
							$("#projects").append('<li id="project'	+ project.id
													+ '"><a href="#" onclick="viewProject('	+ project.id
													+ ', \'' + project.name
													+ '\', ' + project.deployed
													+ ')">' + project.name
													+ '</a></li>');
							},
						dataType : 'json'
					});
		});

});
