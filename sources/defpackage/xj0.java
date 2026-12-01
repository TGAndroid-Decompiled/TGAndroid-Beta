package defpackage;

import android.os.Looper;
import java.util.concurrent.Executor;
public class xj0 extends nmc {
    public Executor b;
    public syd c;
    public tj0 d;
    public sj0 e;
    public f50 f;
    public ni2 g;
    public wj0 h;
    public String i;
    public boolean k;
    public boolean l;
    public boolean m;
    public boolean n;
    public boolean o;
    public bn7 p;
    public bn7 q;
    public bn7 r;
    public bn7 s;
    public bn7 t;
    public bn7 v;
    public bn7 x;
    public bn7 y;
    public byte j = 0;
    public boolean u = true;
    public int w = 0;

    public static void f(bn7 bn7Var, Object obj) {
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            bn7Var.i(obj);
        } else {
            bn7Var.g(obj);
        }
    }

    public final int c() {
        tj0 tj0Var = this.d;
        if (tj0Var != null) {
            return ayd.a(tj0Var, this.e);
        }
        return 0;
    }

    public final void d(int i) {
        bn7 bn7Var = this.x;
        if (bn7Var == null) {
            bn7Var = new bn7();
            this.x = bn7Var;
        }
        f(bn7Var, Integer.valueOf(i));
    }

    public final void e(boolean z) {
        bn7 bn7Var = this.t;
        if (bn7Var == null) {
            bn7Var = new bn7();
            this.t = bn7Var;
        }
        f(bn7Var, Boolean.valueOf(z));
    }
}
