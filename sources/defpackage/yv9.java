package defpackage;

import java.io.Closeable;
public final class yv9 implements h46, Closeable {
    public final String a;
    public final xv9 b;
    public boolean c;

    public yv9(String str, xv9 xv9Var) {
        this.a = str;
        this.b = xv9Var;
    }

    public final void a(oo ooVar, c46 c46Var) {
        ooVar.getClass();
        c46Var.getClass();
        if (!this.c) {
            this.c = true;
            c46Var.a(this);
            ooVar.f(this.a, this.b.e);
            return;
        }
        wtb.i("Already attached to lifecycleOwner");
    }

    @Override
    public final void b(k46 k46Var, a46 a46Var) {
        if (a46Var == a46.ON_DESTROY) {
            this.c = false;
            k46Var.m().b(this);
        }
    }

    @Override
    public final void close() {
    }
}
