package defpackage;
public enum xi7 implements a19 {
    UNKNOWN_OS(0),
    ANDROID(1),
    IOS(2),
    WEB(3);
    
    public final byte a;

    xi7(int i) {
        this.a = i;
    }

    @Override
    public final int a() {
        return this.a;
    }
}
