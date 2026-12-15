package defpackage;
public final class yz5 extends v16 {
    public static final long f = cy.a.objectFieldOffset(yz5.class.getDeclaredField("_invoked$volatile"));
    private volatile int _invoked$volatile = 0;
    public final sv4 e;

    public yz5(sv4 sv4Var) {
        this.e = sv4Var;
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
