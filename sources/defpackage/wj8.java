package defpackage;

import android.os.Looper;
public final class wj8 {
    public final vj8 a;
    public final n74 b;
    public byte c;
    public Object d;
    public final Looper e;
    public boolean f;

    public wj8(n74 n74Var, vj8 vj8Var, xvb xvbVar, int i, Looper looper) {
        this.b = n74Var;
        this.a = vj8Var;
        this.e = looper;
    }

    public final synchronized void a(boolean z) {
        notifyAll();
    }

    public final void b() {
        u0f.p(!this.f);
        this.f = true;
        n74 n74Var = this.b;
        if (!n74Var.a0 && n74Var.r.getThread().isAlive()) {
            n74Var.h.c(14, this).b();
            return;
        }
        xjd.f("ExoPlayerImplInternal", "Ignoring messages sent after release.");
        a(false);
    }
}
