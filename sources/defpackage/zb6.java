package defpackage;

import android.os.Looper;
public final class zb6 {
    public final ii5 a;
    public volatile xb6 b;

    public zb6(Looper looper, Object obj, String str) {
        this.a = new ii5(looper);
        u2f.i(obj, "Listener must not be null");
        u2f.f(str);
        this.b = new xb6(obj, str);
    }

    public final void a(yb6 yb6Var) {
        this.a.execute(new qv4(this, yb6Var, (byte) 15));
    }
}
