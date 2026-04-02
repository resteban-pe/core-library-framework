package pe.resteban.core.exception;

public class NotFoundException extends BusinessException {

    public NotFoundException(String resourceName, String id) {
        super("NOT_FOUND", resourceName + " not found with id: " + id, 404);
    }
}
