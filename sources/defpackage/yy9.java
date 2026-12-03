package defpackage;

import java.io.Closeable;
public final class yy9 implements b76, Closeable {
    public final String a;
    public final xy9 b;
    public boolean c;

    public yy9(String str, xy9 xy9Var) {
        this.a = str;
        this.b = xy9Var;
    }

    public final void a(ap apVar, w66 w66Var) {
        apVar.getClass();
        w66Var.getClass();
        if (!this.c) {
            this.c = true;
            w66Var.a(this);
            apVar.f(this.a, this.b.e);
            return;
        }
        jnb.g("Already attached to lifecycleOwner");
    }

    @Override
    public final void b(e76 e76Var, u66 u66Var) {
        if (u66Var == u66.ON_DESTROY) {
            this.c = false;
            e76Var.m().b(this);
        }
    }

    @Override
    public final void close() {
    }
}
