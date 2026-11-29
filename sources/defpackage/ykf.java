package defpackage;
public final class ykf extends ujf implements Runnable {
    public final Runnable n;

    public ykf(Runnable runnable) {
        runnable.getClass();
        this.n = runnable;
    }

    @Override
    public final String a() {
        return te4.y("task=[", this.n.toString(), "]");
    }

    @Override
    public final void run() {
        try {
            this.n.run();
        } catch (Error | RuntimeException e) {
            if (ujf.f.f(this, null, new njf(e))) {
                ujf.g(this);
            }
            throw e;
        }
    }
}
