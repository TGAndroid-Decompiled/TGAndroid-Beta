package defpackage;

import android.os.Looper;
public final class xi8 {
    public final wi8 a;
    public final f84 b;
    public byte c;
    public Object d;
    public final Looper e;
    public boolean f;

    public xi8(f84 f84Var, wi8 wi8Var, cvb cvbVar, int i, Looper looper) {
        this.b = f84Var;
        this.a = wi8Var;
        this.e = looper;
    }

    public final synchronized void a(boolean z) {
        notifyAll();
    }

    public final void b() {
        kze.p(!this.f);
        this.f = true;
        f84 f84Var = this.b;
        if (!f84Var.a0 && f84Var.r.getThread().isAlive()) {
            f84Var.h.c(14, this).b();
            return;
        }
        rid.f("ExoPlayerImplInternal", "Ignoring messages sent after release.");
        a(false);
    }
}
