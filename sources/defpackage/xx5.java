package defpackage;
public final class xx5 extends vz5 {
    public static final long f = wx.a.objectFieldOffset(xx5.class.getDeclaredField("_invoked$volatile"));
    private volatile int _invoked$volatile = 0;
    public final av4 e;

    public xx5(av4 av4Var) {
        this.e = av4Var;
    }

    @Override
    public final boolean k() {
        return true;
    }

    @Override
    public final void l(Throwable th) {
        if (wx.a.compareAndSwapInt(this, f, 0, 1)) {
            this.e.invoke(th);
        }
    }
}
