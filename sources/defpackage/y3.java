package defpackage;
public final class y3 implements Runnable {
    public final jm9 a;
    public final le6 b;

    public y3(jm9 jm9Var, le6 le6Var) {
        this.a = jm9Var;
        this.b = le6Var;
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
