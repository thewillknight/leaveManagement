package local.leavemanagement.common.domain;

public abstract class AssertationConcern {

    protected AssertionConcern() {
        super(); // Optional, but explicit
    }

    protected void assertArgumentNotNull(Object object, String message) {
        if (object == null) {
            throw new IllegalArgumentException(message);
        }
    }


}
