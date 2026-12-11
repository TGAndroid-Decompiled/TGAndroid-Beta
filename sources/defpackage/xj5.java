package defpackage;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.CancellationException;
public final class xj5 extends tz2 implements eg3 {
    public final Handler c;
    public final boolean d;
    public final xj5 e;

    public xj5(Handler handler, boolean z) {
        xj5 xj5Var;
        this.c = handler;
        this.d = z;
        if (z) {
            xj5Var = this;
        } else {
            xj5Var = new xj5(handler, true);
        }
        this.e = xj5Var;
    }

    @Override
    public final nr3 a(long j, w0c w0cVar, qz2 qz2Var) {
        if (j > 4611686018427387903L) {
            j = 4611686018427387903L;
        }
        if (this.c.postDelayed(w0cVar, j)) {
            return new wj5(this, w0cVar, (byte) 0);
        }
        f(qz2Var, w0cVar);
        return zt7.a;
    }

    @Override
    public final void b(long j, gc1 gc1Var) {
        jzd jzdVar = new jzd(gc1Var, this, (byte) 5);
        if (j > 4611686018427387903L) {
            j = 4611686018427387903L;
        }
        if (this.c.postDelayed(jzdVar, j)) {
            gc1Var.u(new s43(this, jzdVar, (byte) 3));
        } else {
            f(gc1Var.e, jzdVar);
        }
    }

    @Override
    public final void c(qz2 qz2Var, Runnable runnable) {
        if (!this.c.post(runnable)) {
            f(qz2Var, runnable);
        }
    }

    @Override
    public final boolean d(qz2 qz2Var) {
        if (this.d && fx5.a(Looper.myLooper(), this.c.getLooper())) {
            return false;
        }
        return true;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof xj5) {
            xj5 xj5Var = (xj5) obj;
            if (xj5Var.c == this.c && xj5Var.d == this.d) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void f(qz2 qz2Var, Runnable runnable) {
        CancellationException cancellationException = new CancellationException("The task was rejected, the handler underlying the dispatcher '" + this + "' was closed");
        t06 t06Var = (t06) qz2Var.get(cl5.c);
        if (t06Var != null) {
            t06Var.cancel(cancellationException);
        }
        ye3 ye3Var = kr3.a;
        yd3.c.c(qz2Var, runnable);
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

    @Override
    public final String toString() {
        xj5 xj5Var;
        String str;
        ye3 ye3Var = kr3.a;
        xj5 xj5Var2 = vo6.a;
        if (this == xj5Var2) {
            str = "Dispatchers.Main";
        } else {
            try {
                xj5Var = xj5Var2.e;
            } catch (UnsupportedOperationException unused) {
                xj5Var = null;
            }
            if (this == xj5Var) {
                str = "Dispatchers.Main.immediate";
            } else {
                str = null;
            }
        }
        if (str == null) {
            String handler = this.c.toString();
            if (this.d) {
                return ah4.o(handler, ".immediate");
            }
            return handler;
        }
        return str;
    }
}
