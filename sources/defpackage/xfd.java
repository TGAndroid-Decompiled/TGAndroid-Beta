package defpackage;

import android.os.Bundle;
public abstract class xfd {
    public Boolean a;
    public boolean b;
    public final fh0 c;
    public final int d;
    public final Bundle e;
    public final fh0 f;

    public xfd(fh0 fh0Var, int i, Bundle bundle) {
        this.f = fh0Var;
        Boolean bool = Boolean.TRUE;
        this.c = fh0Var;
        this.a = bool;
        this.b = false;
        this.d = i;
        this.e = bundle;
    }

    public abstract boolean a();

    public abstract void b(ru2 ru2Var);

    public final void c() {
        d();
        fh0 fh0Var = this.c;
        synchronized (fh0Var.q) {
            fh0Var.q.remove(this);
        }
    }

    public final void d() {
        synchronized (this) {
            this.a = null;
        }
    }
}
