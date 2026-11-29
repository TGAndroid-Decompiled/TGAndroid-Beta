package defpackage;

import android.os.Looper;
public final class y96 {
    public final gg5 a;
    public volatile w96 b;

    public y96(Looper looper, Object obj, String str) {
        this.a = new gg5(looper);
        hze.i(obj, "Listener must not be null");
        hze.f(str);
        this.b = new w96(obj, str);
    }

    public final void a(x96 x96Var) {
        this.a.execute(new zt4(this, x96Var, (byte) 15));
    }
}
