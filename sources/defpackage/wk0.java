package defpackage;

import android.os.Looper;
import java.util.concurrent.Executor;
public class wk0 extends wrc {
    public Executor b;
    public e4e c;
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
    public cq7 p;
    public cq7 q;
    public cq7 r;
    public cq7 s;
    public cq7 t;
    public cq7 v;
    public cq7 x;
    public cq7 y;
    public byte j = 0;
    public boolean u = true;
    public int w = 0;

    public static void f(cq7 cq7Var, Object obj) {
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            cq7Var.i(obj);
        } else {
            cq7Var.g(obj);
        }
    }

    public final int c() {
        sk0 sk0Var = this.d;
        if (sk0Var != null) {
            return l3e.a(sk0Var, this.e);
        }
        return 0;
    }

    public final void d(int i) {
        cq7 cq7Var = this.x;
        if (cq7Var == null) {
            cq7Var = new cq7();
            this.x = cq7Var;
        }
        f(cq7Var, Integer.valueOf(i));
    }

    public final void e(boolean z) {
        cq7 cq7Var = this.t;
        if (cq7Var == null) {
            cq7Var = new cq7();
            this.t = cq7Var;
        }
        f(cq7Var, Boolean.valueOf(z));
    }
}
