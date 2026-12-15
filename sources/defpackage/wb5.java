package defpackage;

import android.os.SystemClock;
public final class wb5 {
    public final jr7 a;
    public final ub5 b;
    public final long c = SystemClock.uptimeMillis();
    public boolean d;
    public boolean e;
    public boolean f;
    public Runnable g;
    public f33 h;

    public wb5(jr7 jr7Var, ub5 ub5Var) {
        this.a = jr7Var;
        this.b = ub5Var;
    }

    public final boolean a() {
        if (SystemClock.uptimeMillis() - this.c < 700) {
            return true;
        }
        return false;
    }
}
