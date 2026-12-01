package defpackage;
public enum wi7 implements d19 {
    UNKNOWN_EVENT(0),
    MESSAGE_DELIVERED(1),
    MESSAGE_OPEN(2);
    
    public final byte a;

    wi7(int i) {
        this.a = i;
    }

    @Override
    public final int a() {
        return this.a;
    }
}
