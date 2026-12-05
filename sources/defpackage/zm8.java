package defpackage;

import android.os.Looper;
public final class zm8 {
    public final ym8 a;
    public final d94 b;
    public byte c;
    public Object d;
    public final Looper e;
    public boolean f;

    public zm8(d94 d94Var, ym8 ym8Var, nzb nzbVar, int i, Looper looper) {
        this.b = d94Var;
        this.a = ym8Var;
        this.e = looper;
    }

    public final synchronized void a(boolean z) {
        notifyAll();
    }

    public final void b() {
        q4f.p(!this.f);
        this.f = true;
        d94 d94Var = this.b;
        if (!d94Var.a0 && d94Var.r.getThread().isAlive()) {
            d94Var.h.c(14, this).b();
            return;
        }
        qnd.f("ExoPlayerImplInternal", "Ignoring messages sent after release.");
        a(false);
    }
}
