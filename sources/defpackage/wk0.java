package defpackage;

import android.os.Looper;
import java.util.concurrent.Executor;
public class wk0 extends orc {
    public Executor b;
    public u3e c;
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
    public zp7 p;
    public zp7 q;
    public zp7 r;
    public zp7 s;
    public zp7 t;
    public zp7 v;
    public zp7 x;
    public zp7 y;
    public byte j = 0;
    public boolean u = true;
    public int w = 0;

    public static void f(zp7 zp7Var, Object obj) {
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            zp7Var.i(obj);
        } else {
            zp7Var.g(obj);
        }
    }

    public final int c() {
        sk0 sk0Var = this.d;
        if (sk0Var != null) {
            return b3e.a(sk0Var, this.e);
        }
        return 0;
    }

    public final void d(int i) {
        zp7 zp7Var = this.x;
        if (zp7Var == null) {
            zp7Var = new zp7();
            this.x = zp7Var;
        }
        f(zp7Var, Integer.valueOf(i));
    }

    public final void e(boolean z) {
        zp7 zp7Var = this.t;
        if (zp7Var == null) {
            zp7Var = new zp7();
            this.t = zp7Var;
        }
        f(zp7Var, Boolean.valueOf(z));
    }
}
