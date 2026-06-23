Intructions of how to run and test the application

1. Clone the project and checkout "develop" branch
2. Build an image using the following docker command (requires docker to be installed on your machine):
   
   docker build -t fraud-app-docker.jar .
   
4. Then run the image using the following command:

   docker run -p 9090:8080 fraud-app-docker.jar
   
6. Open docker desktop under "Containers" and locate your image:
   <img width="2868" height="708" alt="image" src="https://github.com/user-attachments/assets/61e6aef8-e9c8-46ec-838e-a556c8df49f4" />

7. Column - Port(s) click on the arrow to view the following:

   5.a) Database: http://localhost:9090/h2-console
     -JDBS URL: jdbc:h2:mem:fraudappdb
     -User Name: sa
     -Password: password
     <img width="1526" height="700" alt="image" src="https://github.com/user-attachments/assets/7292af67-bff3-461c-9b7c-0ead4f3a6444" />


    5.b) Swagger docs: http://localhost:9090/swagger-ui.html
     -You may use swagger or postman for testing
   <img width="1428" height="751" alt="Screenshot 2026-06-23 at 18 47 52" src="https://github.com/user-attachments/assets/57c354eb-3040-4a55-8e9a-0559013afc4a" />

   






