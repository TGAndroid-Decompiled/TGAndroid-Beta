package defpackage;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.CancellationException;
public final class wq5 extends n23 implements kk3 {
    public final Handler c;
    public final boolean d;
    public final wq5 e;

    public wq5(Handler handler, boolean z) {
        wq5 wq5Var;
        this.c = handler;
        this.d = z;
        if (z) {
            wq5Var = this;
        } else {
            wq5Var = new wq5(handler, true);
        }
        this.e = wq5Var;
    }

    @Override
    public final aw3 a(long j, ndc ndcVar, k23 k23Var) {
        if (j > 4611686018427387903L) {
            j = 4611686018427387903L;
        }
        if (this.c.postDelayed(ndcVar, j)) {
            return new vq5(this, ndcVar, (byte) 0);
        }
        i(k23Var, ndcVar);
        return p28.a;
    }

    @Override
    public final void b(long j, zd1 zd1Var) {
        mee meeVar = new mee(zd1Var, this, (byte) 5);
        if (j > 4611686018427387903L) {
            j = 4611686018427387903L;
        }
        if (this.c.postDelayed(meeVar, j)) {
            zd1Var.u(new o73(this, meeVar, (byte) 3));
        } else {
            i(zd1Var.e, meeVar);
        }
    }

    @Override
    public final void d(k23 k23Var, Runnable runnable) {
        if (!this.c.post(runnable)) {
            i(k23Var, runnable);
        }
    }

    @Override
    public final boolean e(k23 k23Var) {
        if (this.d && q46.a(Looper.myLooper(), this.c.getLooper())) {
            return false;
        }
        return true;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof wq5) {
            wq5 wq5Var = (wq5) obj;
            if (wq5Var.c == this.c && wq5Var.d == this.d) {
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

    public final void i(k23 k23Var, Runnable runnable) {
        CancellationException cancellationException = new CancellationException("The task was rejected, the handler underlying the dispatcher '" + this + "' was closed");
        h86 h86Var = (h86) k23Var.get(nu7.b);
        if (h86Var != null) {
            h86Var.cancel(cancellationException);
        }
        mi3 mi3Var = xv3.a;
        kh3.c.d(k23Var, runnable);
    }

    @Override
    public final String toString() {
        wq5 wq5Var;
        String str;
        mi3 mi3Var = xv3.a;
        wq5 wq5Var2 = mw6.a;
        if (this == wq5Var2) {
            str = "Dispatchers.Main";
        } else {
            try {
                wq5Var = wq5Var2.e;
            } catch (UnsupportedOperationException unused) {
                wq5Var = null;
            }
            if (this == wq5Var) {
                str = "Dispatchers.Main.immediate";
            } else {
                str = null;
            }
        }
        if (str == null) {
            String handler = this.c.toString();
            if (this.d) {
                return rl4.q(handler, ".immediate");
            }
            return handler;
        }
        return str;
    }
}
