package defpackage;
public enum yi7 implements n19 {
    UNKNOWN_EVENT(0),
    MESSAGE_DELIVERED(1),
    MESSAGE_OPEN(2);
    
    public final byte a;

    yi7(int i) {
        this.a = i;
    }

    @Override
    public final int a() {
        return this.a;
    }
}
