package defpackage;

import android.os.Looper;
import java.util.concurrent.Executor;
public class wk0 extends asc {
    public Executor b;
    public i4e c;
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
    public fq7 p;
    public fq7 q;
    public fq7 r;
    public fq7 s;
    public fq7 t;
    public fq7 v;
    public fq7 x;
    public fq7 y;
    public byte j = 0;
    public boolean u = true;
    public int w = 0;

    public static void f(fq7 fq7Var, Object obj) {
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            fq7Var.i(obj);
        } else {
            fq7Var.g(obj);
        }
    }

    public final int c() {
        sk0 sk0Var = this.d;
        if (sk0Var != null) {
            return p3e.a(sk0Var, this.e);
        }
        return 0;
    }

    public final void d(int i) {
        fq7 fq7Var = this.x;
        if (fq7Var == null) {
            fq7Var = new fq7();
            this.x = fq7Var;
        }
        f(fq7Var, Integer.valueOf(i));
    }

    public final void e(boolean z) {
        fq7 fq7Var = this.t;
        if (fq7Var == null) {
            fq7Var = new fq7();
            this.t = fq7Var;
        }
        f(fq7Var, Boolean.valueOf(z));
    }
}
