package defpackage;
public final class z2g extends v1g implements Runnable {
    public final Runnable n;

    public z2g(Runnable runnable) {
        runnable.getClass();
        this.n = runnable;
    }

    @Override
    public final String a() {
        return ny6.m("task=[", this.n.toString(), "]");
    }

    @Override
    public final void run() {
        try {
            this.n.run();
        } catch (Error | RuntimeException e) {
            if (v1g.f.f(this, null, new o1g(e))) {
                v1g.g(this);
            }
            throw e;
        }
    }
}
