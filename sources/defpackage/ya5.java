package defpackage;

import android.os.SystemClock;
public final class ya5 {
    public final hq7 a;
    public final wa5 b;
    public final long c = SystemClock.uptimeMillis();
    public boolean d;
    public boolean e;
    public boolean f;
    public Runnable g;
    public t23 h;

    public ya5(hq7 hq7Var, wa5 wa5Var) {
        this.a = hq7Var;
        this.b = wa5Var;
    }

    public final boolean a() {
        if (SystemClock.uptimeMillis() - this.c < 700) {
            return true;
        }
        return false;
    }
}
