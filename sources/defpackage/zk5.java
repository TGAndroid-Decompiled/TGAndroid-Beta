package defpackage;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.CancellationException;
public final class zk5 extends kz2 implements gh3 {
    public final Handler c;
    public final boolean d;
    public final zk5 e;

    public zk5(Handler handler, boolean z) {
        zk5 zk5Var;
        this.c = handler;
        this.d = z;
        if (z) {
            zk5Var = this;
        } else {
            zk5Var = new zk5(handler, true);
        }
        this.e = zk5Var;
    }

    @Override
    public final ts3 a(long j, tne tneVar, hz2 hz2Var) {
        if (j > 4611686018427387903L) {
            j = 4611686018427387903L;
        }
        if (this.c.postDelayed(tneVar, j)) {
            return new yk5(this, tneVar, (byte) 0);
        }
        i(hz2Var, tneVar);
        return fv7.a;
    }

    @Override
    public final void b(long j, lc1 lc1Var) {
        zng zngVar = new zng(lc1Var, this, (byte) 5);
        if (j > 4611686018427387903L) {
            j = 4611686018427387903L;
        }
        if (this.c.postDelayed(zngVar, j)) {
            lc1Var.u(new i43(this, zngVar, (byte) 3));
        } else {
            i(lc1Var.e, zngVar);
        }
    }

    @Override
    public final void d(hz2 hz2Var, Runnable runnable) {
        if (!this.c.post(runnable)) {
            i(hz2Var, runnable);
        }
    }

    @Override
    public final boolean e(hz2 hz2Var) {
        if (this.d && uy5.a(Looper.myLooper(), this.c.getLooper())) {
            return false;
        }
        return true;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof zk5) {
            zk5 zk5Var = (zk5) obj;
            if (zk5Var.c == this.c && zk5Var.d == this.d) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int identityHashCode = System.identityHashCode(this.c);
        if (this.d) {
            i = 1231;
        } else {
            i = 1237;
        }
        return identityHashCode ^ i;
    }

    public final void i(hz2 hz2Var, Runnable runnable) {
        CancellationException cancellationException = new CancellationException("The task was rejected, the handler underlying the dispatcher '" + this + "' was closed");
        h26 h26Var = (h26) hz2Var.get(gn7.b);
        if (h26Var != null) {
            h26Var.cancel(cancellationException);
        }
        jf3 jf3Var = qs3.a;
        he3.c.d(hz2Var, runnable);
    }

    @Override
    public final String toString() {
        zk5 zk5Var;
        String str;
        jf3 jf3Var = qs3.a;
        zk5 zk5Var2 = xp6.a;
        if (this == zk5Var2) {
            str = "Dispatchers.Main";
        } else {
            try {
                zk5Var = zk5Var2.e;
            } catch (UnsupportedOperationException unused) {
                zk5Var = null;
            }
            if (this == zk5Var) {
                str = "Dispatchers.Main.immediate";
            } else {
                str = null;
            }
        }
        if (str == null) {
            String handler = this.c.toString();
            if (this.d) {
                return rh4.q(handler, ".immediate");
            }
            return handler;
        }
        return str;
    }
}
