package defpackage;

import android.os.Looper;
public final class xj6 {
    public final rp5 a;
    public volatile vj6 b;

    public xj6(Looper looper, Object obj, String str) {
        this.a = new rp5(looper);
        mif.i(obj, "Listener must not be null");
        mif.f(str);
        this.b = new vj6(obj, str);
    }

    public final void a(wj6 wj6Var) {
        this.a.execute(new vbe(this, wj6Var, (byte) 13));
    }
}
