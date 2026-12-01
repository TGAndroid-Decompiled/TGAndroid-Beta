package defpackage;
public final class y3 implements Runnable {
    public final ni9 a;
    public final bb6 b;

    public y3(ni9 ni9Var, bb6 bb6Var) {
        this.a = ni9Var;
        this.b = bb6Var;
    }

    @Override
    public final void run() {
        if (this.a.a == this) {
            if (b4.f.b(this.a, this, b4.h(this.b))) {
                b4.e(this.a);
            }
        }
    }
}
