package defpackage;

import android.view.View;
public final class wc3 implements se6, uf9, pf9 {
    public final byte a;
    public final Object b;

    public wc3(ok okVar, int i, xo8 xo8Var, xo8 xo8Var2) {
        this.b = okVar;
        this.a = i;
    }

    @Override
    public final boolean c(int i, View view) {
        jd9 jd9Var;
        kd9 kd9Var = (kd9) this.b;
        if (this.a == 5 || (jd9Var = kd9Var.h0) == null || !(view instanceof id9)) {
            return false;
        }
        jd9Var.m(kd9Var, ((id9) view).e, true, false);
        return true;
    }

    @Override
    public final void invoke(Object obj) {
        pk pkVar = (pk) obj;
        pkVar.getClass();
        pkVar.y((ok) this.b, this.a);
    }

    @Override
    public final int run() {
        return ((mya) this.b).a.H1(this.a);
    }

    public wc3(Object obj, int i) {
        this.b = obj;
        this.a = i;
    }
}
