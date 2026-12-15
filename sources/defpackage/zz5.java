package defpackage;
public final class zz5 extends w16 {
    public static final long f = cy.a.objectFieldOffset(zz5.class.getDeclaredField("_invoked$volatile"));
    private volatile int _invoked$volatile = 0;
    public final tv4 e;

    public zz5(tv4 tv4Var) {
        this.e = tv4Var;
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
