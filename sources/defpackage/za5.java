package defpackage;

import android.os.SystemClock;
public final class za5 {
    public final uq7 a;
    public final xa5 b;
    public final long c = SystemClock.uptimeMillis();
    public boolean d;
    public boolean e;
    public boolean f;
    public Runnable g;
    public v23 h;

    public za5(uq7 uq7Var, xa5 xa5Var) {
        this.a = uq7Var;
        this.b = xa5Var;
    }

    public final boolean a() {
        if (SystemClock.uptimeMillis() - this.c < 700) {
            return true;
        }
        return false;
    }
}
