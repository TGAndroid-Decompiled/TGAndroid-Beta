package defpackage;

import android.view.View;
public final class wc3 implements re6, tf9, of9 {
    public final byte a;
    public final Object b;

    public wc3(ok okVar, int i, wo8 wo8Var, wo8 wo8Var2) {
        this.b = okVar;
        this.a = i;
    }

    @Override
    public final boolean c(int i, View view) {
        id9 id9Var;
        jd9 jd9Var = (jd9) this.b;
        if (this.a == 5 || (id9Var = jd9Var.h0) == null || !(view instanceof hd9)) {
            return false;
        }
        id9Var.m(jd9Var, ((hd9) view).e, true, false);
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
        return ((lya) this.b).a.H1(this.a);
    }

    public wc3(Object obj, int i) {
        this.b = obj;
        this.a = i;
    }
}
