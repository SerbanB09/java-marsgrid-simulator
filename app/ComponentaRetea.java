package app;

public abstract class ComponentaRetea {
    private String id;
    private boolean statusOperational;

    public ComponentaRetea() {}
    public ComponentaRetea(String id, boolean statusOperational) {
        this.id = id;
        this.statusOperational = statusOperational;
    }

    public String getId() {
        return id;
    }
    public void setId(String id) {
        this.id = id;
    }
    public boolean isOperational() {
        return statusOperational;
    }
    public void setOperational(boolean statusOperational) {
        this.statusOperational = statusOperational;
    }
}