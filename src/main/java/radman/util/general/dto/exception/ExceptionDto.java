package radman.util.general.dto.exception;

import lombok.Getter;
import lombok.Setter;
import org.apache.http.HttpStatus;

import java.io.Serial;
import java.io.Serializable;
import java.time.Instant;
import java.util.Map;

@Setter
@Getter
public class ExceptionDto implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;
    private String code;
    private String message;
    private Instant timestamp;
    private HttpStatus httpStatus;
    private String type;
    private Map<String, Object> params;

    @Override
    public String toString() {
        return "ExceptionDto{" +
                "code='" + code + '\'' +
                ", message='" + message + '\'' +
                ", timestamp=" + timestamp +
                ", httpStatus=" + httpStatus +
                ", type='" + type + '\'' +
                ", params=" + params +
                '}';
    }
}
