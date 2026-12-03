package defpackage;
public final class zq3 implements Runnable {
    public final boolean a;
    public final sq5 b;

    public zq3(int i, sq5 sq5Var) {
        this.a = i;
        this.b = sq5Var;
    }

    @Override
    public final void run() {
        this.b.run();
    }
}
