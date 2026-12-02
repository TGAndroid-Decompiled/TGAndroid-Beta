package defpackage;

import java.io.Closeable;
public final class zy9 implements c76, Closeable {
    public final String a;
    public final yy9 b;
    public boolean c;

    public zy9(String str, yy9 yy9Var) {
        this.a = str;
        this.b = yy9Var;
    }

    public final void a(ap apVar, x66 x66Var) {
        apVar.getClass();
        x66Var.getClass();
        if (!this.c) {
            this.c = true;
            x66Var.a(this);
            apVar.f(this.a, this.b.e);
            return;
        }
        knb.g("Already attached to lifecycleOwner");
    }

    @Override
    public final void b(f76 f76Var, v66 v66Var) {
        if (v66Var == v66.ON_DESTROY) {
            this.c = false;
            f76Var.m().b(this);
        }
    }

    @Override
    public final void close() {
    }
}
