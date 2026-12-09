package defpackage;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.CancellationException;
public final class yj5 extends wz2 implements fg3 {
    public final Handler c;
    public final boolean d;
    public final yj5 e;

    public yj5(Handler handler, boolean z) {
        yj5 yj5Var;
        this.c = handler;
        this.d = z;
        if (z) {
            yj5Var = this;
        } else {
            yj5Var = new yj5(handler, true);
        }
        this.e = yj5Var;
    }

    @Override
    public final or3 a(long j, b1c b1cVar, tz2 tz2Var) {
        if (j > 4611686018427387903L) {
            j = 4611686018427387903L;
        }
        if (this.c.postDelayed(b1cVar, j)) {
            return new xj5(this, b1cVar, (byte) 0);
        }
        f(tz2Var, b1cVar);
        return lu7.a;
    }

    @Override
    public final void b(long j, gc1 gc1Var) {
        qzd qzdVar = new qzd(gc1Var, this, (byte) 5);
        if (j > 4611686018427387903L) {
            j = 4611686018427387903L;
        }
        if (this.c.postDelayed(qzdVar, j)) {
            gc1Var.u(new u43(this, qzdVar, (byte) 3));
        } else {
            f(gc1Var.e, qzdVar);
        }
    }

    @Override
    public final void c(tz2 tz2Var, Runnable runnable) {
        if (!this.c.post(runnable)) {
            f(tz2Var, runnable);
        }
    }

    @Override
    public final boolean d(tz2 tz2Var) {
        if (this.d && hx5.a(Looper.myLooper(), this.c.getLooper())) {
            return false;
        }
        return true;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof yj5) {
            yj5 yj5Var = (yj5) obj;
            if (yj5Var.c == this.c && yj5Var.d == this.d) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void f(tz2 tz2Var, Runnable runnable) {
        CancellationException cancellationException = new CancellationException("The task was rejected, the handler underlying the dispatcher '" + this + "' was closed");
        v06 v06Var = (v06) tz2Var.get(dl5.c);
        if (v06Var != null) {
            v06Var.cancel(cancellationException);
        }
        af3 af3Var = lr3.a;
        ae3.c.c(tz2Var, runnable);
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
        yj5 yj5Var;
        String str;
        af3 af3Var = lr3.a;
        yj5 yj5Var2 = wo6.a;
        if (this == yj5Var2) {
            str = "Dispatchers.Main";
        } else {
            try {
                yj5Var = yj5Var2.e;
            } catch (UnsupportedOperationException unused) {
                yj5Var = null;
            }
            if (this == yj5Var) {
                str = "Dispatchers.Main.immediate";
            } else {
                str = null;
            }
        }
        if (str == null) {
            String handler = this.c.toString();
            if (this.d) {
                return bh4.o(handler, ".immediate");
            }
            return handler;
        }
        return str;
    }
}
