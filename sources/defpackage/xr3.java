package defpackage;
public final class xr3 implements Runnable {
    public final boolean a;
    public final ht5 b;

    public xr3(int i, ht5 ht5Var) {
        this.a = i;
        this.b = ht5Var;
    }

    @Override
    public final void run() {
        this.b.run();
    }
}
