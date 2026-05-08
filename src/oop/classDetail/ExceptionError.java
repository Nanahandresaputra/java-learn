package oop.classDetail;

// membuat class exception custom sendiri
class ValidationException extends Throwable {
    // message sudah disediakan di parent class Throwable nya
    ValidationException(String message) {
        super(message);
    }
}



// imppplementasi di class lain


// contoh class utils
class ValidationReqUtil {

    public static void validate (LoginServices loginServices) throws ValidationException{
        if(loginServices.username == null){
           throw  new ValidationException("username is null");
        } else if(loginServices.username.isBlank()){
            throw new ValidationException("username is blank"); 
        } else if(loginServices.password == null){
            throw new ValidationException("password is null");
        } else if(loginServices.password.isBlank()){
            throw new ValidationException("password is blank");
        }
    }
    
}


// contoh class ketika memanggil utils nya
class LoginServices {
    String username;
    String password;

   LoginServices(String username, String password) {
    this.username = username;
    this.password = password;
    }
}