package defpackage;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.CancellationException;
public final class zh5 extends xx2 implements qf3 {
    public final Handler c;
    public final boolean d;
    public final zh5 e;

    public zh5(Handler handler, boolean z) {
        zh5 zh5Var;
        this.c = handler;
        this.d = z;
        if (z) {
            zh5Var = this;
        } else {
            zh5Var = new zh5(handler, true);
        }
        this.e = zh5Var;
    }

    @Override
    public final er3 a(long j, rze rzeVar, ux2 ux2Var) {
        if (j > 4611686018427387903L) {
            j = 4611686018427387903L;
        }
        if (this.c.postDelayed(rzeVar, j)) {
            return new yh5(this, rzeVar, (byte) 0);
        }
        i(ux2Var, rzeVar);
        return ds7.a;
    }

    @Override
    public final void b(long j, xb1 xb1Var) {
        hzg hzgVar = new hzg(xb1Var, this, (byte) 5);
        if (j > 4611686018427387903L) {
            j = 4611686018427387903L;
        }
        if (this.c.postDelayed(hzgVar, j)) {
            xb1Var.u(new u23(this, hzgVar, (byte) 3));
        } else {
            i(xb1Var.e, hzgVar);
        }
    }

    @Override
    public final void d(ux2 ux2Var, Runnable runnable) {
        if (!this.c.post(runnable)) {
            i(ux2Var, runnable);
        }
    }

    @Override
    public final boolean e(ux2 ux2Var) {
        if (this.d && lv5.a(Looper.myLooper(), this.c.getLooper())) {
            return false;
        }
        return true;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof zh5) {
            zh5 zh5Var = (zh5) obj;
            if (zh5Var.c == this.c && zh5Var.d == this.d) {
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

    public final void i(ux2 ux2Var, Runnable runnable) {
        CancellationException cancellationException = new CancellationException("The task was rejected, the handler underlying the dispatcher '" + this + "' was closed");
        xy5 xy5Var = (xy5) ux2Var.get(fk7.c);
        if (xy5Var != null) {
            xy5Var.cancel(cancellationException);
        }
        sd3 sd3Var = br3.a;
        rc3.c.d(ux2Var, runnable);
    }

    @Override
    public final String toString() {
        zh5 zh5Var;
        String str;
        sd3 sd3Var = br3.a;
        zh5 zh5Var2 = bn6.a;
        if (this == zh5Var2) {
            str = "Dispatchers.Main";
        } else {
            try {
                zh5Var = zh5Var2.e;
            } catch (UnsupportedOperationException unused) {
                zh5Var = null;
            }
            if (this == zh5Var) {
                str = "Dispatchers.Main.immediate";
            } else {
                str = null;
            }
        }
        if (str == null) {
            String handler = this.c.toString();
            if (this.d) {
                return of4.r(handler, ".immediate");
            }
            return handler;
        }
        return str;
    }
}
