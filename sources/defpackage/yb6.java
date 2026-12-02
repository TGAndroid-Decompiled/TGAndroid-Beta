package defpackage;

import android.os.Looper;
public final class yb6 {
    public final hi5 a;
    public volatile wb6 b;

    public yb6(Looper looper, Object obj, String str) {
        this.a = new hi5(looper);
        v2f.i(obj, "Listener must not be null");
        v2f.f(str);
        this.b = new wb6(obj, str);
    }

    public final void a(xb6 xb6Var) {
        this.a.execute(new pv4(this, xb6Var, (byte) 15));
    }
}
