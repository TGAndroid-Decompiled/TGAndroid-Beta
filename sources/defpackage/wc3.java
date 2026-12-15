package defpackage;

import android.view.View;
public final class wc3 implements pe6, qf9, lf9 {
    public final byte a;
    public final Object b;

    public wc3(ok okVar, int i, to8 to8Var, to8 to8Var2) {
        this.b = okVar;
        this.a = i;
    }

    @Override
    public final boolean c(int i, View view) {
        fd9 fd9Var;
        gd9 gd9Var = (gd9) this.b;
        if (this.a == 5 || (fd9Var = gd9Var.h0) == null || !(view instanceof ed9)) {
            return false;
        }
        fd9Var.m(gd9Var, ((ed9) view).e, true, false);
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
        return ((iya) this.b).a.H1(this.a);
    }

    public wc3(Object obj, int i) {
        this.b = obj;
        this.a = i;
    }
}
