package defpackage;

import android.os.Looper;
import java.util.concurrent.Executor;
public class wk0 extends yrc {
    public Executor b;
    public g4e c;
    public sk0 d;
    public rk0 e;
    public e60 f;
    public vj2 g;
    public vk0 h;
    public String i;
    public boolean k;
    public boolean l;
    public boolean m;
    public boolean n;
    public boolean o;
    public dq7 p;
    public dq7 q;
    public dq7 r;
    public dq7 s;
    public dq7 t;
    public dq7 v;
    public dq7 x;
    public dq7 y;
    public byte j = 0;
    public boolean u = true;
    public int w = 0;

    public static void f(dq7 dq7Var, Object obj) {
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            dq7Var.i(obj);
        } else {
            dq7Var.g(obj);
        }
    }

    public final int c() {
        sk0 sk0Var = this.d;
        if (sk0Var != null) {
            return n3e.a(sk0Var, this.e);
        }
        return 0;
    }

    public final void d(int i) {
        dq7 dq7Var = this.x;
        if (dq7Var == null) {
            dq7Var = new dq7();
            this.x = dq7Var;
        }
        f(dq7Var, Integer.valueOf(i));
    }

    public final void e(boolean z) {
        dq7 dq7Var = this.t;
        if (dq7Var == null) {
            dq7Var = new dq7();
            this.t = dq7Var;
        }
        f(dq7Var, Boolean.valueOf(z));
    }
}
