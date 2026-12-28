package defpackage;
public final class zei extends vdi implements Runnable {
    public final Runnable n;

    public zei(Runnable runnable) {
        runnable.getClass();
        this.n = runnable;
    }

    @Override
    public final String a() {
        return ss6.o("task=[", this.n.toString(), "]");
    }

    @Override
    public final void run() {
        try {
            this.n.run();
        } catch (Error | RuntimeException e) {
            if (vdi.f.f(this, null, new odi(e))) {
                vdi.g(this);
            }
            throw e;
        }
    }
}
