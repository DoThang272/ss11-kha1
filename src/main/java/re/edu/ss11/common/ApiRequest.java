package re.edu.ss11.common;


import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ApiRequest<T> {
    private int code;
    private String message;
    private T data;
}
