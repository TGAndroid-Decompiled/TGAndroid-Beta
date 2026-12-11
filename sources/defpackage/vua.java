package defpackage;
public final class vua {
    public static final vua b;
    public final qn4 a = new qn4();

    static {
        vua vuaVar = new vua();
        synchronized (vua.class) {
            b = vuaVar;
        }
    }
}
