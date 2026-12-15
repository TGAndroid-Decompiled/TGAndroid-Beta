package defpackage;
public final class z2c extends j3a implements Runnable {
    public final long f;

    public z2c(long j, qz2 qz2Var) {
        super(qz2Var, qz2Var.getContext());
        this.f = j;
    }

    @Override
    public final String D() {
        return super.D() + "(timeMillis=" + this.f + ')';
    }

    @Override
    public final void run() {
        mte.b(this.d);
        i(new y2c("Timed out waiting for " + this.f + " ms", this));
    }
}
