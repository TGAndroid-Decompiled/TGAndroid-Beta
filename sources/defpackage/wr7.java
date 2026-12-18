package defpackage;
public enum wr7 implements lc9 {
    UNKNOWN_OS(0),
    ANDROID(1),
    IOS(2),
    WEB(3);
    
    public final byte a;

    wr7(int i) {
        this.a = i;
    }

    @Override
    public final int a() {
        return this.a;
    }
}
