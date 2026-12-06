package youcode.ma.SkillCheckAI.exceptions;

public class ErrorServiceException extends RuntimeException {

    public ErrorServiceException(String message) {
        super(message);
    }

    public ErrorServiceException(String message, Throwable cause) {
        super(message, cause);
    }
}
