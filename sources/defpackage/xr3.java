package defpackage;
public final class xr3 implements Runnable {
    public final boolean a;
    public final jt5 b;

    public xr3(int i, jt5 jt5Var) {
        this.a = i;
        this.b = jt5Var;
    }

    @Override
    public final void run() {
        this.b.run();
    }
}
