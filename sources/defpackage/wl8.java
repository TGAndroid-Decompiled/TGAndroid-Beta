package defpackage;

import android.os.Looper;
public final class wl8 {
    public final vl8 a;
    public final o84 b;
    public byte c;
    public Object d;
    public final Looper e;
    public boolean f;

    public wl8(o84 o84Var, vl8 vl8Var, zye zyeVar, int i, Looper looper) {
        this.b = o84Var;
        this.a = vl8Var;
        this.e = looper;
    }

    public final synchronized void a(boolean z) {
        notifyAll();
    }

    public final void b() {
        a7i.q(!this.f);
        this.f = true;
        o84 o84Var = this.b;
        if (!o84Var.d0 && o84Var.r.getThread().isAlive()) {
            o84Var.h.c(14, this).b();
            return;
        }
        log.g("ExoPlayerImplInternal", "Ignoring messages sent after release.");
        a(false);
    }
}
