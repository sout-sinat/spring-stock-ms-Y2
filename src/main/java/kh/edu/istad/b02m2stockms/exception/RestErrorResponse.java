package kh.edu.istad.b02m2stockms.exception;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalTime;

@Getter
@Setter
@AllArgsConstructor
@Builder
public class RestErrorResponse<T> {
    private  String message;
    private  Integer  status;
    private LocalTime timestamp;
    private T detail;


}
