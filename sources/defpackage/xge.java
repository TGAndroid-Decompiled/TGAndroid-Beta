package defpackage;
public enum xge {
    VOID(Void.class),
    INT(Integer.class),
    LONG(Long.class),
    FLOAT(Float.class),
    DOUBLE(Double.class),
    BOOLEAN(Boolean.class),
    STRING(String.class),
    BYTE_STRING(x7e.class),
    ENUM(Integer.class),
    MESSAGE(Object.class);
    
    public final Class a;

    static {
        x7e x7eVar = x7e.c;
    }

    xge(Class cls) {
        this.a = cls;
    }
}
