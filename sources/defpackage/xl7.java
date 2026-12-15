package defpackage;
public enum xl7 implements n59 {
    UNKNOWN_EVENT(0),
    MESSAGE_DELIVERED(1),
    MESSAGE_OPEN(2);
    
    public final byte a;

    xl7(int i) {
        this.a = i;
    }

    @Override
    public final int a() {
        return this.a;
    }
}
