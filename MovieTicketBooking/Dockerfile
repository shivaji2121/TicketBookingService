FROM openjdk:21-alpine
ARG JAR_FILE=target/MovieTicketBooking-0.0.1-SNAPSHOT.jar
ADD ${JAR_FILE} movieticketbooking.jar
ENTRYPOINT ["java","-jar","/movieticketbooking.jar"]