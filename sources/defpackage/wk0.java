package defpackage;

import android.os.Looper;
import java.util.concurrent.Executor;
public class wk0 extends vpc {
    public Executor b;
    public c2e c;
    public sk0 d;
    public rk0 e;
    public d60 f;
    public jj2 g;
    public vk0 h;
    public String i;
    public boolean k;
    public boolean l;
    public boolean m;
    public boolean n;
    public boolean o;
    public dp7 p;
    public dp7 q;
    public dp7 r;
    public dp7 s;
    public dp7 t;
    public dp7 v;
    public dp7 x;
    public dp7 y;
    public byte j = 0;
    public boolean u = true;
    public int w = 0;

    public static void f(dp7 dp7Var, Object obj) {
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            dp7Var.i(obj);
        } else {
            dp7Var.g(obj);
        }
    }

    public final int c() {
        sk0 sk0Var = this.d;
        if (sk0Var != null) {
            return j1e.a(sk0Var, this.e);
        }
        return 0;
    }

    public final void d(int i) {
        dp7 dp7Var = this.x;
        if (dp7Var == null) {
            dp7Var = new dp7();
            this.x = dp7Var;
        }
        f(dp7Var, Integer.valueOf(i));
    }

    public final void e(boolean z) {
        dp7 dp7Var = this.t;
        if (dp7Var == null) {
            dp7Var = new dp7();
            this.t = dp7Var;
        }
        f(dp7Var, Boolean.valueOf(z));
    }
}
