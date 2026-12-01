package defpackage;
public enum wi7 implements a19 {
    UNKNOWN(0),
    DATA_MESSAGE(1),
    TOPIC(2),
    DISPLAY_NOTIFICATION(3);
    
    public final byte a;

    wi7(int i) {
        this.a = i;
    }

    @Override
    public final int a() {
        return this.a;
    }
}
