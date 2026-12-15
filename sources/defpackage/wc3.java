package defpackage;

import android.view.View;
public final class wc3 implements ue6, wf9, rf9 {
    public final byte a;
    public final Object b;

    public wc3(ok okVar, int i, zo8 zo8Var, zo8 zo8Var2) {
        this.b = okVar;
        this.a = i;
    }

    @Override
    public final boolean c(int i, View view) {
        ld9 ld9Var;
        md9 md9Var = (md9) this.b;
        if (this.a == 5 || (ld9Var = md9Var.h0) == null || !(view instanceof kd9)) {
            return false;
        }
        ld9Var.m(md9Var, ((kd9) view).e, true, false);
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
        return ((oya) this.b).a.H1(this.a);
    }

    public wc3(Object obj, int i) {
        this.b = obj;
        this.a = i;
    }
}
