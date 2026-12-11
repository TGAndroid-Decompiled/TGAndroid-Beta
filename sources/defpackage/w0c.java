package defpackage;
public final class w0c extends x1a implements Runnable {
    public final long f;

    public w0c(long j, dz2 dz2Var) {
        super(dz2Var, dz2Var.getContext());
        this.f = j;
    }

    @Override
    public final String D() {
        return super.D() + "(timeMillis=" + this.f + ')';
    }

    @Override
    public final void run() {
        ere.b(this.d);
        i(new v0c("Timed out waiting for " + this.f + " ms", this));
    }
}
