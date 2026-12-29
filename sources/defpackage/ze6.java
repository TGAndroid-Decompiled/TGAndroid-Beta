package defpackage;

import android.os.Looper;
public final class ze6 {
    public final dl5 a;
    public volatile xe6 b;

    public ze6(Looper looper, Object obj, String str) {
        this.a = new dl5(looper);
        ryh.i(obj, "Listener must not be null");
        ryh.f(str);
        this.b = new xe6(obj, str);
    }

    public final void a(ye6 ye6Var) {
        this.a.execute(new trg(this, ye6Var, (byte) 13));
    }
}
