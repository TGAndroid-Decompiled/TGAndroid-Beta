package defpackage;
public enum yte implements pgf {
    CLASSIFICATION_UNKNOWN(0),
    CLASSIFICATION_NONE(1),
    CLASSIFICATION_ALL(2);
    
    public final byte a;

    yte(int i) {
        this.a = i;
    }

    @Override
    public final String toString() {
        return "<" + yte.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + ((int) this.a) + " name=" + name() + '>';
    }
}
