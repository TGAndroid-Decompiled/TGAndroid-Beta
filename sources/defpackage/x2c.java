package defpackage;
public final class x2c extends h3a implements Runnable {
    public final long f;

    public x2c(long j, qz2 qz2Var) {
        super(qz2Var, qz2Var.getContext());
        this.f = j;
    }

    @Override
    public final String D() {
        return super.D() + "(timeMillis=" + this.f + ')';
    }

    @Override
    public final void run() {
        kte.b(this.d);
        i(new w2c("Timed out waiting for " + this.f + " ms", this));
    }
}
