package defpackage;

import android.os.Bundle;
public abstract class xud {
    public Boolean a;
    public boolean b;
    public final di0 c;
    public final int d;
    public final Bundle e;
    public final di0 f;

    public xud(di0 di0Var, int i, Bundle bundle) {
        this.f = di0Var;
        Boolean bool = Boolean.TRUE;
        this.c = di0Var;
        this.a = bool;
        this.b = false;
        this.d = i;
        this.e = bundle;
    }

    public abstract boolean a();

    public abstract void b(sw2 sw2Var);

    public final void c() {
        d();
        di0 di0Var = this.c;
        synchronized (di0Var.q) {
            di0Var.q.remove(this);
        }
    }

    public final void d() {
        synchronized (this) {
            this.a = null;
        }
    }
}
