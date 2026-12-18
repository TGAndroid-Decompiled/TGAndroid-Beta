package defpackage;
public final class y3 implements Runnable {
    public final nt9 a;
    public final uj6 b;

    public y3(nt9 nt9Var, uj6 uj6Var) {
        this.a = nt9Var;
        this.b = uj6Var;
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
