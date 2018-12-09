To Run Application:

1. Go to application.properties 
2. Change values of spring.data.mongodb.host, spring.data.mongodb.port and spring.data.mongodb.database
3. If running for first time, change 'spring.jpa.hibernate.ddl-auto' value to 'create'. Otherwise, it should be 'update'.
4. Open a command prompt, go to root folder and run 'gradle build --continuous'.
5. Open a second command prompt and run command 'gradle bootRun'
