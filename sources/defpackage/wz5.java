package defpackage;
public final class wz5 extends t16 {
    public static final long f = cy.a.objectFieldOffset(wz5.class.getDeclaredField("_invoked$volatile"));
    private volatile int _invoked$volatile = 0;
    public final qv4 e;

    public wz5(qv4 qv4Var) {
        this.e = qv4Var;
    }

    @Override
    public final boolean k() {
        return true;
    }

    @Override
    public final void l(Throwable th) {
        if (cy.a.compareAndSwapInt(this, f, 0, 1)) {
            this.e.invoke(th);
        }
    }
}
