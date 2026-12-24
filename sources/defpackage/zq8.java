package defpackage;

import android.os.Looper;
public final class zq8 {
    public final yq8 a;
    public final y94 b;
    public byte c;
    public Object d;
    public final Looper e;
    public boolean f;

    public zq8(y94 y94Var, yq8 yq8Var, y4c y4cVar, int i, Looper looper) {
        this.b = y94Var;
        this.a = yq8Var;
        this.e = looper;
    }

    public final synchronized void a(boolean z) {
        notifyAll();
    }

    public final void b() {
        vaf.p(!this.f);
        this.f = true;
        y94 y94Var = this.b;
        if (!y94Var.a0 && y94Var.r.getThread().isAlive()) {
            y94Var.h.c(14, this).b();
            return;
        }
        rtd.f("ExoPlayerImplInternal", "Ignoring messages sent after release.");
        a(false);
    }
}
