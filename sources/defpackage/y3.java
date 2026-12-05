package defpackage;
public final class y3 implements Runnable {
    public final jk9 a;
    public final gc6 b;

    public y3(jk9 jk9Var, gc6 gc6Var) {
        this.a = jk9Var;
        this.b = gc6Var;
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
