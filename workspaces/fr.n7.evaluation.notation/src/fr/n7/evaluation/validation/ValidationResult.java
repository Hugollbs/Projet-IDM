package fr.n7.evaluation.validation;

import java.util.ArrayList;
import java.util.List;
import org.eclipse.emf.ecore.EObject;

public class ValidationResult {
    public static class ValidationError {
        public final EObject object;
        public final String message;
        public ValidationError(EObject object, String message) {
            this.object = object;
            this.message = message;
        }
        @Override
        public String toString() { return "[ERREUR] " + message + " sur " + object; }
    }
    private final List<ValidationError> errors = new ArrayList<>();
    public void recordIfFailed(boolean condition, EObject obj, String message) {
        if (!condition) errors.add(new ValidationError(obj, message));
    }
    public List<ValidationError> getErrors() { return errors; }
    public boolean isValid() { return errors.isEmpty(); }
}
