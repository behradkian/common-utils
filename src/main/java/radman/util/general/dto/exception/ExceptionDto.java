package radman.util.general.dto.exception;

import org.apache.http.HttpStatus;

import java.io.Serial;
import java.io.Serializable;
import java.time.Instant;
import java.util.Map;

public class ExceptionDto implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;
    private String code;
    private String message;
    private Instant timestamp;
    private HttpStatus httpStatus;
    private String type;
    private Map<String, Object> params;
}
