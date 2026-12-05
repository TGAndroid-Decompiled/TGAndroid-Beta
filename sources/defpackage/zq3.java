package defpackage;
public final class zq3 implements Runnable {
    public final boolean a;
    public final zq5 b;

    public zq3(int i, zq5 zq5Var) {
        this.a = i;
        this.b = zq5Var;
    }

    @Override
    public final void run() {
        this.b.run();
    }
}
