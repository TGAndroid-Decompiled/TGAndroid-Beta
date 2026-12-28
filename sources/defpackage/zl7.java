package defpackage;
public enum zl7 implements c59 {
    UNKNOWN_EVENT(0),
    MESSAGE_DELIVERED(1),
    MESSAGE_OPEN(2);
    
    public final byte a;

    zl7(int i) {
        this.a = i;
    }

    @Override
    public final int a() {
        return this.a;
    }
}
