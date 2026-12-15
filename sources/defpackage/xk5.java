package defpackage;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.CancellationException;
public final class xk5 extends g03 implements rg3 {
    public final Handler c;
    public final boolean d;
    public final xk5 e;

    public xk5(Handler handler, boolean z) {
        xk5 xk5Var;
        this.c = handler;
        this.d = z;
        if (z) {
            xk5Var = this;
        } else {
            xk5Var = new xk5(handler, true);
        }
        this.e = xk5Var;
    }

    @Override
    public final es3 a(long j, z2c z2cVar, d03 d03Var) {
        if (j > 4611686018427387903L) {
            j = 4611686018427387903L;
        }
        if (this.c.postDelayed(z2cVar, j)) {
            return new wk5(this, z2cVar, (byte) 0);
        }
        f(d03Var, z2cVar);
        return bv7.a;
    }

    @Override
    public final void b(long j, jc1 jc1Var) {
        p1e p1eVar = new p1e(jc1Var, this, (byte) 5);
        if (j > 4611686018427387903L) {
            j = 4611686018427387903L;
        }
        if (this.c.postDelayed(p1eVar, j)) {
            jc1Var.u(new g53(this, p1eVar, (byte) 3));
        } else {
            f(jc1Var.e, p1eVar);
        }
    }

    @Override
    public final void c(d03 d03Var, Runnable runnable) {
        if (!this.c.post(runnable)) {
            f(d03Var, runnable);
        }
    }

    @Override
    public final boolean d(d03 d03Var) {
        if (this.d && gy5.a(Looper.myLooper(), this.c.getLooper())) {
            return false;
        }
        return true;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof xk5) {
            xk5 xk5Var = (xk5) obj;
            if (xk5Var.c == this.c && xk5Var.d == this.d) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void f(d03 d03Var, Runnable runnable) {
        CancellationException cancellationException = new CancellationException("The task was rejected, the handler underlying the dispatcher '" + this + "' was closed");
        u16 u16Var = (u16) d03Var.get(cm5.c);
        if (u16Var != null) {
            u16Var.cancel(cancellationException);
        }
        mf3 mf3Var = bs3.a;
        me3.c.c(d03Var, runnable);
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
        xk5 xk5Var;
        String str;
        mf3 mf3Var = bs3.a;
        xk5 xk5Var2 = vp6.a;
        if (this == xk5Var2) {
            str = "Dispatchers.Main";
        } else {
            try {
                xk5Var = xk5Var2.e;
            } catch (UnsupportedOperationException unused) {
                xk5Var = null;
            }
            if (this == xk5Var) {
                str = "Dispatchers.Main.immediate";
            } else {
                str = null;
            }
        }
        if (str == null) {
            String handler = this.c.toString();
            if (this.d) {
                return jo4.o(handler, ".immediate");
            }
            return handler;
        }
        return str;
    }
}
