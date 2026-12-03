package defpackage;

import android.os.Looper;
public final class xb6 {
    public final gi5 a;
    public volatile vb6 b;

    public xb6(Looper looper, Object obj, String str) {
        this.a = new gi5(looper);
        u2f.i(obj, "Listener must not be null");
        u2f.f(str);
        this.b = new vb6(obj, str);
    }

    public final void a(wb6 wb6Var) {
        this.a.execute(new ov4(this, wb6Var, (byte) 15));
    }
}
