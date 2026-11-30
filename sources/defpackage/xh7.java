package defpackage;
public enum xh7 implements a09 {
    UNKNOWN_OS(0),
    ANDROID(1),
    IOS(2),
    WEB(3);
    
    public final byte a;

    xh7(int i) {
        this.a = i;
    }

    @Override
    public final int a() {
        return this.a;
    }
}
