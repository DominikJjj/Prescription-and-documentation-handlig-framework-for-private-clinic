package s27400.pjatk.masfinal.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.BAD_REQUEST)
public class MyBusinessException extends RuntimeException{
    public MyBusinessException(String mess){
        super(mess);
    }
}
