package defpackage;
public final class y3 implements Runnable {
    public final mm9 a;
    public final ne6 b;

    public y3(mm9 mm9Var, ne6 ne6Var) {
        this.a = mm9Var;
        this.b = ne6Var;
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
